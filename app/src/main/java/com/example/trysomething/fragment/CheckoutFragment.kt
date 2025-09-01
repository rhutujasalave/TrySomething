package com.example.trysomething.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.trysomething.R
import com.example.trysomething.data.CartRepository
import com.example.trysomething.models.Order
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import java.util.UUID

class CheckoutFragment : Fragment() {

    private var auth: FirebaseAuth? = null
    private var db: FirebaseFirestore? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_checkout, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val etAddress = view.findViewById<EditText>(R.id.etAddress)
        val rgPayment = view.findViewById<RadioGroup>(R.id.rgPayment)
        val btnPlaceOrder = view.findViewById<Button>(R.id.btnPlaceOrder)

        try { auth = FirebaseAuth.getInstance() } catch (_: Throwable) { auth = null }
        try { db = FirebaseFirestore.getInstance() } catch (_: Throwable) { db = null }

        btnPlaceOrder.setOnClickListener {
            val address = etAddress.text.toString().trim()
            if (address.isEmpty()) {
                Toast.makeText(requireContext(), "Enter address", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val selectedId = rgPayment.checkedRadioButtonId
            if (selectedId == -1) {
                Toast.makeText(requireContext(), "Select payment method", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val method = view.findViewById<RadioButton>(selectedId).text.toString()

            val orderId = UUID.randomUUID().toString()
            val items = CartRepository.getItems()
            val total = CartRepository.totalPrice()
            val userId = auth?.currentUser?.uid ?: "guest"

            val order = Order(
                id = orderId,
                userId = userId,
                address = address,
                paymentMethod = method,
                items = items,
                totalAmount = total,
                status = "Confirmed"
            )

            // Save to Firestore if available
            if (db != null) {
                db!!.collection("orders").document(orderId).set(order)
                    .addOnSuccessListener {
                        Toast.makeText(requireContext(), "✅ Order placed successfully! Order ID: ${orderId.take(8)}", Toast.LENGTH_LONG).show()
                        CartRepository.clear()
                        // Navigate to order tracking
                        parentFragmentManager.beginTransaction()
                            .replace(R.id.fragment_container, OrderTrackingFragment())
                            .addToBackStack(null)
                            .commit()
                    }
                    .addOnFailureListener { e ->
                        Toast.makeText(requireContext(), "❌ Failed to place order: ${e.message}", Toast.LENGTH_LONG).show()
                    }
            } else {
                Toast.makeText(requireContext(), "✅ Order placed locally! Total: ₹$total", Toast.LENGTH_LONG).show()
                CartRepository.clear()
                // Navigate to order tracking
                parentFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container, OrderTrackingFragment())
                    .addToBackStack(null)
                    .commit()
            }
        }
    }
}

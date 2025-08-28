package com.example.trysomething.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.trysomething.R
import com.example.trysomething.adapters.CartAdapter
import com.example.trysomething.data.CartRepository
import com.example.trysomething.models.CartItem

class CartFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var checkoutButton: Button
    private lateinit var adapter: CartAdapter
    private val items = mutableListOf<CartItem>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_cart, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        recyclerView = view.findViewById(R.id.rvCartItems)
        checkoutButton = view.findViewById(R.id.btnCheckout)

        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        refreshItems()
        adapter = CartAdapter(items,
            onRemove = { item ->
                CartRepository.remove(item.product.id)
                refreshItems()
                recyclerView.adapter?.notifyDataSetChanged()
            },
            onQtyChange = { item, newQty ->
                if (newQty <= 0) {
                    CartRepository.remove(item.product.id)
                } else {
                    CartRepository.updateQuantity(item.product.id, newQty)
                }
                refreshItems()
                recyclerView.adapter?.notifyDataSetChanged()
            }
        )
        recyclerView.adapter = adapter

        checkoutButton.setOnClickListener {
            Toast.makeText(requireContext(), "Total: ₹${CartRepository.totalPrice()}", Toast.LENGTH_SHORT).show()
            // TODO: Navigate to CheckoutFragment
        }
    }

    private fun refreshItems() {
        items.clear()
        items.addAll(CartRepository.getItems())
    }
}

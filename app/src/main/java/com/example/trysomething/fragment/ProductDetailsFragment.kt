package com.example.trysomething.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.trysomething.R
import com.example.trysomething.adapters.ProductAdapter
import com.example.trysomething.data.CartRepository
import com.example.trysomething.models.Product

class ProductDetailsFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_product_details, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val iv = view.findViewById<ImageView>(R.id.ivDetailImage)
        val tvName = view.findViewById<TextView>(R.id.tvDetailName)
        val tvPrice = view.findViewById<TextView>(R.id.tvDetailPrice)
        val tvInfo = view.findViewById<TextView>(R.id.tvDetailInfo)
        val btnAdd = view.findViewById<Button>(R.id.btnAddToCart)
        val btnBuy = view.findViewById<Button>(R.id.btnBuyNow)
        val btnMinus = view.findViewById<Button>(R.id.btnQtyMinus)
        val btnPlus = view.findViewById<Button>(R.id.btnQtyPlus)
        val tvQty = view.findViewById<TextView>(R.id.tvQty)
        val rvRelated = view.findViewById<RecyclerView>(R.id.rvRelated)
        var qty = 1

        val args = requireArguments()
        val product = Product(
            id = args.getString("id") ?: "",
            name = args.getString("name") ?: "",
            imageUrl = args.getString("image") ?: "",
            price = args.getDouble("price", 0.0),
            fragrance = args.getString("fragrance") ?: "",
            size = args.getString("size") ?: "",
            color = args.getString("color") ?: ""
        )

        iv.load(product.imageUrl)
        tvName.text = product.name
        tvPrice.text = "₹${product.price}"
        tvInfo.text = "Fragrance: ${product.fragrance}\nSize: ${product.size}\nColor: ${product.color}"

        btnAdd.setOnClickListener { CartRepository.add(product, qty) }

        btnBuy.setOnClickListener {
            CartRepository.clear()
            CartRepository.add(product, qty)
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, CheckoutFragment())
                .addToBackStack(null)
                .commit()
        }

        btnMinus.setOnClickListener { if (qty > 1) { qty -= 1; tvQty.text = qty.toString() } }
        btnPlus.setOnClickListener { qty += 1; tvQty.text = qty.toString() }

        // Related products (dummy)
        rvRelated.layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        val related = listOf(
            Product("r1", "Rose Mini", "https://picsum.photos/seed/r1/600/400", 99.0, "Rose", "Small", "Red"),
            Product("r2", "Vanilla Cup", "https://picsum.photos/seed/r2/600/400", 129.0, "Vanilla", "Small", "Cream"),
            Product("r3", "Ocean Votive", "https://picsum.photos/seed/r3/600/400", 149.0, "Aqua", "Small", "Blue")
        )
        rvRelated.adapter = ProductAdapter(related) { rel ->
            val bundle = Bundle().apply {
                putString("id", rel.id)
                putString("name", rel.name)
                putString("image", rel.imageUrl)
                putDouble("price", rel.price)
                putString("fragrance", rel.fragrance)
                putString("size", rel.size)
                putString("color", rel.color)
            }
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, ProductDetailsFragment().apply { arguments = bundle })
                .addToBackStack(null)
                .commit()
        }
    }
}



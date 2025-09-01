package com.example.trysomething.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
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
        tvInfo.text =
            "Fragrance: ${product.fragrance}\nSize: ${product.size}\nColor: ${product.color}"

        btnAdd.setOnClickListener { 
            CartRepository.add(product, qty)
            Toast.makeText(requireContext(), "✅ Added ${qty}x ${product.name} to cart!", Toast.LENGTH_SHORT).show()
        }

        btnBuy.setOnClickListener {
            CartRepository.clear()
            CartRepository.add(product, qty)
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, CheckoutFragment())
                .addToBackStack(null)
                .commit()
        }

        btnMinus.setOnClickListener {
            if (qty > 1) {
                qty -= 1; tvQty.text = qty.toString()
            }
        }
        btnPlus.setOnClickListener { qty += 1; tvQty.text = qty.toString() }

        // Related products based on current product
        rvRelated.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        
        val related = when {
            product.fragrance.lowercase().contains("vanilla") -> listOf(
                Product("r1", "Vanilla Cup", "https://picsum.photos/seed/van1/600/400", 129.0, "Vanilla", "Small", "Cream"),
                Product("r2", "Vanilla Bean", "https://picsum.photos/seed/van2/600/400", 159.0, "Vanilla", "Medium", "White"),
                Product("r3", "Vanilla Dream", "https://picsum.photos/seed/van3/600/400", 179.0, "Vanilla", "Large", "Cream")
            )
            product.fragrance.lowercase().contains("lavender") -> listOf(
                Product("r1", "Lavender Fields", "https://picsum.photos/seed/lav1/600/400", 199.0, "Lavender", "Small", "Purple"),
                Product("r2", "Lavender Peace", "https://picsum.photos/seed/lav2/600/400", 229.0, "Lavender", "Medium", "Lavender"),
                Product("r3", "Lavender Bliss", "https://picsum.photos/seed/lav3/600/400", 259.0, "Lavender", "Large", "Purple")
            )
            product.fragrance.lowercase().contains("rose") -> listOf(
                Product("r1", "Rose Garden", "https://picsum.photos/seed/rose1/600/400", 189.0, "Rose", "Small", "Pink"),
                Product("r2", "Rose Petals", "https://picsum.photos/seed/rose2/600/400", 219.0, "Rose", "Medium", "Red"),
                Product("r3", "Rose Romance", "https://picsum.photos/seed/rose3/600/400", 249.0, "Rose", "Large", "Rose")
            )
            else -> listOf(
                Product("r1", "Ocean Breeze", "https://picsum.photos/seed/ocean1/600/400", 199.0, "Aqua", "Small", "Blue"),
                Product("r2", "Sandalwood Peace", "https://picsum.photos/seed/sand1/600/400", 299.0, "Sandalwood", "Medium", "Brown"),
                Product("r3", "Jasmine Night", "https://picsum.photos/seed/jas1/600/400", 229.0, "Jasmine", "Medium", "White")
            )
        }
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
                .replace(
                    R.id.fragment_container,
                    ProductDetailsFragment().apply { arguments = bundle })
                .addToBackStack(null)
                .commit()
        }
    }
}



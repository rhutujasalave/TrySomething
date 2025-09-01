package com.example.trysomething.fragment

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.trysomething.R
import com.example.trysomething.adapters.ProductAdapter
import com.example.trysomething.models.Product

class ProductListFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var searchField: EditText
    private lateinit var adapter: ProductAdapter
    private val allProducts = mutableListOf<Product>()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_product_list, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        recyclerView = view.findViewById(R.id.rvProducts)
        searchField = view.findViewById(R.id.etSearch)

        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        // Dummy data
        allProducts.clear()
        allProducts.addAll(
            listOf(
                Product("1", "Lavender Bliss", "https://picsum.photos/seed/lav/600/400", 299.0, "Lavender", "Medium", "Purple"),
                Product("2", "Vanilla Dream", "https://picsum.photos/seed/van/600/400", 249.0, "Vanilla", "Small", "Cream"),
                Product("3", "Festive Lights", "https://picsum.photos/seed/fest/600/400", 349.0, "Rose", "Large", "Red"),
                Product("4", "Ocean Breeze", "https://picsum.photos/seed/sea/600/400", 279.0, "Aqua", "Medium", "Blue"),
                Product("5", "Rose Garden", "https://picsum.photos/seed/rose/600/400", 199.0, "Rose", "Small", "Pink"),
                Product("6", "Sandalwood Peace", "https://picsum.photos/seed/sand/600/400", 399.0, "Sandalwood", "Large", "Brown"),
                Product("7", "Jasmine Night", "https://picsum.photos/seed/jas/600/400", 279.0, "Jasmine", "Medium", "White"),
                Product("8", "Custom Diya", "https://picsum.photos/seed/diya/600/400", 149.0, "Ghee", "Small", "Orange")
            )
        )

        adapter = ProductAdapter(allProducts) { product ->
            val bundle = Bundle().apply {
                putString("id", product.id)
                putString("name", product.name)
                putString("image", product.imageUrl)
                putDouble("price", product.price)
                putString("fragrance", product.fragrance)
                putString("size", product.size)
                putString("color", product.color)
            }
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, ProductDetailsFragment().apply { arguments = bundle })
                .addToBackStack(null)
                .commit()
        }
        recyclerView.adapter = adapter
        
        // Category buttons
        val btnAromatic = view.findViewById<Button>(R.id.btnAromatic)
        val btnFestival = view.findViewById<Button>(R.id.btnFestival)
        val btnDecorative = view.findViewById<Button>(R.id.btnDecorative)
        val btnCustom = view.findViewById<Button>(R.id.btnCustom)

        btnAromatic.setOnClickListener {
            val filtered = allProducts.filter { 
                it.fragrance.lowercase().contains("lavender") || 
                it.fragrance.lowercase().contains("rose") ||
                it.fragrance.lowercase().contains("jasmine")
            }
            adapter.updateProducts(filtered)
        }

        btnFestival.setOnClickListener {
            val filtered = allProducts.filter { 
                it.name.lowercase().contains("festive") || 
                it.name.lowercase().contains("diya") ||
                it.fragrance.lowercase().contains("ghee")
            }
            adapter.updateProducts(filtered)
        }

        btnDecorative.setOnClickListener {
            val filtered = allProducts.filter { 
                it.name.lowercase().contains("decor") || 
                it.size.lowercase().contains("large") ||
                it.color.lowercase().contains("gold")
            }
            adapter.updateProducts(filtered)
        }

        btnCustom.setOnClickListener {
            val filtered = allProducts.filter { 
                it.name.lowercase().contains("custom") || 
                it.name.lowercase().contains("diya")
            }
            adapter.updateProducts(filtered)
        }

        // Add search functionality
        searchField.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                val query = s.toString().trim().lowercase()
                if (query.isEmpty()) {
                    adapter.updateProducts(allProducts)
                } else {
                    val filtered = allProducts.filter { 
                        it.name.lowercase().contains(query) || 
                        it.fragrance.lowercase().contains(query) ||
                        it.color.lowercase().contains(query)
                    }
                    adapter.updateProducts(filtered)
                }
            }
        })
    }
}

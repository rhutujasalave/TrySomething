package com.example.trysomething.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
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
                Product("4", "Ocean Breeze", "https://picsum.photos/seed/sea/600/400", 279.0, "Aqua", "Medium", "Blue")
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
    }
}

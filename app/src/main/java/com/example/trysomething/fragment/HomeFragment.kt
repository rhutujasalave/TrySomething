package com.example.trysomething.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.trysomething.R
import com.example.trysomething.adapters.ProductAdapter
import com.example.trysomething.models.Product

class HomeFragment : Fragment() {

    private lateinit var featuredRecycler: RecyclerView

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        featuredRecycler = view.findViewById(R.id.rvFeatured)
        featuredRecycler.layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)

        val featured = listOf(
            Product("f1", "Aromatic Rose", "https://picsum.photos/seed/feat1/600/400", 199.0, "Rose", "Small", "Red"),
            Product("f2", "Festival Diya", "https://picsum.photos/seed/feat2/600/400", 149.0, "Sandal", "Small", "Orange"),
            Product("f3", "Decor Star", "https://picsum.photos/seed/feat3/600/400", 299.0, "Jasmine", "Medium", "Gold"),
            Product("f4", "Lavender Bliss", "https://picsum.photos/seed/feat4/600/400", 249.0, "Lavender", "Medium", "Purple"),
            Product("f5", "Vanilla Dream", "https://picsum.photos/seed/feat5/600/400", 179.0, "Vanilla", "Small", "Cream"),
            Product("f6", "Ocean Breeze", "https://picsum.photos/seed/feat6/600/400", 279.0, "Aqua", "Medium", "Blue")
        )

        featuredRecycler.adapter = ProductAdapter(featured) { product ->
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

        // Category buttons
        val btnAromatic = view.findViewById<Button>(R.id.btnAromatic)
        val btnFestival = view.findViewById<Button>(R.id.btnFestival)
        val btnDecorative = view.findViewById<Button>(R.id.btnDecorative)

        btnAromatic.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, ProductListFragment())
                .addToBackStack(null)
                .commit()
        }

        btnFestival.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, ProductListFragment())
                .addToBackStack(null)
                .commit()
        }

        btnDecorative.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, ProductListFragment())
                .addToBackStack(null)
                .commit()
        }
    }
}

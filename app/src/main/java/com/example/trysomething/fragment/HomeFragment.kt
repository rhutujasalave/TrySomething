package com.example.trysomething.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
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
            Product("f3", "Decor Star", "https://picsum.photos/seed/feat3/600/400", 299.0, "Jasmine", "Medium", "Gold")
        )

        featuredRecycler.adapter = ProductAdapter(featured) {
            // TODO: navigate to details
        }
    }
}

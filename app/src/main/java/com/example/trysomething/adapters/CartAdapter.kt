package com.example.trysomething.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.trysomething.R
import com.example.trysomething.models.CartItem

class CartAdapter(
    private val items: MutableList<CartItem>,
    private val onRemove: (CartItem) -> Unit,
    private val onQtyChange: (CartItem, Int) -> Unit
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    inner class CartViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val image: ImageView = itemView.findViewById(R.id.ivCartImage)
        private val name: TextView = itemView.findViewById(R.id.tvCartName)
        private val price: TextView = itemView.findViewById(R.id.tvCartPrice)
        private val qty: TextView = itemView.findViewById(R.id.tvCartQty)
        private val minus: Button = itemView.findViewById(R.id.btnMinus)
        private val plus: Button = itemView.findViewById(R.id.btnPlus)
        private val removeBtn: Button = itemView.findViewById(R.id.btnRemove)

        fun bind(item: CartItem) {
            image.load(item.product.imageUrl)
            name.text = item.product.name
            price.text = "₹${item.product.price}"
            qty.text = item.quantity.toString()

            minus.setOnClickListener { onQtyChange(item, item.quantity - 1) }
            plus.setOnClickListener { onQtyChange(item, item.quantity + 1) }
            removeBtn.setOnClickListener { onRemove(item) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_cart, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size
}



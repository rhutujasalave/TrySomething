package com.example.trysomething.data

import com.example.trysomething.models.CartItem
import com.example.trysomething.models.Product

object CartRepository {
    private val items = LinkedHashMap<String, CartItem>()
    private var storage: CartStorage? = null

    fun init(storage: CartStorage) {
        this.storage = storage
        val saved = storage.load()
        items.clear()
        saved.forEach { items[it.product.id] = it }
    }

    fun getItems(): List<CartItem> = items.values.toList()

    fun add(product: Product, quantity: Int = 1) {
        val existing = items[product.id]
        if (existing == null) {
            items[product.id] = CartItem(product, quantity)
        } else {
            existing.quantity += quantity
        }
        storage?.save(getItems())
    }

    fun updateQuantity(productId: String, quantity: Int) {
        items[productId]?.let { it.quantity = maxOf(1, quantity) }
        storage?.save(getItems())
    }

    fun remove(productId: String) {
        items.remove(productId)
        storage?.save(getItems())
    }

    fun clear() {
        items.clear()
        storage?.save(emptyList())
    }

    fun totalPrice(): Double = items.values.sumOf { it.product.price * it.quantity }
}



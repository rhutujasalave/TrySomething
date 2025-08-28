package com.example.trysomething.models

data class Order(
    val id: String = "",
    val userId: String = "",
    val address: String = "",
    val paymentMethod: String = "",
    val items: List<CartItem> = emptyList(),
    val totalAmount: Double = 0.0,
    val status: String = "confirmed",
    val createdAt: Long = System.currentTimeMillis()
)



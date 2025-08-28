package com.example.trysomething.data

import android.content.Context
import android.content.SharedPreferences
import com.example.trysomething.models.CartItem
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class CartStorage(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("cart_prefs", Context.MODE_PRIVATE)
    private val gson = Gson()
    private val type = object : TypeToken<List<CartItem>>() {}.type

    fun save(items: List<CartItem>) {
        val json = gson.toJson(items)
        prefs.edit().putString("items", json).apply()
    }

    fun load(): List<CartItem> {
        val json = prefs.getString("items", null) ?: return emptyList()
        return try { gson.fromJson(json, type) } catch (_: Throwable) { emptyList() }
    }
}



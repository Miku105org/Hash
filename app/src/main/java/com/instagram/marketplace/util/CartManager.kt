package com.instagram.marketplace.util

import com.instagram.marketplace.data.Product

data class CartItem(val product: Product, var qty: Int = 1)

object CartManager {
    private val cart = mutableListOf<CartItem>()

    fun addToCart(product: Product) {
        val existing = cart.find { it.product.id == product.id }
        if (existing != null) {
            existing.qty++
        } else {
            cart.add(CartItem(product, 1))
        }
    }

    fun getItems(): List<CartItem> = cart

    fun removeItem(item: CartItem) {
        cart.removeAll { it.product.id == item.product.id }
    }

    fun clear() {
        cart.clear()
    }

    fun getTotal(): Double = cart.sumOf { it.product.price * it.qty }
}

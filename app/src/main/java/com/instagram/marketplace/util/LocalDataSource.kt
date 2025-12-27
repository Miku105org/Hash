package com.instagram.marketplace.util

import com.instagram.marketplace.data.Product

object LocalDataSource {
    private val products = mutableListOf<Product>()

    fun getProducts(): List<Product> = products

    fun replace(list: List<Product>) {
        products.clear()
        products.addAll(list)
    }

    fun addProduct(p: Product) {
        products.add(0, p)
    }
}

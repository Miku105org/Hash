package com.instagram.marketplace.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.instagram.marketplace.data.Product
import com.instagram.marketplace.util.LocalDataSource

class MarketplaceViewModel : ViewModel() {

    private val _products = MutableLiveData<List<Product>>()
    val products: LiveData<List<Product>> = _products

    fun loadInitial() {
        val data = LocalDataSource.getProducts()
        if (data.isNotEmpty()) {
            _products.value = data
            return
        }

        val mock = List(12) { i ->
            Product(
                id = "p$i",
                sellerId = "seller$i",
                title = "Stylish Jacket #$i",
                description = "A cool jacket",
                price = 100.0 + i,
                images = listOf("https://picsum.photos/seed/$i/600/800"),
                soldCount = i * 5
            )
        }
        LocalDataSource.replace(mock)
        _products.value = mock
    }
}

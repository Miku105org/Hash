package com.instagram.marketplace.data

import android.os.Parcelable
import kotlinx.parcelize.Parcelize


@Parcelize
data class Product(
    val id: String = "",
    val sellerId: String = "",
    val title: String = "",
    val description: String = "",
    val price: Double = 0.0,
    val currency: String = "₹",
    val images: List<String> = emptyList(),
    val stockQuantity: Int = 0,
    val soldCount: Int = 0,
    val tags: List<String> = emptyList(),
    val visibility: String = "public",      // "public" | "followers" | "private"
) : Parcelable

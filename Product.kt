package com.example.letsshopyme.data.model

import com.google.gson.annotations.SerializedName

/**
 * STEP 1: This is our core data model, mapped directly from the
 * JSON returned by FakeStoreAPI (https://fakestoreapi.com/products).
 *
 * Example JSON for one product:
 * {
 *   "id": 1,
 *   "title": "Fjallraven Backpack",
 *   "price": 109.95,
 *   "description": "...",
 *   "category": "men's clothing",
 *   "image": "https://...",
 *   "rating": { "rate": 3.9, "count": 120 }
 * }
 *
 * Gson uses @SerializedName to map JSON keys to these Kotlin fields.
 */
data class Product(
    @SerializedName("id") val id: Int,
    @SerializedName("title") val title: String,
    @SerializedName("price") val price: Double,
    @SerializedName("description") val description: String,
    @SerializedName("category") val category: String,
    @SerializedName("image") val image: String,
    @SerializedName("rating") val rating: Rating?
)

/**
 * STEP 2: Nested "rating" object from the same API response.
 */
data class Rating(
    @SerializedName("rate") val rate: Double,
    @SerializedName("count") val count: Int
)

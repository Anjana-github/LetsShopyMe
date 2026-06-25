package com.example.letsshopyme.data.remote

import com.example.letsshopyme.data.model.Product
import retrofit2.http.GET
import retrofit2.http.Path

/**
 * STEP 1: This interface defines every network endpoint our app calls.
 * Retrofit generates the actual implementation at runtime — we only
 * declare WHAT each call looks like, not HOW the HTTP request is made.
 *
 * Base URL (configured in NetworkModule): https://fakestoreapi.com/
 */
interface ShopApiService {

    /**
     * STEP 2: GET https://fakestoreapi.com/products
     * Returns the full "global" product catalog used on the Home screen.
     */
    @GET("products")
    suspend fun getAllProducts(): List<Product>

    /**
     * STEP 3: GET https://fakestoreapi.com/products/{id}
     * Returns a single product's full detail — used on the Product Detail screen.
     */
    @GET("products/{id}")
    suspend fun getProductById(@Path("id") id: Int): Product

    /**
     * STEP 4: GET https://fakestoreapi.com/products/categories
     * Returns the list of category names, e.g. ["electronics", "jewelery", ...]
     */
    @GET("products/categories")
    suspend fun getCategories(): List<String>
}

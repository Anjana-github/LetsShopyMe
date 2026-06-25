package com.example.letsshopyme.data.repository

import com.example.letsshopyme.data.model.Product

/**
 * STEP 1: The Repository is the single source of truth for product
 * data, sitting between the ViewModel and the network layer.
 *
 * Why an interface? It lets us swap the real network implementation
 * (ProductRepositoryImpl) for a FAKE one in unit tests, without
 * touching any ViewModel code. This is what makes ViewModels testable
 * without ever hitting a real network.
 */
interface ProductRepository {

    /** STEP 2: Fetch the full product catalog ("global dataset"). */
    suspend fun getAllProducts(): List<Product>

    /** STEP 3: Fetch one product's details by its id. */
    suspend fun getProductById(id: Int): Product

    /** STEP 4: Fetch all available category names. */
    suspend fun getCategories(): List<String>
}

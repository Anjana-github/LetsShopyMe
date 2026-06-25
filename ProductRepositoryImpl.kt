package com.example.letsshopyme.data.repository

import com.example.letsshopyme.data.model.Product
import com.example.letsshopyme.data.remote.ShopApiService
import javax.inject.Inject

/**
 * STEP 1: The real implementation of ProductRepository.
 * It is handed a ShopApiService by Hilt (constructor injection —
 * see the @Inject constructor below) and simply forwards each call.
 *
 * Keeping this layer thin is intentional: all it does is delegate to
 * Retrofit. If we later wanted to add caching (e.g. a local database),
 * this is the ONLY class we'd need to change — ViewModels wouldn't
 * need to know anything changed.
 */
class ProductRepositoryImpl @Inject constructor(
    private val apiService: ShopApiService
) : ProductRepository {

    // STEP 2: Forwards to GET /products
    override suspend fun getAllProducts(): List<Product> {
        return apiService.getAllProducts()
    }

    // STEP 3: Forwards to GET /products/{id}
    override suspend fun getProductById(id: Int): Product {
        return apiService.getProductById(id)
    }

    // STEP 4: Forwards to GET /products/categories
    override suspend fun getCategories(): List<String> {
        return apiService.getCategories()
    }
}

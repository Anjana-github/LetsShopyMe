package com.example.letsshopyme.viewmodel

import com.example.letsshopyme.data.model.Product
import com.example.letsshopyme.data.repository.ProductRepository

/**
 * STEP 1: A fake, in-memory implementation of ProductRepository used
 * ONLY in tests. This is the payoff of having ProductRepository as an
 * interface: ViewModels never know whether they're talking to the
 * real network repository or this fake — they just call the same
 * functions.
 */
class FakeProductRepository : ProductRepository {

    var productsToReturn: List<Product> = emptyList()
    var shouldThrowError: Boolean = false
    var errorMessage: String = "Network error"

    override suspend fun getAllProducts(): List<Product> {
        if (shouldThrowError) throw RuntimeException(errorMessage)
        return productsToReturn
    }

    override suspend fun getProductById(id: Int): Product {
        if (shouldThrowError) throw RuntimeException(errorMessage)
        return productsToReturn.first { it.id == id }
    }

    override suspend fun getCategories(): List<String> {
        if (shouldThrowError) throw RuntimeException(errorMessage)
        return productsToReturn.map { it.category }.distinct()
    }
}

/** STEP 2: Small helper to build sample Product objects quickly in tests. */
fun sampleProduct(id: Int = 1, price: Double = 19.99): Product = Product(
    id = id,
    title = "Sample Product $id",
    price = price,
    description = "A sample product used for testing.",
    category = "test-category",
    image = "https://example.com/image$id.png",
    rating = null
)

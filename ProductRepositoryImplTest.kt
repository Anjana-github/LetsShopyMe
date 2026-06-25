package com.example.letsshopyme.repository

import com.example.letsshopyme.data.remote.ShopApiService
import com.example.letsshopyme.data.repository.ProductRepositoryImpl
import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.After
import org.junit.Before
import org.junit.Test
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/**
 * STEP 1: This test exercises the REAL network stack — Retrofit +
 * Gson parsing + ProductRepositoryImpl — but against a local
 * MockWebServer instead of the real fakestoreapi.com. This verifies
 * our JSON models and Retrofit interface are wired correctly without
 * depending on network access or an external server being up.
 */
class ProductRepositoryImplTest {

    private lateinit var mockWebServer: MockWebServer
    private lateinit var repository: ProductRepositoryImpl

    @Before
    fun setUp() {
        // STEP 2: Spin up a local HTTP server for this test only.
        mockWebServer = MockWebServer()
        mockWebServer.start()

        // STEP 3: Point Retrofit at the mock server's local URL instead
        // of the real fakestoreapi.com base URL.
        val retrofit = Retrofit.Builder()
            .baseUrl(mockWebServer.url("/"))
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val apiService = retrofit.create(ShopApiService::class.java)
        repository = ProductRepositoryImpl(apiService)
    }

    @After
    fun tearDown() {
        mockWebServer.shutdown()
    }

    @Test
    fun `getAllProducts parses a JSON array into a list of Product`() = runTest {
        // STEP 4: Queue up a canned JSON response.
        val json = """
            [
              {
                "id": 1,
                "title": "Test Backpack",
                "price": 109.95,
                "description": "A great backpack.",
                "category": "men's clothing",
                "image": "https://example.com/backpack.jpg",
                "rating": { "rate": 3.9, "count": 120 }
              }
            ]
        """.trimIndent()
        mockWebServer.enqueue(MockResponse().setResponseCode(200).setBody(json))

        // STEP 5: Act.
        val products = repository.getAllProducts()

        // STEP 6: Assert the JSON was parsed into our Kotlin model correctly.
        assertThat(products).hasSize(1)
        assertThat(products.first().title).isEqualTo("Test Backpack")
        assertThat(products.first().rating?.rate).isEqualTo(3.9)
    }

    @Test
    fun `getProductById hits the correct path and parses a single Product`() = runTest {
        val json = """
            {
              "id": 7,
              "title": "Test Watch",
              "price": 49.99,
              "description": "A nice watch.",
              "category": "jewelery",
              "image": "https://example.com/watch.jpg",
              "rating": { "rate": 4.5, "count": 50 }
            }
        """.trimIndent()
        mockWebServer.enqueue(MockResponse().setResponseCode(200).setBody(json))

        val product = repository.getProductById(7)

        assertThat(product.id).isEqualTo(7)
        assertThat(product.title).isEqualTo("Test Watch")

        // STEP 7: Verify Retrofit actually called the expected path.
        val recordedRequest = mockWebServer.takeRequest()
        assertThat(recordedRequest.path).isEqualTo("/products/7")
    }

    @Test
    fun `getCategories parses a JSON array of strings`() = runTest {
        val json = """["electronics", "jewelery", "men's clothing"]"""
        mockWebServer.enqueue(MockResponse().setResponseCode(200).setBody(json))

        val categories = repository.getCategories()

        assertThat(categories).containsExactly("electronics", "jewelery", "men's clothing")
    }
}

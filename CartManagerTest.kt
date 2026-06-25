package com.example.letsshopyme.viewmodel

import com.example.letsshopyme.cart.CartManager
import com.google.common.truth.Truth.assertThat
import org.junit.Before
import org.junit.Test

/**
 * STEP 1: Tests for CartManager — the shared, in-memory cart state
 * used across Home/Detail/Cart screens. No coroutines needed here
 * since all its operations are synchronous StateFlow updates.
 */
class CartManagerTest {

    private lateinit var cartManager: CartManager

    @Before
    fun setUp() {
        cartManager = CartManager()
    }

    @Test
    fun `adding a new product creates a line item with quantity 1`() {
        cartManager.addToCart(sampleProduct(1))

        val items = cartManager.items.value
        assertThat(items).hasSize(1)
        assertThat(items.first().quantity).isEqualTo(1)
    }

    @Test
    fun `adding the same product twice increments quantity instead of duplicating`() {
        cartManager.addToCart(sampleProduct(1))
        cartManager.addToCart(sampleProduct(1))

        val items = cartManager.items.value
        assertThat(items).hasSize(1)
        assertThat(items.first().quantity).isEqualTo(2)
    }

    @Test
    fun `decreasing quantity to zero removes the item`() {
        cartManager.addToCart(sampleProduct(1))
        cartManager.decreaseQuantity(1)

        assertThat(cartManager.items.value).isEmpty()
    }

    @Test
    fun `removeFromCart removes the matching item only`() {
        cartManager.addToCart(sampleProduct(1))
        cartManager.addToCart(sampleProduct(2))
        cartManager.removeFromCart(1)

        val items = cartManager.items.value
        assertThat(items).hasSize(1)
        assertThat(items.first().product.id).isEqualTo(2)
    }

    @Test
    fun `cartTotal sums price times quantity across all items`() {
        cartManager.addToCart(sampleProduct(1, price = 10.0))
        cartManager.addToCart(sampleProduct(1, price = 10.0)) // quantity becomes 2
        cartManager.addToCart(sampleProduct(2, price = 5.0))

        assertThat(cartManager.cartTotal()).isEqualTo(25.0) // (10*2) + (5*1)
    }

    @Test
    fun `clearCart empties all items`() {
        cartManager.addToCart(sampleProduct(1))
        cartManager.addToCart(sampleProduct(2))
        cartManager.clearCart()

        assertThat(cartManager.items.value).isEmpty()
    }
}

package com.example.letsshopyme.viewmodel

import com.example.letsshopyme.cart.CartManager
import com.example.letsshopyme.ui.cart.CartViewModel
import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.test.runTest
import org.junit.Rule
import org.junit.Test

/**
 * STEP 1: Tests for CartViewModel — checks it correctly forwards
 * actions to CartManager and computes totals.
 */
class CartViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @Test
    fun `cartTotal computes sum of item totals`() = runTest {
        val cartManager = CartManager()
        val viewModel = CartViewModel(cartManager)

        cartManager.addToCart(sampleProduct(1, price = 12.5))
        cartManager.addToCart(sampleProduct(2, price = 7.5))

        val total = viewModel.cartTotal(cartManager.items.value)
        assertThat(total).isEqualTo(20.0)
    }

    @Test
    fun `increaseQuantity delegates to CartManager`() = runTest {
        val cartManager = CartManager()
        val viewModel = CartViewModel(cartManager)
        cartManager.addToCart(sampleProduct(1))

        viewModel.increaseQuantity(1)

        assertThat(cartManager.items.value.first().quantity).isEqualTo(2)
    }

    @Test
    fun `removeItem delegates to CartManager`() = runTest {
        val cartManager = CartManager()
        val viewModel = CartViewModel(cartManager)
        cartManager.addToCart(sampleProduct(1))

        viewModel.removeItem(1)

        assertThat(cartManager.items.value).isEmpty()
    }

    @Test
    fun `clearCart empties the cart`() = runTest {
        val cartManager = CartManager()
        val viewModel = CartViewModel(cartManager)
        cartManager.addToCart(sampleProduct(1))
        cartManager.addToCart(sampleProduct(2))

        viewModel.clearCart()

        assertThat(cartManager.items.value).isEmpty()
    }
}

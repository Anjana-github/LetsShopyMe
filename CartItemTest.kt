package com.example.letsshopyme.repository

import com.example.letsshopyme.data.model.CartItem
import com.example.letsshopyme.data.model.Product
import com.google.common.truth.Truth.assertThat
import org.junit.Test

/**
 * STEP 1: A tiny but useful test for CartItem's computed totalPrice
 * property — this is the kind of pure-data-class test that's cheap
 * to write and catches simple math regressions early.
 */
class CartItemTest {

    @Test
    fun `totalPrice multiplies product price by quantity`() {
        val product = Product(
            id = 1,
            title = "Test Item",
            price = 9.5,
            description = "desc",
            category = "cat",
            image = "img",
            rating = null
        )
        val cartItem = CartItem(product = product, quantity = 3)

        assertThat(cartItem.totalPrice).isEqualTo(28.5)
    }
}

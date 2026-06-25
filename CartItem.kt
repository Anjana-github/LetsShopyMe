package com.example.letsshopyme.data.model

/**
 * STEP 1: Represents one line item in the shopping cart —
 * a Product plus how many of it the user has added.
 * This is a purely local/in-memory model (FakeStoreAPI's own
 * cart endpoints aren't persistent, so we manage the cart
 * ourselves on-device, which is realistic for a real app's
 * "local cart, sync on checkout" pattern too).
 */
data class CartItem(
    val product: Product,
    val quantity: Int
) {
    val totalPrice: Double
        get() = product.price * quantity
}

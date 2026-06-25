package com.example.letsshopyme.cart

import com.example.letsshopyme.data.model.CartItem
import com.example.letsshopyme.data.model.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

/**
 * STEP 1: CartManager holds the shopping cart contents in memory and
 * is shared by every Fragment/ViewModel that needs it (Home, Detail,
 * Cart). Hilt's @Singleton scope guarantees there is only ONE instance
 * for the whole app, so adding a product on the Detail screen is
 * immediately reflected on the Cart screen.
 *
 * It exposes a StateFlow so any screen can collect live updates.
 */
@Singleton
class CartManager @Inject constructor() {

    // STEP 2: Backing mutable state, private so only this class can change it.
    private val _items = MutableStateFlow<List<CartItem>>(emptyList())

    // STEP 3: Public read-only stream the UI/ViewModels observe.
    val items: StateFlow<List<CartItem>> = _items.asStateFlow()

    /**
     * STEP 4: Adds a product to the cart, or increments its quantity
     * if it's already present.
     */
    fun addToCart(product: Product) {
        val current = _items.value
        val existing = current.find { it.product.id == product.id }

        _items.value = if (existing != null) {
            current.map {
                if (it.product.id == product.id) it.copy(quantity = it.quantity + 1) else it
            }
        } else {
            current + CartItem(product = product, quantity = 1)
        }
    }

    /** STEP 5: Removes one full line item from the cart. */
    fun removeFromCart(productId: Int) {
        _items.value = _items.value.filterNot { it.product.id == productId }
    }

    /** STEP 6: Increases quantity for an item already in the cart. */
    fun increaseQuantity(productId: Int) {
        _items.value = _items.value.map {
            if (it.product.id == productId) it.copy(quantity = it.quantity + 1) else it
        }
    }

    /**
     * STEP 7: Decreases quantity; removes the item entirely if it
     * would drop to zero.
     */
    fun decreaseQuantity(productId: Int) {
        _items.value = _items.value.mapNotNull {
            if (it.product.id == productId) {
                val newQty = it.quantity - 1
                if (newQty <= 0) null else it.copy(quantity = newQty)
            } else {
                it
            }
        }
    }

    /** STEP 8: Total price across every item in the cart. */
    fun cartTotal(): Double = _items.value.sumOf { it.totalPrice }

    /** STEP 9: Empties the cart, e.g. after checkout. */
    fun clearCart() {
        _items.value = emptyList()
    }
}

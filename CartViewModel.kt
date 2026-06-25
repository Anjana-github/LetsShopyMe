package com.example.letsshopyme.ui.cart

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.letsshopyme.cart.CartManager
import com.example.letsshopyme.data.model.CartItem
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

/**
 * STEP 1: CartViewModel is a thin wrapper around the shared
 * CartManager singleton, exposing its state to the Compose Cart
 * screen and forwarding user actions (increase/decrease/remove).
 */
@HiltViewModel
class CartViewModel @Inject constructor(
    private val cartManager: CartManager
) : ViewModel() {

    // STEP 2: Expose the cart's current contents as Compose-observable state.
    val cartItems: StateFlow<List<CartItem>> = cartManager.items
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    /** STEP 3: Computed total — recalculated whenever cartItems changes. */
    fun cartTotal(items: List<CartItem>): Double = items.sumOf { it.totalPrice }

    fun increaseQuantity(productId: Int) = cartManager.increaseQuantity(productId)

    fun decreaseQuantity(productId: Int) = cartManager.decreaseQuantity(productId)

    fun removeItem(productId: Int) = cartManager.removeFromCart(productId)

    fun clearCart() = cartManager.clearCart()
}

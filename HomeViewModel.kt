package com.example.letsshopyme.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.letsshopyme.cart.CartManager
import com.example.letsshopyme.data.model.Product
import com.example.letsshopyme.data.remote.ApiResult
import com.example.letsshopyme.data.repository.ProductRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * STEP 1: HomeViewModel drives the Home screen — it fetches the
 * global product catalog from the Repository and exposes it as an
 * ApiResult<List<Product>> the Compose UI can react to (Loading /
 * Success / Error).
 *
 * @HiltViewModel + @Inject constructor lets Hilt automatically supply
 * the ProductRepository and CartManager dependencies — no manual
 * wiring needed in the Fragment.
 */
@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: ProductRepository,
    private val cartManager: CartManager
) : ViewModel() {

    // STEP 2: Backing mutable state for the product list.
    private val _productsState =
        MutableStateFlow<ApiResult<List<Product>>>(ApiResult.Loading)
    val productsState: StateFlow<ApiResult<List<Product>>> = _productsState.asStateFlow()

    // STEP 3: Number of items currently in the cart, shown as a badge.
    val cartItemCount: StateFlow<Int> = cartManager.items
        .map { items -> items.sumOf { it.quantity } }
        .stateIn(
            scope = viewModelScope,
            started = kotlinx.coroutines.flow.SharingStarted.WhileSubscribed(5000),
            initialValue = 0
        )

    init {
        // STEP 4: Kick off the first load as soon as the ViewModel is created.
        loadProducts()
    }

    /**
     * STEP 5: Fetches the product catalog. Wrapped in try/catch so a
     * network failure turns into an ApiResult.Error instead of crashing.
     */
    fun loadProducts() {
        viewModelScope.launch {
            _productsState.value = ApiResult.Loading
            try {
                val products = repository.getAllProducts()
                _productsState.value = ApiResult.Success(products)
            } catch (e: Exception) {
                _productsState.value = ApiResult.Error(e.message ?: "Something went wrong")
            }
        }
    }

    /** STEP 6: Called when the user taps "Add to cart" on a product card. */
    fun addToCart(product: Product) {
        cartManager.addToCart(product)
    }
}

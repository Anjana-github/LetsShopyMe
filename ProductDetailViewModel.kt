package com.example.letsshopyme.ui.detail

import androidx.lifecycle.SavedStateHandle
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
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * STEP 1: Drives the Product Detail screen. It receives the selected
 * product's id via SavedStateHandle (Hilt automatically wires the
 * Fragment's navigation arguments into this) and fetches that one
 * product's full details from the Repository.
 */
@HiltViewModel
class ProductDetailViewModel @Inject constructor(
    private val repository: ProductRepository,
    private val cartManager: CartManager,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    // STEP 2: Pull the product id passed in via navigation arguments.
    private val productId: Int =
        savedStateHandle.get<Int>(ProductDetailFragment.ARG_PRODUCT_ID) ?: -1

    private val _productState =
        MutableStateFlow<ApiResult<Product>>(ApiResult.Loading)
    val productState: StateFlow<ApiResult<Product>> = _productState.asStateFlow()

    private val _addedToCartEvent = MutableStateFlow(false)
    val addedToCartEvent: StateFlow<Boolean> = _addedToCartEvent.asStateFlow()

    init {
        loadProduct()
    }

    /** STEP 3: Fetch the single product's details. */
    fun loadProduct() {
        viewModelScope.launch {
            _productState.value = ApiResult.Loading
            try {
                val product = repository.getProductById(productId)
                _productState.value = ApiResult.Success(product)
            } catch (e: Exception) {
                _productState.value = ApiResult.Error(e.message ?: "Unable to load product")
            }
        }
    }

    /** STEP 4: Add the currently displayed product to the shared cart. */
    fun addToCart(product: Product) {
        cartManager.addToCart(product)
        _addedToCartEvent.value = true
    }

    /** STEP 5: Resets the "added to cart" one-shot event after it's shown. */
    fun onAddedToCartEventConsumed() {
        _addedToCartEvent.value = false
    }
}

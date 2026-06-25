package com.example.letsshopyme.viewmodel

import androidx.lifecycle.SavedStateHandle
import com.example.letsshopyme.data.remote.ApiResult
import com.example.letsshopyme.ui.detail.ProductDetailFragment
import com.example.letsshopyme.ui.detail.ProductDetailViewModel
import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.test.runTest
import org.junit.Rule
import org.junit.Test

/**
 * STEP 1: Tests for ProductDetailViewModel. We construct a
 * SavedStateHandle manually (passing the product id the same way
 * Hilt/Navigation would at runtime) instead of needing a real
 * Fragment or Navigation component.
 */
class ProductDetailViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private fun createViewModel(
        repository: FakeProductRepository,
        productId: Int
    ): ProductDetailViewModel {
        val savedStateHandle = SavedStateHandle(
            mapOf(ProductDetailFragment.ARG_PRODUCT_ID to productId)
        )
        return ProductDetailViewModel(repository, newTestCartManager(), savedStateHandle)
    }

    @Test
    fun `loadProduct emits Success with the matching product`() = runTest {
        val repository = FakeProductRepository().apply {
            productsToReturn = listOf(sampleProduct(1), sampleProduct(2))
        }
        val viewModel = createViewModel(repository, productId = 2)

        val state = viewModel.productState.value
        assertThat(state).isInstanceOf(ApiResult.Success::class.java)
        assertThat((state as ApiResult.Success).data.id).isEqualTo(2)
    }

    @Test
    fun `loadProduct emits Error when repository throws`() = runTest {
        val repository = FakeProductRepository().apply {
            shouldThrowError = true
            errorMessage = "Product not found"
        }
        val viewModel = createViewModel(repository, productId = 99)

        val state = viewModel.productState.value
        assertThat(state).isInstanceOf(ApiResult.Error::class.java)
        assertThat((state as ApiResult.Error).message).isEqualTo("Product not found")
    }

    @Test
    fun `addToCart sets addedToCartEvent to true`() = runTest {
        val repository = FakeProductRepository().apply {
            productsToReturn = listOf(sampleProduct(1))
        }
        val viewModel = createViewModel(repository, productId = 1)

        viewModel.addToCart(sampleProduct(1))

        assertThat(viewModel.addedToCartEvent.value).isTrue()
    }

    @Test
    fun `onAddedToCartEventConsumed resets the event flag`() = runTest {
        val repository = FakeProductRepository().apply {
            productsToReturn = listOf(sampleProduct(1))
        }
        val viewModel = createViewModel(repository, productId = 1)

        viewModel.addToCart(sampleProduct(1))
        viewModel.onAddedToCartEventConsumed()

        assertThat(viewModel.addedToCartEvent.value).isFalse()
    }
}

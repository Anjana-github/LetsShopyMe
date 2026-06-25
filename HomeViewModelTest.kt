package com.example.letsshopyme.viewmodel

import com.example.letsshopyme.data.remote.ApiResult
import com.example.letsshopyme.ui.home.HomeViewModel
import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.test.runTest
import org.junit.Rule
import org.junit.Test

/**
 * STEP 1: Tests for HomeViewModel. We inject a FakeProductRepository
 * and a real (but in-memory) CartManager directly via the
 * constructor — no Hilt needed for unit tests.
 */
class HomeViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private lateinit var fakeRepository: FakeProductRepository
    private lateinit var viewModel: HomeViewModel

    private fun createViewModel() {
        viewModel = HomeViewModel(fakeRepository, newTestCartManager())
    }

    @Test
    fun `loadProducts emits Success with product list on happy path`() = runTest {
        // STEP 2: Arrange — fake repository returns 2 sample products.
        fakeRepository = FakeProductRepository().apply {
            productsToReturn = listOf(sampleProduct(1), sampleProduct(2))
        }
        createViewModel()

        // STEP 3: Assert — state should be Success with those 2 products.
        val state = viewModel.productsState.value
        assertThat(state).isInstanceOf(ApiResult.Success::class.java)
        val products = (state as ApiResult.Success).data
        assertThat(products).hasSize(2)
    }

    @Test
    fun `loadProducts emits Error when repository throws`() = runTest {
        // STEP 4: Arrange — fake repository configured to throw.
        fakeRepository = FakeProductRepository().apply {
            shouldThrowError = true
            errorMessage = "No internet connection"
        }
        createViewModel()

        // STEP 5: Assert — state should be Error with that message.
        val state = viewModel.productsState.value
        assertThat(state).isInstanceOf(ApiResult.Error::class.java)
        assertThat((state as ApiResult.Error).message).isEqualTo("No internet connection")
    }

    @Test
    fun `addToCart increases cartItemCount`() = runTest {
        fakeRepository = FakeProductRepository().apply {
            productsToReturn = listOf(sampleProduct(1))
        }
        createViewModel()

        // STEP 6: Act — add the same product to the cart.
        viewModel.addToCart(sampleProduct(1))

        // STEP 7: Assert — cart count reflects the addition.
        assertThat(viewModel.cartItemCount.value).isEqualTo(1)
    }

    @Test
    fun `retrying loadProducts after an error can succeed`() = runTest {
        // STEP 8: Start failing, then "fix" the network and retry.
        fakeRepository = FakeProductRepository().apply {
            shouldThrowError = true
        }
        createViewModel()
        assertThat(viewModel.productsState.value).isInstanceOf(ApiResult.Error::class.java)

        fakeRepository.shouldThrowError = false
        fakeRepository.productsToReturn = listOf(sampleProduct(5))
        viewModel.loadProducts()

        assertThat(viewModel.productsState.value).isInstanceOf(ApiResult.Success::class.java)
    }
}

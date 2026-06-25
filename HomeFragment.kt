package com.example.letsshopyme.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.ui.platform.ComposeView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.letsshopyme.R
import com.example.letsshopyme.ui.detail.ProductDetailFragment
import com.example.letsshopyme.ui.theme.LetsShopyMeTheme
import dagger.hilt.android.AndroidEntryPoint

/**
 * STEP 1: @AndroidEntryPoint marks this Fragment as a Hilt injection
 * target, which is required for `by viewModels()` below to receive a
 * Hilt-built HomeViewModel (with its Repository/CartManager already
 * injected).
 */
@AndroidEntryPoint
class HomeFragment : Fragment() {

    // STEP 2: Hilt automatically provides this ViewModel's dependencies.
    private val viewModel: HomeViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // STEP 3: As with the other screens, we host pure Compose UI
        // inside a ComposeView instead of an XML layout.
        return ComposeView(requireContext()).apply {
            setContent {
                LetsShopyMeTheme {
                    HomeScreen(
                        viewModel = viewModel,
                        onProductClick = { productId ->
                            // STEP 4: Navigate to the Detail screen, passing the
                            // product id via a plain Bundle (no Safe Args needed).
                            val bundle = Bundle().apply {
                                putInt(ProductDetailFragment.ARG_PRODUCT_ID, productId)
                            }
                            findNavController().navigate(R.id.action_home_to_detail, bundle)
                        },
                        onCartClick = {
                            // STEP 5: Navigate to the Cart screen.
                            findNavController().navigate(R.id.action_home_to_cart)
                        }
                    )
                }
            }
        }
    }
}

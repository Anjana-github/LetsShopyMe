package com.example.letsshopyme.ui.detail

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.ui.platform.ComposeView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.letsshopyme.ui.theme.LetsShopyMeTheme
import dagger.hilt.android.AndroidEntryPoint

/**
 * STEP 1: Hosts the Compose ProductDetailScreen. The selected
 * product's id arrives via Fragment arguments (set by HomeFragment
 * when navigating here) and Hilt forwards it into the ViewModel's
 * SavedStateHandle automatically.
 */
@AndroidEntryPoint
class ProductDetailFragment : Fragment() {

    private val viewModel: ProductDetailViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return ComposeView(requireContext()).apply {
            setContent {
                LetsShopyMeTheme {
                    ProductDetailScreen(
                        viewModel = viewModel,
                        onBackClick = { findNavController().popBackStack() }
                    )
                }
            }
        }
    }

    companion object {
        /** STEP 2: Bundle key used to pass the selected product id. */
        const val ARG_PRODUCT_ID = "product_id"
    }
}

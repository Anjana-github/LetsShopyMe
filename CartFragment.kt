package com.example.letsshopyme.ui.cart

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
 * STEP 1: Hosts the Compose CartScreen. Like the other Fragments,
 * its only job is wiring Compose into the Fragment lifecycle and
 * handling navigation (back press here).
 */
@AndroidEntryPoint
class CartFragment : Fragment() {

    private val viewModel: CartViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return ComposeView(requireContext()).apply {
            setContent {
                LetsShopyMeTheme {
                    CartScreen(
                        viewModel = viewModel,
                        onBackClick = { findNavController().popBackStack() }
                    )
                }
            }
        }
    }
}

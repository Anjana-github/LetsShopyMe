package com.example.letsshopyme.ui.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Snackbar
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.letsshopyme.data.model.Product
import com.example.letsshopyme.data.remote.ApiResult
import com.example.letsshopyme.ui.common.ShopLoadingAnimation
import com.example.letsshopyme.ui.theme.ShopPink
import kotlinx.coroutines.delay

/**
 * STEP 1: The Product Detail screen — shows a big product image,
 * title, price, rating, description, and an "Add to Cart" button.
 * Reacts to ApiResult exactly the same way HomeScreen does, for
 * consistent loading/error handling app-wide.
 */
@Composable
fun ProductDetailScreen(
    viewModel: ProductDetailViewModel,
    onBackClick: () -> Unit
) {
    val state by viewModel.productState.collectAsState()
    val addedToCart by viewModel.addedToCartEvent.collectAsState()

    // STEP 2: Show a brief confirmation Snackbar-style message, then
    // auto-dismiss it after 1.5 seconds.
    LaunchedEffect(addedToCart) {
        if (addedToCart) {
            delay(1500)
            viewModel.onAddedToCartEventConsumed()
        }
    }

    Surface(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize()) {
            TopAppBar(
                title = { Text("Product Details") },
                navigationIcon = {
                    androidx.compose.material3.IconButton(onClick = onBackClick) {
                        androidx.compose.material3.Icon(
                            imageVector = androidx.compose.material.icons.Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )

            when (state) {
                is ApiResult.Loading -> ShopLoadingAnimation(modifier = Modifier.fillMaxSize())

                is ApiResult.Success -> {
                    val product = (state as ApiResult.Success<Product>).data
                    DetailContent(
                        product = product,
                        onAddToCart = { viewModel.addToCart(product) }
                    )
                }

                is ApiResult.Error -> {
                    val message = (state as ApiResult.Error).message
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("Oops! $message")
                        Button(onClick = { viewModel.loadProduct() }, modifier = Modifier.padding(top = 12.dp)) {
                            Text("Retry")
                        }
                    }
                }
            }

            // STEP 3: Lightweight "added to cart" confirmation banner.
            if (addedToCart) {
                Snackbar(modifier = Modifier.padding(12.dp)) {
                    Text("Added to cart!")
                }
            }
        }
    }
}

/** STEP 4: The actual scrollable detail content once data has loaded. */
@Composable
private fun DetailContent(product: Product, onAddToCart: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        AsyncImage(
            model = product.image,
            contentDescription = product.title,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .fillMaxWidth()
                .height(260.dp)
        )

        Text(
            text = product.title,
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(top = 16.dp)
        )

        Text(
            text = "$%.2f".format(product.price),
            style = MaterialTheme.typography.titleMedium,
            color = ShopPink,
            modifier = Modifier.padding(top = 6.dp)
        )

        product.rating?.let { rating ->
            Text(
                text = "\u2B50 ${rating.rate} (${rating.count} reviews)",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(top = 4.dp)
            )
        }

        Text(
            text = product.description,
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(top = 16.dp)
        )

        Button(
            onClick = onAddToCart,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 24.dp)
        ) {
            Text("Add to Cart")
        }
    }
}

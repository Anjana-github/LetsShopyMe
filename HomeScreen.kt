package com.example.letsshopyme.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.letsshopyme.R
import com.example.letsshopyme.data.model.Product
import com.example.letsshopyme.data.remote.ApiResult
import com.example.letsshopyme.ui.common.ShopLoadingAnimation
import com.example.letsshopyme.ui.theme.ShopPink

/**
 * STEP 1: The full Home screen. It collects state from HomeViewModel
 * and renders one of three things: loading animation, the product
 * grid (with banner above it), or an error message with a retry button.
 *
 * Notice this Composable has NO networking or business logic — it
 * just reads `viewModel.productsState` and reacts.
 */
@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
    onProductClick: (Int) -> Unit,
    onCartClick: () -> Unit
) {
    val state by viewModel.productsState.collectAsState()
    val cartCount by viewModel.cartItemCount.collectAsState()

    Surface(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize()) {

            // STEP 2: Top bar with app name + cart icon showing item count.
            TopAppBar(
                title = { Text("LetsShopyMe") },
                actions = {
                    CartBadge(count = cartCount, onClick = onCartClick)
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )

            when (state) {
                // STEP 3: Loading -> show our pink/green animated spinner.
                is ApiResult.Loading -> {
                    ShopLoadingAnimation(modifier = Modifier.fillMaxSize())
                }

                // STEP 4: Success -> show the banner + scrollable product grid.
                is ApiResult.Success -> {
                    val products = (state as ApiResult.Success<List<Product>>).data
                    ProductGridWithBanner(
                        products = products,
                        onProductClick = onProductClick,
                        onAddToCart = { viewModel.addToCart(it) }
                    )
                }

                // STEP 5: Error -> show message + retry button.
                is ApiResult.Error -> {
                    val message = (state as ApiResult.Error).message
                    ErrorState(message = message, onRetry = { viewModel.loadProducts() })
                }
            }
        }
    }
}

/**
 * STEP 6: Combines the auto-sliding banner with the grid of product
 * cards underneath, all inside one scrollable LazyVerticalGrid (the
 * banner is the grid's single full-width header item).
 */
@Composable
private fun ProductGridWithBanner(
    products: List<Product>,
    onProductClick: (Int) -> Unit,
    onAddToCart: (Product) -> Unit
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        contentPadding = PaddingValues(bottom = 24.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        // STEP 7: A full-width header row containing the banner.
        item(span = { androidx.compose.foundation.lazy.grid.GridItemSpan(2) }) {
            Column {
                AutoSlidingBanner(modifier = Modifier.padding(top = 8.dp))
                Text(
                    text = "Shop our products",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(start = 16.dp, top = 12.dp, bottom = 4.dp)
                )
            }
        }

        items(products) { product ->
            ProductCard(
                product = product,
                onClick = { onProductClick(product.id) },
                onAddToCart = { onAddToCart(product) }
            )
        }
    }
}

/**
 * STEP 8: A single product card in the grid — image, title, price,
 * and an "Add" button.
 */
@Composable
private fun ProductCard(
    product: Product,
    onClick: () -> Unit,
    onAddToCart: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(modifier = Modifier.padding(10.dp)) {
            AsyncImage(
                model = product.image,
                contentDescription = product.title,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp)
            )
            Text(
                text = product.title,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = "$%.2f".format(product.price),
                style = MaterialTheme.typography.titleMedium,
                color = ShopPink,
                modifier = Modifier.padding(top = 4.dp)
            )
            Button(
                onClick = onAddToCart,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
            ) {
                Text("Add to Cart")
            }
        }
    }
}

/** STEP 9: Cart icon in the top bar with a small badge showing item count. */
@Composable
private fun CartBadge(count: Int, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .padding(end = 12.dp)
    ) {
        androidx.compose.material3.IconButton(onClick = onClick) {
            androidx.compose.material3.Icon(
                painter = androidx.compose.ui.res.painterResource(id = R.drawable.ic_cart),
                contentDescription = "Cart"
            )
        }
        if (count > 0) {
            Surface(
                color = MaterialTheme.colorScheme.secondary,
                shape = androidx.compose.foundation.shape.CircleShape,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 2.dp, end = 2.dp)
            ) {
                Text(
                    text = count.toString(),
                    modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSecondary
                )
            }
        }
    }
}

/** STEP 10: Simple error UI with a retry action. */
@Composable
private fun ErrorState(message: String, onRetry: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Oops! $message", style = MaterialTheme.typography.bodyLarge)
        Button(onClick = onRetry, modifier = Modifier.padding(top = 16.dp)) {
            Text("Retry")
        }
    }
}

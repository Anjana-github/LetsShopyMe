package com.example.letsshopyme.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.letsshopyme.ui.theme.ShopGreen
import com.example.letsshopyme.ui.theme.ShopGreenLight
import com.example.letsshopyme.ui.theme.ShopPink
import com.example.letsshopyme.ui.theme.ShopPinkLight
import kotlinx.coroutines.delay

/**
 * STEP 1: Static data for our promo banners. In a real app this might
 * come from the backend, but for this demo we keep it simple and local.
 */
data class BannerItem(
    val title: String,
    val subtitle: String,
    val backgroundColor: Color
)

private val bannerItems = listOf(
    BannerItem("Big Summer Sale", "Up to 50% off selected items", ShopPink),
    BannerItem("New Arrivals", "Fresh styles just landed", ShopGreen),
    BannerItem("Free Shipping", "On all orders over $50", ShopPinkLight),
    BannerItem("Members Reward", "Earn points on every purchase", ShopGreenLight)
)

/**
 * STEP 2: An auto-sliding banner carousel for the top of the Home
 * screen. Built with Compose's HorizontalPager — it shows one banner
 * at a time and automatically advances to the next every 3 seconds,
 * looping back to the first after the last.
 */
@Composable
fun AutoSlidingBanner(modifier: Modifier = Modifier) {
    val pagerState = rememberPagerState(initialPage = 0) { bannerItems.size }

    // STEP 3: This LaunchedEffect runs once and loops forever, advancing
    // the pager every 3 seconds — this is what makes it "auto-sliding".
    LaunchedEffect(pagerState) {
        while (true) {
            delay(3000)
            val nextPage = (pagerState.currentPage + 1) % bannerItems.size
            pagerState.animateScrollToPage(nextPage)
        }
    }

    Box(modifier = modifier.fillMaxWidth()) {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .fillMaxWidth()
                .height(160.dp)
        ) { page ->
            BannerSlide(bannerItems[page])
        }

        // STEP 4: Dot indicators showing which banner is currently active.
        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 10.dp)
        ) {
            repeat(bannerItems.size) { index ->
                val isSelected = pagerState.currentPage == index
                Box(
                    modifier = Modifier
                        .padding(horizontal = 3.dp)
                        .height(8.dp)
                        .width(if (isSelected) 20.dp else 8.dp)
                        .clip(CircleShape)
                        .background(if (isSelected) ShopPink else Color.White.copy(alpha = 0.6f))
                )
            }
        }
    }
}

/**
 * STEP 5: A single banner "slide" — a rounded, colored card with
 * title + subtitle text. Kept simple/flat so it stays "attractive but
 * simple" as requested.
 */
@Composable
private fun BannerSlide(item: BannerItem) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(160.dp)
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(item.backgroundColor)
            .padding(20.dp)
    ) {
        Column {
            Text(
                text = item.title,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.titleLarge
            )
            Text(
                text = item.subtitle,
                color = Color.White.copy(alpha = 0.9f),
                modifier = Modifier.padding(top = 6.dp)
            )
        }
    }
}

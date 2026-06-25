package com.example.letsshopyme.ui.common

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.example.letsshopyme.ui.theme.ShopGreen
import com.example.letsshopyme.ui.theme.ShopPink

/**
 * STEP 1: A custom loading spinner used everywhere the app is
 * fetching data (Home, Detail, Cart). Instead of the default Material
 * spinner, we draw our own arc that sweeps using the brand's pink ->
 * light green gradient, so loading states feel on-brand.
 *
 * `rememberInfiniteTransition` + `animateFloat` create a value that
 * loops from 0f to 360f forever — we use it as the rotation angle.
 */
@Composable
fun ShopLoadingAnimation(modifier: Modifier = Modifier) {
    // STEP 2: An infinitely repeating animation driving the rotation.
    val transition = rememberInfiniteTransition(label = "loadingRotation")
    val rotation by transition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1100, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "rotationValue"
    )

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.size(56.dp)) {
            // STEP 3: A sweeping arc gradient from pink to light green.
            val brush = Brush.sweepGradient(listOf(ShopPink, ShopGreen, ShopPink))
            rotate(rotation) {
                drawArc(
                    brush = brush,
                    startAngle = 0f,
                    sweepAngle = 270f,
                    useCenter = false,
                    style = Stroke(width = 8f, cap = androidx.compose.ui.graphics.StrokeCap.Round),
                    size = Size(size.width, size.height)
                )
            }
        }
    }
}

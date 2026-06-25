package com.example.letsshopyme.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/**
 * STEP 1: Light color scheme — pink as primary, light green as
 * secondary, used across all our Compose screens.
 */
private val LightColors = lightColorScheme(
    primary = ShopPink,
    onPrimary = ShopOnPrimary,
    primaryContainer = ShopPinkLight,
    secondary = ShopGreen,
    onSecondary = ShopOnPrimary,
    secondaryContainer = ShopGreenLight,
    background = ShopBackground,
    surface = ShopSurface,
    onSurface = ShopOnSurface,
    error = ShopError
)

/**
 * STEP 2: A simple dark variant, kept consistent with the same
 * brand colors but suited to dark backgrounds.
 */
private val DarkColors = darkColorScheme(
    primary = ShopPinkLight,
    onPrimary = ShopPinkDark,
    primaryContainer = ShopPinkDark,
    secondary = ShopGreenLight,
    onSecondary = ShopGreenDark,
    secondaryContainer = ShopGreenDark,
    background = Color(0xFF1C1B1F),
    surface = Color(0xFF1C1B1F),
    onSurface = Color(0xFFE6E1E5),
    error = ShopError
)

private val ShopTypography = Typography(
    titleLarge = TextStyle(fontWeight = FontWeight.Bold, fontSize = 22.sp),
    titleMedium = TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 18.sp),
    bodyLarge = TextStyle(fontWeight = FontWeight.Normal, fontSize = 16.sp),
    bodyMedium = TextStyle(fontWeight = FontWeight.Normal, fontSize = 14.sp),
    labelLarge = TextStyle(fontWeight = FontWeight.Medium, fontSize = 14.sp)
)

/**
 * STEP 3: The single entry point every Compose screen wraps itself in:
 * LetsShopyMeTheme { ...screen content... }
 * This guarantees every screen shares the same pink/green palette and
 * typography automatically.
 */
@Composable
fun LetsShopyMeTheme(
    darkTheme: Boolean = androidx.compose.foundation.isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) DarkColors else LightColors
    MaterialTheme(
        colorScheme = colors,
        typography = ShopTypography,
        content = content
    )
}

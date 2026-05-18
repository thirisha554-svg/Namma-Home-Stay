package com.example.nammahomestays.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// =====================
// COLORS
// =====================

val Terracotta = Color(0xFFC75B39)
val TerracottaDark = Color(0xFFA84A2D)

val ForestGreen = Color(0xFF2D6A4F)
val ForestGreenLight = Color(0xFF40916C)

val GoldenAmber = Color(0xFFD4A017)

val WarmCream = Color(0xFFFFF8F0)
val SoftWhite = Color(0xFFFFFBF7)

val DeepBrown = Color(0xFF3D2B1F)
val WarmBrown = Color(0xFF8B6914)
val LightBrown = Color(0xFFB8956A)

val SageGreen = Color(0xFF8FBC8F)

val SoftRed = Color(0xFFE07A5F)
val SoftYellow = Color(0xFFF2CC8F)

// =====================
// LIGHT THEME
// =====================

private val LightColorScheme = lightColorScheme(

    primary = Terracotta,
    onPrimary = Color.White,

    primaryContainer = Color(0xFFFFE8E0),
    onPrimaryContainer = TerracottaDark,

    secondary = ForestGreen,
    onSecondary = Color.White,

    secondaryContainer = Color(0xFFD8F3E8),
    onSecondaryContainer = ForestGreen,

    tertiary = GoldenAmber,
    onTertiary = DeepBrown,

    tertiaryContainer = Color(0xFFFFF3D4),
    onTertiaryContainer = WarmBrown,

    background = WarmCream,
    onBackground = DeepBrown,

    surface = SoftWhite,
    onSurface = DeepBrown,

    surfaceVariant = Color(0xFFF5EDE4),
    onSurfaceVariant = WarmBrown,

    error = SoftRed,
    onError = Color.White,

    outline = LightBrown,
    outlineVariant = Color(0xFFE8DDD0),

    scrim = Color.Black.copy(alpha = 0.4f)
)

// =====================
// DARK THEME
// =====================

private val DarkColorScheme = darkColorScheme(

    primary = Color(0xFFE88B6A),
    onPrimary = DeepBrown,

    primaryContainer = TerracottaDark,
    onPrimaryContainer = Color(0xFFFFE8E0),

    secondary = ForestGreenLight,
    onSecondary = DeepBrown,

    secondaryContainer = Color(0xFF1B4332),
    onSecondaryContainer = Color(0xFFD8F3E8),

    tertiary = SoftYellow,
    onTertiary = DeepBrown,

    tertiaryContainer = WarmBrown,
    onTertiaryContainer = Color(0xFFFFF3D4),

    background = Color(0xFF1A1410),
    onBackground = Color(0xFFF5EDE4),

    surface = Color(0xFF231B15),
    onSurface = Color(0xFFF5EDE4),

    surfaceVariant = Color(0xFF2D241C),
    onSurfaceVariant = Color(0xFFB8956A),

    error = Color(0xFFFFA07A),
    onError = DeepBrown,

    outline = Color(0xFF6B5B4F),
    outlineVariant = Color(0xFF3D2B1F),

    scrim = Color.Black.copy(alpha = 0.6f)
)

// =====================
// APP THEME
// =====================

@Composable
fun AppTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {

    val colorScheme =
        if (darkTheme) {
            DarkColorScheme
        } else {
            LightColorScheme
        }

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}
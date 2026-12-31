package com.example.ui.theme

import android.app.Activity
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat

val LocalFontScale = staticCompositionLocalOf { 1.0f }

private val LightColorScheme = lightColorScheme(
    primary = RoyalEmerald,
    onPrimary = Color.White,
    primaryContainer = RoyalEmeraldContainer,
    onPrimaryContainer = RoyalEmeraldDark,
    secondary = RoyalGold,
    onSecondary = Color.White,
    secondaryContainer = RoyalGoldSoft,
    onSecondaryContainer = RoyalGoldDark,
    tertiary = RoyalEmeraldLight,
    onTertiary = Color.White,
    background = WarmCream,
    onBackground = LightTextPrimary,
    surface = WarmCreamSurface,
    onSurface = LightTextPrimary,
    surfaceVariant = WarmCreamVariant,
    onSurfaceVariant = LightTextSecondary,
    outline = WarmCreamBorder,
    outlineVariant = Color(0xFFE2DBCA),
    error = WrongRed,
    onError = Color.White,
    errorContainer = WrongRedBg,
    onErrorContainer = WrongRed
)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF34D399),
    onPrimary = DarkBackground,
    primaryContainer = RoyalEmerald,
    onPrimaryContainer = Color(0xFFD7F0DF),
    secondary = RoyalGoldBright,
    onSecondary = DarkBackground,
    secondaryContainer = Color(0xFF4B2B08),
    onSecondaryContainer = Color(0xFFFDE68A),
    tertiary = RoyalGold,
    onTertiary = Color.White,
    background = DarkBackground,
    onBackground = DarkTextPrimary,
    surface = DarkSurface,
    onSurface = DarkTextPrimary,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkTextSecondary,
    outline = DarkBorder,
    outlineVariant = Color(0xFF1F3B2F),
    error = LedRed,
    onError = DarkBackground,
    errorContainer = Color(0xFF451414),
    onErrorContainer = Color(0xFFFECACA)
)

val AppShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun BiharBoardTheme(
    darkTheme: Boolean = false,
    fontScale: Float = 1.0f,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val typography = buildAppTypography(fontScale)

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window ?: return@SideEffect
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = false
                isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }

    CompositionLocalProvider(LocalFontScale provides fontScale) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = typography,
            shapes = AppShapes,
            content = content
        )
    }
}

package com.metabolicecho.ai.ui.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkFuturisticColorScheme = darkColorScheme(
    primary = NeonBlue,
    onPrimary = DeepBlack,
    secondary = CyanGlow,
    onSecondary = DeepBlack,
    tertiary = ElectricPurple,
    onTertiary = TextPrimaryDark,
    background = DeepBlack,
    onBackground = TextPrimaryDark,
    surface = DeepBlackSurface,
    onSurface = TextPrimaryDark,
    surfaceVariant = GlassSurfaceDark,
    onSurfaceVariant = TextSecondaryDark
)

private val LightFuturisticColorScheme = lightColorScheme(
    primary = NeonBlueLight,
    onPrimary = Color.White,
    secondary = CyanGlow,
    onSecondary = Color.Black,
    tertiary = ElectricPurpleLight,
    onTertiary = Color.White,
    background = LightBackground,
    onBackground = TextPrimaryLight,
    surface = LightSurface,
    onSurface = TextPrimaryLight,
    surfaceVariant = GlassSurfaceLight,
    onSurfaceVariant = TextSecondaryLight
)

val LocalIsDarkTheme = compositionLocalOf { true }
val LocalThemeToggle = compositionLocalOf<() -> Unit> { {} }

@Composable
fun MetabolicEchoAITheme(
    darkTheme: Boolean = true,
    onThemeToggle: () -> Unit = {},
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkFuturisticColorScheme else LightFuturisticColorScheme
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = if (darkTheme) DeepBlack.toArgb() else LightBackground.toArgb()
            window.navigationBarColor = if (darkTheme) DeepBlack.toArgb() else LightBackground.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    CompositionLocalProvider(
        LocalIsDarkTheme provides darkTheme,
        LocalThemeToggle provides onThemeToggle
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = FuturisticTypography,
            content = content
        )
    }
}

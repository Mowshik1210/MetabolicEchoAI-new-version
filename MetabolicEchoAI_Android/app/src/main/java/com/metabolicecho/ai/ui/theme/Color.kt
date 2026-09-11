package com.metabolicecho.ai.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Dark Theme Colors (Untouched)
val DeepBlack = Color(0xFF050816)
val DeepBlackSurface = Color(0xFF0A0F24)
val GlassSurfaceDark = Color(0x261B2340)
val GlassBorderDark = Color(0x4000F0FF)
val CardBackgroundDark = Color(0x33121935)
val TextPrimaryDark = Color(0xFFFFFFFF)
val TextSecondaryDark = Color(0xFF9EABCC)
val TextMutedDark = Color(0xFF5A668A)

// Light Theme Colors (High-Contrast Apple / OpenAI Clinical aesthetic)
val LightBackground = Color(0xFFF8FAFC)
val LightSurface = Color(0xFFFFFFFF)
val GlassSurfaceLight = Color(0xE6FFFFFF) // 90% solid white glass for crisp readability
val GlassBorderLight = Color(0x400284C7)
val CardBackgroundLight = Color(0xF2FFFFFF)
val TextPrimaryLight = Color(0xFF0F172A) // Bold dark slate (#0F172A) for headings & numbers
val TextSecondaryLight = Color(0xFF334155) // Crisp slate (#334155) for body text & subtitles
val TextMutedLight = Color(0xFF64748B)

// Primary Futuristic Palette (Vibrant across both Dark and Light modes)
val NeonBlue = Color(0xFF00F0FF)
val CyanGlow = Color(0xFF00E5FF)
val ElectricPurple = Color(0xFF8A2BE2)
val EmeraldGreen = Color(0xFF00FF88)
val HolographicPink = Color(0xFFFF007F)
val NeonBlueLight = Color(0xFF0284C7)
val ElectricPurpleLight = Color(0xFF7C3AED)
val EmeraldGreenLight = Color(0xFF059669)

// Shared Functional Tints
val DividerColor = Color(0x1F00F0FF)

// Theme-aware Colors
val TextPrimary: Color @Composable get() = if (LocalIsDarkTheme.current) TextPrimaryDark else TextPrimaryLight
val TextSecondary: Color @Composable get() = if (LocalIsDarkTheme.current) TextSecondaryDark else TextSecondaryLight
val TextMuted: Color @Composable get() = if (LocalIsDarkTheme.current) TextMutedDark else TextMutedLight

val GlassSurface: Color @Composable get() = if (LocalIsDarkTheme.current) GlassSurfaceDark else GlassSurfaceLight
val GlassBorder: Color @Composable get() = if (LocalIsDarkTheme.current) GlassBorderDark else GlassBorderLight
val CardBackground: Color @Composable get() = if (LocalIsDarkTheme.current) CardBackgroundDark else CardBackgroundLight

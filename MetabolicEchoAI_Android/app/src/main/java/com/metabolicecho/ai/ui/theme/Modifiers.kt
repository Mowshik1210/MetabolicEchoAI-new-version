package com.metabolicecho.ai.ui.theme

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun Modifier.glassCard(
    shape: Shape = RoundedCornerShape(24.dp),
    borderColor: Color = if (LocalIsDarkTheme.current) GlassBorderDark else GlassBorderLight,
    borderWidth: Dp = 1.dp,
    backgroundColor: Color = if (LocalIsDarkTheme.current) CardBackgroundDark else CardBackgroundLight
): Modifier = composed {
    this
        .clip(shape)
        .background(backgroundColor, shape)
        .border(borderWidth, borderColor, shape)
}

fun Modifier.neonGlow(
    glowColor: Color = NeonBlue,
    alpha: Float = 0.35f,
    blurRadius: Dp = 16.dp
): Modifier = this.drawBehind {
    drawCircle(
        color = glowColor.copy(alpha = alpha),
        radius = size.minDimension * 0.65f,
        center = center
    )
}

@Composable
fun Modifier.animatedGradientBorder(
    shape: Shape = RoundedCornerShape(24.dp),
    borderWidth: Dp = 1.5.dp
): Modifier = composed {
    val transition = rememberInfiniteTransition(label = "borderGlow")
    val angle by transition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 6000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "angle"
    )

    val gradient = Brush.sweepGradient(
        colors = listOf(
            NeonBlue,
            ElectricPurple,
            EmeraldGreen,
            CyanGlow,
            NeonBlue
        )
    )

    this
        .clip(shape)
        .border(borderWidth, gradient, shape)
}

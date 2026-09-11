package com.metabolicecho.ai.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.metabolicecho.ai.ui.theme.*

@Composable
fun HolographicTwinCanvas(
    modifier: Modifier = Modifier,
    height: Dp = 260.dp
) {
    val infiniteTransition = rememberInfiniteTransition(label = "twinHologram")
    val pulse by infiniteTransition.animateFloat(
        initialValue = 0.5f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "twinPulse"
    )

    Canvas(modifier = modifier.fillMaxWidth().height(height)) {
        val w = size.width
        val h = size.height

        val leftX = w * 0.28f  // Healthy You
        val rightX = w * 0.72f // Current You

        // Helper function to draw humanoid wireframe
        fun drawTwin(cx: Float, primaryColor: Color, alphaMod: Float) {
            val path = Path().apply {
                addOval(
                    androidx.compose.ui.geometry.Rect(
                        cx - w * 0.07f,
                        h * 0.08f,
                        cx + w * 0.07f,
                        h * 0.26f
                    )
                )
                moveTo(cx - w * 0.15f, h * 0.30f)
                lineTo(cx + w * 0.15f, h * 0.30f)
                lineTo(cx + w * 0.10f, h * 0.75f)
                lineTo(cx - w * 0.10f, h * 0.75f)
                close()
            }

            // Glow Aura
            drawPath(
                path = path,
                color = primaryColor.copy(alpha = 0.15f * alphaMod),
                style = Stroke(width = 12.dp.toPx(), cap = StrokeCap.Round)
            )

            // Sharp Outline
            drawPath(
                path = path,
                color = primaryColor.copy(alpha = 0.85f * alphaMod),
                style = Stroke(width = 2.5.dp.toPx(), cap = StrokeCap.Round)
            )

            // Inner Hologram rings
            drawCircle(
                color = primaryColor.copy(alpha = 0.3f),
                radius = 16.dp.toPx() * pulse,
                center = Offset(cx, h * 0.45f)
            )
        }

        // Left: Healthy Baseline (Emerald Green / Neon Blue)
        drawTwin(leftX, EmeraldGreen, 1f)

        // Right: Current You (Cyan / Purple)
        drawTwin(rightX, NeonBlue, 0.9f)

        // Connecting comparison beam between the twins
        drawLine(
            brush = Brush.horizontalGradient(
                listOf(EmeraldGreen, ElectricPurple, NeonBlue)
            ),
            start = Offset(leftX, h * 0.45f),
            end = Offset(rightX, h * 0.45f),
            strokeWidth = 2.dp.toPx(),
            pathEffect = androidx.compose.ui.graphics.PathEffect.dashPathEffect(floatArrayOf(20f, 15f), 0f)
        )
    }
}

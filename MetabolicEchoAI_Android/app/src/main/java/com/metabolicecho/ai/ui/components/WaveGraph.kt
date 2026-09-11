package com.metabolicecho.ai.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.metabolicecho.ai.ui.theme.*
import kotlin.math.sin

@Composable
fun AnimatedWaveGraph(
    modifier: Modifier = Modifier,
    height: Dp = 64.dp,
    waveColor: Color = NeonBlue,
    frequency: Float = 3f,
    amplitude: Float = 0.3f
) {
    val infiniteTransition = rememberInfiniteTransition(label = "wave")
    val phase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = (2 * Math.PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(2400, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "phase"
    )

    Canvas(modifier = modifier.fillMaxWidth().height(height)) {
        val widthPx = size.width
        val heightPx = size.height
        val midY = heightPx / 2f
        val path = Path()

        val steps = 60
        for (i in 0..steps) {
            val x = (i / steps.toFloat()) * widthPx
            val normX = (i / steps.toFloat()) * (Math.PI * 2 * frequency)
            val y = midY + (sin(normX + phase) * (heightPx * amplitude)).toFloat()

            if (i == 0) {
                path.moveTo(x, y)
            } else {
                path.lineTo(x, y)
            }
        }

        drawPath(
            path = path,
            brush = Brush.horizontalGradient(
                colors = listOf(waveColor.copy(alpha = 0.2f), waveColor, waveColor.copy(alpha = 0.2f))
            ),
            style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round)
        )
    }
}

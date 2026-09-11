package com.metabolicecho.ai.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import com.metabolicecho.ai.ui.theme.*
import kotlin.random.Random

private data class Particle(
    val x: Float,
    val y: Float,
    val speedX: Float,
    val speedY: Float,
    val radius: Float,
    val color: Color
)

@Composable
fun ParticleBackground(
    modifier: Modifier = Modifier,
    particleCount: Int = 24
) {
    val infiniteTransition = rememberInfiniteTransition(label = "particles")
    val animProgress by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(12000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "animProgress"
    )

    val particles = remember {
        val random = Random(42)
        val colors = listOf(NeonBlue, CyanGlow, ElectricPurple, EmeraldGreen)
        List(particleCount) {
            Particle(
                x = random.nextFloat(),
                y = random.nextFloat(),
                speedX = (random.nextFloat() - 0.5f) * 0.15f,
                speedY = (random.nextFloat() - 0.5f) * 0.15f,
                radius = random.nextFloat() * 4f + 2f,
                color = colors[random.nextInt(colors.size)]
            )
        }
    }

    Canvas(modifier = modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height

        particles.forEach { p ->
            // Calculate continuous floating position with wrapping
            val px = ((p.x + p.speedX * animProgress * 10f) % 1f + 1f) % 1f * w
            val py = ((p.y + p.speedY * animProgress * 10f) % 1f + 1f) % 1f * h

            drawCircle(
                color = p.color.copy(alpha = 0.4f),
                radius = p.radius,
                center = Offset(px, py)
            )

            // Draw neural connecting lines to close particles
            particles.forEach { p2 ->
                val p2x = ((p2.x + p2.speedX * animProgress * 10f) % 1f + 1f) % 1f * w
                val p2y = ((p2.y + p2.speedY * animProgress * 10f) % 1f + 1f) % 1f * h
                val dist = Math.hypot((px - p2x).toDouble(), (py - p2y).toDouble())
                if (dist < 140f) {
                    drawLine(
                        color = NeonBlue.copy(alpha = (0.18f * (1f - dist / 140f)).toFloat()),
                        start = Offset(px, py),
                        end = Offset(p2x, p2y),
                        strokeWidth = 1f
                    )
                }
            }
        }
    }
}

package com.metabolicecho.ai.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.metabolicecho.ai.ui.components.ParticleBackground
import com.metabolicecho.ai.ui.theme.*

@Composable
fun SplashScreen(
    onSplashComplete: () -> Unit,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "splashPulse")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 0.85f,
        targetValue = 1.15f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseScale"
    )

    val rotationAngle by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(4000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "rotationAngle"
    )

    LaunchedEffect(Unit) {
        kotlinx.coroutines.delay(2800)
        onSplashComplete()
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.Center
    ) {
        ParticleBackground(particleCount = 36)

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Animated Glowing AI Logo Ring
            Box(
                modifier = Modifier.size(160.dp),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val cx = size.width / 2f
                    val cy = size.height / 2f
                    val baseRadius = (size.width / 2f - 20.dp.toPx()) * pulseScale

                    // Outer Glow Aura
                    drawCircle(
                        color = NeonBlue.copy(alpha = 0.25f),
                        radius = baseRadius * 1.3f,
                        center = Offset(cx, cy)
                    )

                    // Concentric Animated Arcs
                    val brush = Brush.sweepGradient(
                        listOf(NeonBlue, ElectricPurple, EmeraldGreen, CyanGlow, NeonBlue)
                    )

                    drawArc(
                        brush = brush,
                        startAngle = rotationAngle,
                        sweepAngle = 280f,
                        useCenter = false,
                        style = Stroke(width = 6.dp.toPx(), cap = StrokeCap.Round)
                    )

                    drawArc(
                        color = CyanGlow.copy(alpha = 0.6f),
                        startAngle = -rotationAngle * 1.5f,
                        sweepAngle = 180f,
                        useCenter = false,
                        style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round)
                    )

                    // Center Core
                    drawCircle(
                        color = ElectricPurple.copy(alpha = 0.8f),
                        radius = baseRadius * 0.35f,
                        center = Offset(cx, cy)
                    )
                    drawCircle(
                        color = NeonBlue,
                        radius = baseRadius * 0.18f,
                        center = Offset(cx, cy)
                    )
                }
            }

            Spacer(modifier = Modifier.height(36.dp))

            Text(
                text = "METABOLIC ECHO AI",
                color = TextPrimary,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 2.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Every Interaction Matters",
                color = NeonBlue,
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium,
                letterSpacing = 1.sp
            )

            Spacer(modifier = Modifier.height(56.dp))

            // Futuristic Loading Indicator
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "INITIALIZING EDGE-AI SENSOR ENGINE...",
                    color = TextSecondary,
                    fontSize = 12.sp,
                    letterSpacing = 1.5.sp
                )
            }
        }
    }
}

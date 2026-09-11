package com.metabolicecho.ai.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.metabolicecho.ai.data.model.CalibrationSensorMetric
import com.metabolicecho.ai.ui.components.GlassCard
import com.metabolicecho.ai.ui.components.NeonButton
import com.metabolicecho.ai.ui.components.ParticleBackground
import com.metabolicecho.ai.ui.theme.*

@Composable
fun SmartCalibrationScreen(
    calibrationProgress: Float,
    baselineReady: Boolean,
    typingSpeedCpm: Int,
    swipeSpeedPxPerSec: Float,
    accelerometerForceG: Float,
    touchDurationMs: Long,
    touchPressureValue: Float,
    onBaselineCreatedContinue: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isComplete = calibrationProgress >= 1f || baselineReady

    val infiniteTransition = rememberInfiniteTransition(label = "scanner")
    val scanAngle by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(2600, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "scanAngle"
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(24.dp)
    ) {
        ParticleBackground(particleCount = 20)

        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "CREATE YOUR PERSONAL BASELINE",
                    color = NeonBlue,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Use your phone naturally for 2 minutes.",
                    color = MaterialTheme.colorScheme.onBackground,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Real hardware sensor collection in progress • 100% on-device",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 13.sp
                )
            }

            Box(
                modifier = Modifier.size(200.dp),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val cx = size.width / 2f
                    val cy = size.height / 2f
                    val radius = size.width / 2f - 16.dp.toPx()

                    drawCircle(
                        color = NeonBlue.copy(alpha = 0.15f),
                        radius = radius,
                        style = Stroke(width = 8.dp.toPx())
                    )

                    val brush = Brush.sweepGradient(
                        colors = listOf(Color.Transparent, NeonBlue, CyanGlow, Color.Transparent)
                    )
                    drawArc(
                        brush = brush,
                        startAngle = scanAngle,
                        sweepAngle = 90f,
                        useCenter = false,
                        style = Stroke(width = 12.dp.toPx(), cap = StrokeCap.Round)
                    )

                    val pw = size.width * 0.28f
                    val ph = size.height * 0.48f
                    drawRect(
                        color = ElectricPurple.copy(alpha = 0.8f),
                        topLeft = Offset(cx - pw / 2f, cy - ph / 2f),
                        size = androidx.compose.ui.geometry.Size(pw, ph),
                        style = Stroke(width = 3.dp.toPx())
                    )

                    drawCircle(
                        color = EmeraldGreen.copy(alpha = 0.7f),
                        radius = 16.dp.toPx(),
                        center = Offset(cx, cy)
                    )
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "${(calibrationProgress * 100).toInt()}%",
                        color = MaterialTheme.colorScheme.onBackground,
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = if (isComplete) "STABLE" else "CALIBRATING",
                        color = if (isComplete) EmeraldGreen else NeonBlue,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "LIVE SENSOR METRICS (PHASE 1.5)",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.5.sp
                )
                Spacer(modifier = Modifier.height(10.dp))

                val liveMetrics = listOf(
                    CalibrationSensorMetric("Typing Rhythm", "$typingSpeedCpm CPM", "speed", (typingSpeedCpm / 350f).coerceIn(0f, 1f)),
                    CalibrationSensorMetric("Swipe Speed", "%.0f px/s".format(swipeSpeedPxPerSec), "speed", (swipeSpeedPxPerSec / 1000f).coerceIn(0f, 1f)),
                    CalibrationSensorMetric("Motion Magnitude", "%.2f G".format(accelerometerForceG), "accel", (accelerometerForceG / 2f).coerceIn(0f, 1f)),
                    CalibrationSensorMetric("Touch Duration", "$touchDurationMs ms", "duration", (touchDurationMs / 300f).coerceIn(0f, 1f))
                )

                liveMetrics.forEach { metric ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = metric.name, color = MaterialTheme.colorScheme.onBackground, fontSize = 14.sp)
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = metric.currentValue,
                                color = NeonBlue,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = metric.unit,
                                color = MaterialTheme.colorScheme.outline,
                                fontSize = 11.sp
                            )
                        }
                    }
                    LinearProgressIndicator(
                        progress = metric.progress,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(4.dp)
                            .clip(RoundedCornerShape(2.dp)),
                        color = NeonBlue,
                        trackColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                }
            }

            // Non-Blocking UX: Always allow user to explore app while calibrating in background!
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                if (isComplete) {
                    GlassCard(
                        modifier = Modifier.fillMaxWidth(),
                        borderColor = EmeraldGreen,
                        backgroundColor = Color(0x3300FF88)
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "✅ Personal Baseline Created",
                                color = EmeraldGreen,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            NeonButton(
                                text = "ENTER METABOLIC ECHO →",
                                onClick = onBaselineCreatedContinue,
                                primaryColor = EmeraldGreen,
                                secondaryColor = NeonBlue
                            )
                        }
                    }
                } else {
                    GlassCard(
                        modifier = Modifier.fillMaxWidth(),
                        borderColor = NeonBlue,
                        backgroundColor = Color(0x2600F0FF)
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "⚡ Calibrating Passively in Background",
                                color = NeonBlue,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "No need to wait! Check out the app while Edge-AI calibrates.",
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                fontSize = 12.sp
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            NeonButton(
                                text = "EXPLORE APP WHILE CALIBRATING →",
                                onClick = onBaselineCreatedContinue,
                                primaryColor = NeonBlue,
                                secondaryColor = ElectricPurple
                            )
                        }
                    }
                }
            }
        }
    }
}

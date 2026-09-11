package com.metabolicecho.ai.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.metabolicecho.ai.data.model.AccelerometerData
import com.metabolicecho.ai.data.model.GyroscopeData
import com.metabolicecho.ai.data.model.StepCountData
import com.metabolicecho.ai.ui.components.AnimatedRadialProgress
import com.metabolicecho.ai.ui.components.AnimatedWaveGraph
import com.metabolicecho.ai.ui.components.GlassCard
import com.metabolicecho.ai.ui.components.ParticleBackground
import com.metabolicecho.ai.ui.theme.*

@Composable
fun HomeDashboardScreen(
    accelerometer: AccelerometerData,
    gyroscope: GyroscopeData,
    steps: StepCountData,
    swipeSpeedPxPerSec: Float,
    touchDurationMs: Long,
    touchPressureValue: Float,
    typingSpeedCpm: Int,
    calibrationProgress: Float,
    glucoseMgDl: Int,
    glucoseStatus: String,
    onBiomarkerClick: (String) -> Unit,
    onOpenAIInsight: () -> Unit,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        ParticleBackground(particleCount = 20)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(horizontal = 20.dp, vertical = 16.dp)
        ) {
            // Top Header: Good Morning User & AI Status Badge
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Good Morning,",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 15.sp
                    )
                    Text(
                        text = "Mowshik G",
                        color = MaterialTheme.colorScheme.onBackground,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                // AI Status Badge (Connected to live Calibration Progress)
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(MaterialTheme.colorScheme.surfaceVariant)
                        .padding(horizontal = 14.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.AutoAwesome,
                        contentDescription = null,
                        tint = NeonBlue,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (calibrationProgress >= 1f) "Baseline Locked (100%)" else "Calibrating (${(calibrationProgress * 100).toInt()}%)",
                        color = NeonBlue,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            // Center Large Animated Card: Displays Real-Time Glucose Score & Metabolic Status + Sensor Cadence
            GlassCard(
                modifier = Modifier.fillMaxWidth(),
                borderColor = NeonBlue
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "REAL-TIME GLUCOSE & SENSORS",
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.4.sp
                        )
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .background(Color(0x3300FF88))
                                .padding(horizontal = 10.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = "EUGLYCEMIC RANGE",
                                color = EmeraldGreen,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    AnimatedRadialProgress(
                        percentage = (glucoseMgDl - 30).coerceIn(40, 95),
                        size = 180.dp,
                        strokeWidth = 14.dp,
                        color = NeonBlue,
                        secondaryColor = EmeraldGreen,
                        showLabel = false
                    )

                    Text(
                        text = "$glucoseMgDl mg/dL",
                        color = MaterialTheme.colorScheme.onBackground,
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.offset(y = (-110).dp)
                    )
                    Text(
                        text = "GLUCOSE METABOLIC SCORE",
                        color = EmeraldGreen,
                        fontSize = 8.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.offset(y = (-105).dp)
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.offset(y = (-20).dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(10.dp)
                                .clip(RoundedCornerShape(5.dp))
                                .background(EmeraldGreen)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = glucoseStatus,
                            color = EmeraldGreen,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Text(
                        text = "Inferred purely from circadian swipe velocity & touch latency recovery (Non-invasive proxy)",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 11.sp,
                        modifier = Modifier.offset(y = (-10).dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            // Below: Live Smartphone Sensor Inferences (No AI Prediction)
            Text(
                text = "LIVE SMARTPHONE SENSOR METRICS",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.5.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            // 4 Progress Cards Connected to Live Sensor Values
            val sensorCards = listOf(
                Triple("Accelerometer Force", "%.2f G (X:%.1f Y:%.1f Z:%.1f)".format(accelerometer.totalForceG, accelerometer.x, accelerometer.y, accelerometer.z), (accelerometer.totalForceG * 50).toInt().coerceIn(0, 100)),
                Triple("Typing Speed", "$typingSpeedCpm CPM (Key Interval)", (typingSpeedCpm / 4).coerceIn(0, 100)),
                Triple("Swipe Speed", "%.0f px/s (Gesture Speed)".format(swipeSpeedPxPerSec), (swipeSpeedPxPerSec / 10).toInt().coerceIn(0, 100)),
                Triple("Touch & Steps", "$touchDurationMs ms Touch • ${steps.sessionSteps} Steps", (steps.sessionSteps * 2).coerceIn(0, 100))
            )

            Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                sensorCards.forEachIndexed { idx, (title, subtitle, percentage) ->
                    GlassCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onBiomarkerClick("sensor_$idx") },
                        contentPadding = PaddingValues(16.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = title,
                                    color = MaterialTheme.colorScheme.onBackground,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = subtitle,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    fontSize = 12.sp
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                AnimatedWaveGraph(
                                    height = 24.dp,
                                    waveColor = when (idx) {
                                        0 -> NeonBlue
                                        1 -> ElectricPurple
                                        2 -> CyanGlow
                                        else -> EmeraldGreen
                                    },
                                    frequency = 2f
                                )
                            }

                            Spacer(modifier = Modifier.width(16.dp))

                            AnimatedRadialProgress(
                                percentage = percentage,
                                size = 68.dp,
                                strokeWidth = 7.dp,
                                color = when (idx) {
                                    0 -> NeonBlue
                                    1 -> ElectricPurple
                                    2 -> CyanGlow
                                    else -> EmeraldGreen
                                },
                                showLabel = true
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            // Bottom: Sensor Collection Summary Card (No AI summary)
            GlassCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onOpenAIInsight() },
                borderColor = ElectricPurple,
                backgroundColor = Color(0x338A2BE2)
            ) {
                Row(
                    verticalAlignment = Alignment.Top,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(
                        imageVector = Icons.Default.AutoAwesome,
                        contentDescription = null,
                        tint = NeonBlue,
                        modifier = Modifier
                            .size(28.dp)
                            .padding(top = 2.dp)
                    )
                    Spacer(modifier = Modifier.width(14.dp))
                    Column {
                        Text(
                            text = "REAL-TIME SENSOR FEED ACTIVE",
                            color = NeonBlue,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.2.sp
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "All 6 smartphone sensor streams (Accel, Gyro, Steps, Touch, Swipe, Typing) connected via StateFlow.",
                            color = MaterialTheme.colorScheme.onBackground,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Medium
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Touch: %.2f Pressure • %d ms Duration".format(touchPressureValue, touchDurationMs),
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontSize = 12.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(90.dp))
        }
    }
}

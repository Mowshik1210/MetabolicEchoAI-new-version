package com.metabolicecho.ai.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.metabolicecho.ai.data.model.BiomarkerScore
import com.metabolicecho.ai.ui.components.AnimatedRadialProgress
import com.metabolicecho.ai.ui.components.AnimatedWaveGraph
import com.metabolicecho.ai.ui.components.GlassCard
import com.metabolicecho.ai.ui.components.ParticleBackground
import com.metabolicecho.ai.ui.theme.*

@Composable
fun DigitalBiomarkerScreen(
    accelerometerForceG: Float,
    typingSpeedCpm: Int,
    swipeSpeedPxPerSec: Float,
    stepCount: Int,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()

    // Map temporary live sensor placeholders until AI is implemented
    val tempBiomarkerCards = listOf(
        Triple(
            "Motor Biomarker",
            "%.2f G (Accelerometer Magnitude)".format(accelerometerForceG),
            (accelerometerForceG * 50).toInt().coerceIn(0, 100)
        ) to "Raw hardware accelerometer magnitude placeholder until AI neuro-kinetic model is implemented.",
        Triple(
            "Cognitive Biomarker",
            "$typingSpeedCpm CPM (Typing Speed)",
            (typingSpeedCpm / 4).coerceIn(0, 100)
        ) to "Raw typing rhythm characters per minute placeholder until AI cognitive model is implemented.",
        Triple(
            "Behaviour Biomarker",
            "%.0f px/s (Swipe Speed)".format(swipeSpeedPxPerSec),
            (swipeSpeedPxPerSec / 10).toInt().coerceIn(0, 100)
        ) to "Raw swipe velocity placeholder until AI circadian behaviour model is implemented.",
        Triple(
            "Recovery Biomarker",
            "$stepCount Steps (Step Counter)",
            (stepCount * 2).coerceIn(0, 100)
        ) to "Raw hardware step counter placeholder until AI metabolic recovery model is implemented."
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        ParticleBackground(particleCount = 28)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(horizontal = 20.dp, vertical = 20.dp)
        ) {
            Text(
                text = "DIGITAL BIOMARKERS (PHASE 1.5)",
                color = NeonBlue,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 2.sp
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Live Smartphone Sensor Proxies",
                color = MaterialTheme.colorScheme.onBackground,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Temporarily displaying raw sensor magnitudes (Accel, Typing CPM, Swipe px/s, Step Count) until Phase 2 AI is implemented.",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 13.sp
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Display each placeholder biomarker with glowing card, radial chart, wave graph & small explanation
            tempBiomarkerCards.forEachIndexed { idx, (triple, description) ->
                val (name, valueText, percentage) = triple
                val primaryColor = when (idx) {
                    0 -> NeonBlue
                    1 -> ElectricPurple
                    2 -> CyanGlow
                    else -> EmeraldGreen
                }

                GlassCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 20.dp),
                    borderColor = primaryColor.copy(alpha = 0.7f)
                ) {
                    Column {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Top
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = name.uppercase(),
                                    color = primaryColor,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = 1.2.sp
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = valueText,
                                    color = MaterialTheme.colorScheme.onBackground,
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "Phase 1.5 Placeholder • Live Sensor",
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    fontSize = 12.sp
                                )
                            }

                            AnimatedRadialProgress(
                                percentage = percentage,
                                size = 80.dp,
                                strokeWidth = 8.dp,
                                color = primaryColor,
                                showLabel = true
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // Waveform Graph
                        Text(
                            text = "LIVE SENSOR CONTINUUM",
                            color = MaterialTheme.colorScheme.outline,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(modifier = Modifier.height(4.dp))

                        AnimatedWaveGraph(
                            height = 42.dp,
                            waveColor = primaryColor,
                            frequency = 3.5f,
                            amplitude = 0.35f
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        // Small explanation below each
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(MaterialTheme.colorScheme.surfaceVariant, shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp))
                                .padding(12.dp)
                        ) {
                            Text(
                                text = description,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                fontSize = 13.sp,
                                lineHeight = 18.sp
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}

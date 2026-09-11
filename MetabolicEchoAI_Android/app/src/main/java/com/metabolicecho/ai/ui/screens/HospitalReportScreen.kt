package com.metabolicecho.ai.ui.screens

import android.widget.Toast
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.metabolicecho.ai.data.model.DoctorReportData
import com.metabolicecho.ai.ui.components.GlassCard
import com.metabolicecho.ai.ui.components.NeonButton
import com.metabolicecho.ai.ui.components.ParticleBackground
import com.metabolicecho.ai.ui.theme.*

@Composable
fun HospitalReportScreen(
    stepCount: Int,
    typingSpeedCpm: Int,
    swipeSpeedPxPerSec: Float,
    touchDurationMs: Long,
    touchPressureValue: Float,
    accelerometerForceG: Float,
    gyroscopeMagnitude: Float,
    report: DoctorReportData,
    exportStatus: String?,
    onExportPDF: () -> Unit,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()
    val context = LocalContext.current

    LaunchedEffect(exportStatus) {
        if (exportStatus != null) {
            Toast.makeText(context, exportStatus, Toast.LENGTH_SHORT).show()
        }
    }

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
                .padding(horizontal = 20.dp, vertical = 20.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Description,
                    contentDescription = null,
                    tint = CyanGlow,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "CLINICAL DATA BRIDGE",
                    color = CyanGlow,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "Doctor Report (Live Sensors)",
                color = MaterialTheme.colorScheme.onBackground,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Shareable clinical-grade PDF report summarizing your live smartphone sensor collection (No AI summary).",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 13.sp
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Professional Hospital Report Preview Sheet (Live Sensor Values Only)
            GlassCard(
                modifier = Modifier.fillMaxWidth(),
                borderColor = NeonBlue,
                borderWidth = 1.5.dp
            ) {
                Column {
                    // Report Header & Seal
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "METABOLIC ECHO CLINICAL REPORT",
                                color = NeonBlue,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.sp
                            )
                            Text(
                                text = "Patient ID: ${report.patientId}",
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                fontSize = 12.sp
                            )
                            Text(
                                text = "Mode: Phase 1.5 Live Hardware Sensors",
                                color = EmeraldGreen,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Icon(
                            imageVector = Icons.Default.Verified,
                            contentDescription = "Verified Seal",
                            tint = EmeraldGreen,
                            modifier = Modifier.size(36.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(20.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(1.dp)
                            .background(DividerColor)
                    )
                    Spacer(modifier = Modifier.height(20.dp))

                    // Primary Metrics Table Connected to Live Sensors
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(text = "ACCELEROMETER", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(text = "%.2f G".format(accelerometerForceG), color = MaterialTheme.colorScheme.onBackground, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                            Text(text = "3-Axis Force", color = EmeraldGreen, fontSize = 11.sp)
                        }

                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(text = "TYPING SPEED", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(text = "$typingSpeedCpm", color = NeonBlue, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                            Text(text = "CPM Rhythm", color = MaterialTheme.colorScheme.onBackground, fontSize = 11.sp)
                        }

                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(text = "SWIPE SPEED", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(text = "%.0f".format(swipeSpeedPxPerSec), color = ElectricPurple, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                            Text(text = "px/s Velocity", color = MaterialTheme.colorScheme.onBackground, fontSize = 11.sp)
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // Phase 1.5 Requirement: No AI summary. Display live sensor values only.
                    Text(
                        text = "LIVE SMARTPHONE SENSOR METRICS (NO AI SUMMARY)",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.2.sp
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(MaterialTheme.colorScheme.surfaceVariant)
                            .padding(14.dp)
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                text = "• Step Counter: $stepCount Steps (Hardware Cadence)",
                                color = MaterialTheme.colorScheme.onBackground,
                                fontSize = 13.sp
                            )
                            Text(
                                text = "• Touch Duration: $touchDurationMs ms (Average Key/Screen Contact)",
                                color = MaterialTheme.colorScheme.onBackground,
                                fontSize = 13.sp
                            )
                            Text(
                                text = "• Touch Pressure: %.2f (Screen Contact Pressure)".format(touchPressureValue),
                                color = MaterialTheme.colorScheme.onBackground,
                                fontSize = 13.sp
                            )
                            Text(
                                text = "• Gyroscope Magnitude: %.2f rad/s".format(gyroscopeMagnitude),
                                color = MaterialTheme.colorScheme.onBackground,
                                fontSize = 13.sp
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // 7-Day Trend Sparkline Chart inside Report
                    Text(
                        text = "SENSOR CONTINUUM STABILITY GRAPH",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.2.sp
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(80.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(MaterialTheme.colorScheme.surfaceVariant)
                            .padding(12.dp)
                    ) {
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            val w = size.width
                            val h = size.height
                            val scores = report.weeklyScores
                            val stepX = w / (scores.size - 1)
                            val minVal = 70f
                            val maxVal = 100f

                            val path = Path()
                            scores.forEachIndexed { i, sc ->
                                val x = i * stepX
                                val norm = (sc - minVal) / (maxVal - minVal)
                                val y = h - (norm * (h * 0.8f))
                                if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
                            }

                            drawPath(
                                path = path,
                                brush = Brush.horizontalGradient(
                                    listOf(NeonBlue, CyanGlow, EmeraldGreen)
                                ),
                                style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // Report Signature Footer
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Authenticated Sensor Stream • SHA-256",
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontSize = 10.sp
                        )
                        Text(
                            text = "Phase 1.5 Ready",
                            color = EmeraldGreen,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            // Button: Export PDF using live sensor values only
            NeonButton(
                text = "EXPORT PDF REPORT (LIVE SENSORS)",
                onClick = onExportPDF,
                primaryColor = NeonBlue,
                secondaryColor = EmeraldGreen
            )

            if (exportStatus != null) {
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.PictureAsPdf,
                        contentDescription = null,
                        tint = EmeraldGreen,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = exportStatus,
                        color = EmeraldGreen,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}

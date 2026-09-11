package com.metabolicecho.ai.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.metabolicecho.ai.ui.components.GlassCard
import com.metabolicecho.ai.ui.components.ParticleBackground
import com.metabolicecho.ai.ui.theme.*

@Composable
fun PrivacyScreen(
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()

    val infiniteTransition = rememberInfiniteTransition(label = "privacyFlow")
    val flowProgress by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(3000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "flowProgress"
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        ParticleBackground(particleCount = 24)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(horizontal = 20.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Security,
                    contentDescription = null,
                    tint = EmeraldGreen,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "PRIVACY FIRST",
                    color = EmeraldGreen,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Zero Cloud Data Transmission",
                color = TextPrimary,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Your sensitive health & biometric interaction signatures are computed exclusively by your phone's Neural Processing Unit.",
                color = TextSecondary,
                fontSize = 13.sp,
                lineHeight = 18.sp
            )

            Spacer(modifier = Modifier.height(28.dp))

            // Animated Edge AI Dataflow Diagram Canvas (Phone -> AI Chip -> Health Insights | No Cloud)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .background(GlassSurface)
                    .padding(20.dp),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val cx = size.width / 2f
                    val topY = size.height * 0.15f
                    val midY = size.height * 0.50f
                    val botY = size.height * 0.85f

                    // Draw connecting arrows
                    drawLine(
                        color = NeonBlue.copy(alpha = 0.4f),
                        start = Offset(cx, topY),
                        end = Offset(cx, midY),
                        strokeWidth = 3.dp.toPx()
                    )
                    drawLine(
                        color = EmeraldGreen.copy(alpha = 0.4f),
                        start = Offset(cx, midY),
                        end = Offset(cx, botY),
                        strokeWidth = 3.dp.toPx()
                    )

                    // Moving glowing data packets along the arrows
                    val y1 = topY + (midY - topY) * flowProgress
                    drawCircle(
                        color = NeonBlue,
                        radius = 6.dp.toPx(),
                        center = Offset(cx, y1)
                    )

                    val y2 = midY + (botY - midY) * flowProgress
                    drawCircle(
                        color = EmeraldGreen,
                        radius = 6.dp.toPx(),
                        center = Offset(cx, y2)
                    )

                    // Phone Graphic at Top
                    drawRect(
                        color = NeonBlue,
                        topLeft = Offset(cx - 36.dp.toPx(), topY - 24.dp.toPx()),
                        size = Size(72.dp.toPx(), 48.dp.toPx()),
                        style = Stroke(width = 3.dp.toPx())
                    )

                    // AI Chip Graphic in Middle
                    drawRect(
                        color = ElectricPurple,
                        topLeft = Offset(cx - 40.dp.toPx(), midY - 26.dp.toPx()),
                        size = Size(80.dp.toPx(), 52.dp.toPx()),
                        style = Stroke(width = 3.dp.toPx())
                    )

                    // Health Insights Graphic at Bottom
                    drawCircle(
                        color = EmeraldGreen,
                        radius = 26.dp.toPx(),
                        center = Offset(cx, botY),
                        style = Stroke(width = 3.dp.toPx())
                    )
                }

                // Overlaid Typography for Diagram Steps
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.SpaceBetween,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color(0xCC050816))
                            .padding(horizontal = 14.dp, vertical = 6.dp)
                    ) {
                        Text(text = "📱 Smartphone Interaction Sensors", color = NeonBlue, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    }

                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color(0xCC050816))
                            .padding(horizontal = 14.dp, vertical = 6.dp)
                    ) {
                        Text(text = "⚡ On-Device AI Neural Chip", color = ElectricPurple, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    }

                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color(0xCC050816))
                            .padding(horizontal = 14.dp, vertical = 6.dp)
                    ) {
                        Text(text = "🧬 Private Health Insights", color = EmeraldGreen, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // "No Cloud" Security Badge
            GlassCard(
                modifier = Modifier.fillMaxWidth(),
                borderColor = EmeraldGreen,
                backgroundColor = Color(0x3300FF88)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.VerifiedUser,
                        contentDescription = null,
                        tint = EmeraldGreen,
                        modifier = Modifier.size(36.dp)
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text(
                            text = "NO CLOUD UPLOAD EVER",
                            color = EmeraldGreen,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "All AI processing happens directly on your phone. Your personal data never leaves your device.",
                            color = TextPrimary,
                            fontSize = 14.sp,
                            lineHeight = 20.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Details on what is collected passively
            GlassCard(
                modifier = Modifier.fillMaxWidth(),
                borderColor = GlassBorder,
                backgroundColor = CardBackground
            ) {
                Column {
                    Text(
                        text = "WHAT WE PROCESS ON-DEVICE",
                        color = TextSecondary,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.2.sp
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    val items = listOf(
                        "Typing Rhythm" to "Micro-timing between keypresses without recording text.",
                        "Swipe Behaviour" to "Velocity and pressure stability during scrolling.",
                        "Touch Patterns" to "Finger latency and screen contact accuracy.",
                        "Motion Sensors" to "Accelerometer & gyroscope gait kinetic harmony."
                    )

                    items.forEach { (title, desc) ->
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(6.dp)
                                    .clip(androidx.compose.foundation.shape.CircleShape)
                                    .background(NeonBlue)
                                    .padding(top = 6.dp)
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(text = title, color = TextPrimary, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                                Text(text = desc, color = TextSecondary, fontSize = 12.sp)
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}

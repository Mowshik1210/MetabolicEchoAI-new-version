package com.metabolicecho.ai.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Timeline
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.metabolicecho.ai.data.model.TimelineEvent
import com.metabolicecho.ai.ui.components.GlassCard
import com.metabolicecho.ai.ui.components.ParticleBackground
import com.metabolicecho.ai.ui.theme.*

@Composable
fun MetabolicEchoTimelineScreen(
    events: List<TimelineEvent>,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()
    var selectedEventId by remember { mutableStateOf(events.firstOrNull()?.id ?: "morning") }

    val infiniteTransition = rememberInfiniteTransition(label = "timelineAI")
    val aiPosition by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(8000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "aiPos"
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
                .padding(horizontal = 20.dp, vertical = 20.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Timeline,
                    contentDescription = null,
                    tint = NeonBlue,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "METABOLIC ECHO TIMELINE",
                    color = NeonBlue,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp
                )
            }

            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Daily Circadian Continuum",
                color = TextPrimary,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Witness how your digital biomarkers shift through morning focus, post-lunch glycemic response, and evening recovery.",
                color = TextSecondary,
                fontSize = 13.sp
            )

            Spacer(modifier = Modifier.height(28.dp))

            // The Signature Innovative Horizontal Curved Timeline Canvas
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(GlassSurface)
                    .padding(16.dp)
            ) {
                val aiOrbColor = TextPrimary
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val w = size.width
                    val h = size.height
                    val cy = h / 2f

                    // Control points for our curved metabolic wave: Morning -> Lunch -> Walk -> Night
                    val p0 = Offset(w * 0.1f, cy - 25.dp.toPx())  // Morning (Stable)
                    val p1 = Offset(w * 0.38f, cy + 30.dp.toPx()) // Lunch (Slight Drift)
                    val p2 = Offset(w * 0.65f, cy - 20.dp.toPx()) // Evening Walk (Recovery)
                    val p3 = Offset(w * 0.9f, cy - 30.dp.toPx())  // Night (Stable)

                    val path = Path().apply {
                        moveTo(p0.x, p0.y)
                        cubicTo(
                            p0.x + (p1.x - p0.x) / 2f, p0.y,
                            p1.x - (p1.x - p0.x) / 2f, p1.y,
                            p1.x, p1.y
                        )
                        cubicTo(
                            p1.x + (p2.x - p1.x) / 2f, p1.y,
                            p2.x - (p2.x - p1.x) / 2f, p2.y,
                            p2.x, p2.y
                        )
                        cubicTo(
                            p2.x + (p3.x - p2.x) / 2f, p2.y,
                            p3.x - (p3.x - p2.x) / 2f, p3.y,
                            p3.x, p3.y
                        )
                    }

                    // Background faint path
                    drawPath(
                        path = path,
                        color = NeonBlue.copy(alpha = 0.2f),
                        style = Stroke(width = 8.dp.toPx(), cap = StrokeCap.Round)
                    )

                    // Glowing gradient path
                    val gradient = Brush.linearGradient(
                        colors = listOf(EmeraldGreen, HolographicPink, CyanGlow, NeonBlue)
                    )
                    drawPath(
                        path = path,
                        brush = gradient,
                        style = Stroke(width = 4.dp.toPx(), cap = StrokeCap.Round)
                    )

                    // Draw node circles for Morning, Lunch, Walk, Night
                    val nodes = listOf(p0, p1, p2, p3)
                    val nodeColors = listOf(EmeraldGreen, HolographicPink, CyanGlow, NeonBlue)
                    nodes.forEachIndexed { i, pt ->
                        drawCircle(
                            color = nodeColors[i].copy(alpha = 0.25f),
                            radius = 18.dp.toPx(),
                            center = pt
                        )
                        drawCircle(
                            color = nodeColors[i],
                            radius = 8.dp.toPx(),
                            center = pt
                        )
                    }

                    // Moving AI Indicator along the path
                    val aiIndex = aiPosition * 3f
                    val idx = aiIndex.toInt().coerceIn(0, 2)
                    val t = aiIndex - idx
                    val startPt = nodes[idx]
                    val endPt = nodes[(idx + 1).coerceAtMost(3)]
                    val aiX = startPt.x + (endPt.x - startPt.x) * t
                    val aiY = startPt.y + (endPt.y - startPt.y) * t

                    // Glowing AI Orb
                    drawCircle(
                        color = ElectricPurple.copy(alpha = 0.6f),
                        radius = 24.dp.toPx(),
                        center = Offset(aiX, aiY)
                    )
                    drawCircle(
                        color = aiOrbColor,
                        radius = 10.dp.toPx(),
                        center = Offset(aiX, aiY)
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Interactive Event Cards
            Text(
                text = "CONTINUUM EVENT INFERENCES",
                color = TextSecondary,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.4.sp
            )
            Spacer(modifier = Modifier.height(12.dp))

            events.forEach { ev ->
                val isSelected = selectedEventId == ev.id
                val accentColor = when (ev.id) {
                    "morning" -> EmeraldGreen
                    "lunch" -> HolographicPink
                    "walk" -> CyanGlow
                    else -> NeonBlue
                }

                GlassCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp)
                        .clickable { selectedEventId = ev.id },
                    borderColor = if (isSelected) accentColor else GlassBorder,
                    backgroundColor = if (isSelected) accentColor.copy(alpha = 0.15f) else CardBackground,
                    contentPadding = PaddingValues(16.dp)
                ) {
                    Column {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(10.dp)
                                        .clip(RoundedCornerShape(5.dp))
                                        .background(accentColor)
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(
                                    text = ev.timeOfDay.uppercase(),
                                    color = TextPrimary,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            Text(
                                text = ev.timeRange,
                                color = TextSecondary,
                                fontSize = 12.sp
                            )
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = ev.status,
                                color = accentColor,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Text(
                                text = "${ev.score} Score",
                                color = TextPrimary,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = ev.detail,
                            color = TextSecondary,
                            fontSize = 13.sp,
                            lineHeight = 18.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}

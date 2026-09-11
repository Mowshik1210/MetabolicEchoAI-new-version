package com.metabolicecho.ai.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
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
import androidx.compose.ui.geometry.Offset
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
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun AILearningScreen(
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()

    val infiniteTransition = rememberInfiniteTransition(label = "brainRot")
    val rotAngle by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(14000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "rotAngle"
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        ParticleBackground(particleCount = 30)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(horizontal = 20.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.AutoAwesome,
                    contentDescription = null,
                    tint = ElectricPurple,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "AI NEURAL LEARNING PROGRESS",
                    color = ElectricPurple,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "Continuous Edge-AI Synthesis",
                color = TextPrimary,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "How our on-device transformer models convert passive smartphone interactions into your personalised metabolic baseline.",
                color = TextSecondary,
                fontSize = 13.sp
            )

            Spacer(modifier = Modifier.height(24.dp))

            // AI Brain Neural Network Animation Canvas
            Box(
                modifier = Modifier
                    .size(230.dp)
                    .clip(RoundedCornerShape(115.dp))
                    .background(GlassSurface),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val cx = size.width / 2f
                    val cy = size.height / 2f
                    val radius = size.width / 2f - 24.dp.toPx()

                    // Draw concentric pulsing aura circles
                    drawCircle(
                        color = ElectricPurple.copy(alpha = 0.15f),
                        radius = radius * 1.15f,
                        center = Offset(cx, cy)
                    )
                    drawCircle(
                        color = NeonBlue.copy(alpha = 0.25f),
                        radius = radius * 0.75f,
                        center = Offset(cx, cy)
                    )

                    // Draw Neural Nodes arranged in a brain-like lobe formation
                    val numNodes = 12
                    val nodes = mutableListOf<Offset>()
                    for (i in 0 until numNodes) {
                        val ang = Math.toRadians((i * (360f / numNodes) + rotAngle).toDouble())
                        val r = if (i % 2 == 0) radius * 0.75f else radius * 0.45f
                        val nx = cx + (cos(ang) * r).toFloat()
                        val ny = cy + (sin(ang) * r * 0.8f).toFloat() // Oval squash for brain shape
                        nodes.add(Offset(nx, ny))
                    }

                    // Connect all neural nodes with glowing synapses
                    for (i in nodes.indices) {
                        for (j in i + 1 until nodes.size) {
                            val p1 = nodes[i]
                            val p2 = nodes[j]
                            val dist = Math.hypot((p1.x - p2.x).toDouble(), (p1.y - p2.y).toDouble())
                            if (dist < radius * 1.2f) {
                                drawLine(
                                    brush = Brush.linearGradient(
                                        listOf(ElectricPurple, NeonBlue, EmeraldGreen)
                                    ),
                                    start = p1,
                                    end = p2,
                                    strokeWidth = 1.5.dp.toPx(),
                                    cap = StrokeCap.Round
                                )
                            }
                        }
                    }

                    // Draw Glowing Synapse Dots
                    nodes.forEachIndexed { idx, pt ->
                        drawCircle(
                            color = if (idx % 3 == 0) EmeraldGreen else NeonBlue,
                            radius = 6.dp.toPx(),
                            center = pt
                        )
                    }
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "100%",
                        color = TextPrimary,
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "BASELINE LOCKED",
                        color = EmeraldGreen,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.2.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            // Timeline: Day 1 -> Day 2 -> Day 5
            GlassCard(
                modifier = Modifier.fillMaxWidth(),
                borderColor = NeonBlue,
                backgroundColor = CardBackground
            ) {
                Column {
                    Text(
                        text = "CALIBRATION TIMELINE",
                        color = TextSecondary,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.5.sp
                    )
                    Spacer(modifier = Modifier.height(18.dp))

                    val steps = listOf(
                        Triple("Day 1", "Collecting Patterns", "Initial typing latency & touch velocity profiling completed."),
                        Triple("Day 2", "Learning Behaviour", "Circadian phone usage & scroll rhythm harmony mapped."),
                        Triple("Day 5", "Personal Baseline Created", "100% On-Device Neural Biomarker Baseline established.")
                    )

                    steps.forEachIndexed { index, (day, title, desc) ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = if (index == 2) 0.dp else 20.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(36.dp)
                                        .clip(androidx.compose.foundation.shape.CircleShape)
                                        .background(
                                            if (index == 2) EmeraldGreen else NeonBlue.copy(alpha = 0.25f)
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "${index + 1}",
                                        color = if (index == 2) DeepBlack else TextPrimary,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 15.sp
                                    )
                                }
                                if (index < 2) {
                                    Box(
                                        modifier = Modifier
                                            .width(2.dp)
                                            .height(36.dp)
                                            .background(NeonBlue.copy(alpha = 0.3f))
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.width(16.dp))

                            Column {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = title,
                                        color = if (index == 2) EmeraldGreen else TextPrimary,
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = day,
                                        color = TextSecondary,
                                        fontSize = 12.sp
                                    )
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = desc,
                                    color = TextSecondary,
                                    fontSize = 13.sp,
                                    lineHeight = 18.sp
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}

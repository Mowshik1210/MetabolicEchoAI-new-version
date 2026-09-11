package com.metabolicecho.ai.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.metabolicecho.ai.data.model.MetabolicOrgan
import com.metabolicecho.ai.ui.theme.*

@Composable
fun HolographicHumanBody(
    organs: List<MetabolicOrgan>,
    selectedOrganId: String,
    onOrganSelected: (MetabolicOrgan) -> Unit,
    modifier: Modifier = Modifier,
    height: Dp = 400.dp
) {
    val infiniteTransition = rememberInfiniteTransition(label = "hologramScan")
    val scanLineY by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(3800, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "scanLineY"
    )

    val organPulse by infiniteTransition.animateFloat(
        initialValue = 0.6f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "organPulse"
    )

    Box(modifier = modifier.fillMaxWidth().height(height)) {
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .pointerInput(organs) {
                    detectTapGestures { tapOffset ->
                        val h = size.height
                        val normY = tapOffset.y / h
                        val closest = organs.minByOrNull { Math.abs(it.normalizedY - normY) }
                        if (closest != null) {
                            onOrganSelected(closest)
                        }
                    }
                }
        ) {
            val cx = size.width / 2f
            val w = size.width
            val h = size.height

            // 1. Isometric 3D Base Radar Ring at feet
            val baseCenterY = h * 0.90f
            drawOval(
                color = NeonBlue.copy(alpha = 0.18f),
                topLeft = Offset(cx - w * 0.32f, baseCenterY - 18.dp.toPx()),
                size = Size(w * 0.64f, 36.dp.toPx()),
                style = Stroke(width = 4.dp.toPx())
            )
            drawOval(
                color = CyanGlow.copy(alpha = 0.45f),
                topLeft = Offset(cx - w * 0.22f, baseCenterY - 11.dp.toPx()),
                size = Size(w * 0.44f, 22.dp.toPx()),
                style = Stroke(
                    width = 1.5.dp.toPx(),
                    pathEffect = androidx.compose.ui.graphics.PathEffect.dashPathEffect(floatArrayOf(15f, 10f), 0f)
                )
            )

            // 2. Anatomical Human Wireframe Silhouette
            val anatomyPath = Path().apply {
                moveTo(cx, h * 0.04f)
                cubicTo(cx + w * 0.10f, h * 0.04f, cx + w * 0.11f, h * 0.14f, cx, h * 0.16f)
                cubicTo(cx - w * 0.11f, h * 0.14f, cx - w * 0.10f, h * 0.04f, cx, h * 0.04f)
                moveTo(cx - w * 0.05f, h * 0.15f)
                lineTo(cx - w * 0.05f, h * 0.19f)
                lineTo(cx - w * 0.22f, h * 0.22f)
                lineTo(cx - w * 0.24f, h * 0.44f)
                lineTo(cx - w * 0.17f, h * 0.44f)
                lineTo(cx - w * 0.15f, h * 0.24f)
                lineTo(cx - w * 0.14f, h * 0.48f)
                lineTo(cx - w * 0.15f, h * 0.54f)
                lineTo(cx - w * 0.12f, h * 0.82f)
                lineTo(cx - w * 0.04f, h * 0.82f)
                lineTo(cx - w * 0.02f, h * 0.56f)
                lineTo(cx + w * 0.02f, h * 0.56f)
                lineTo(cx + w * 0.04f, h * 0.82f)
                lineTo(cx + w * 0.12f, h * 0.82f)
                lineTo(cx + w * 0.15f, h * 0.54f)
                lineTo(cx + w * 0.14f, h * 0.48f)
                lineTo(cx + w * 0.15f, h * 0.24f)
                lineTo(cx + w * 0.17f, h * 0.44f)
                lineTo(cx + w * 0.24f, h * 0.44f)
                lineTo(cx + w * 0.22f, h * 0.22f)
                lineTo(cx + w * 0.05f, h * 0.19f)
                close()
            }

            drawPath(
                path = anatomyPath,
                color = NeonBlue.copy(alpha = 0.12f),
                style = Stroke(width = 12.dp.toPx(), cap = StrokeCap.Round)
            )
            drawPath(
                path = anatomyPath,
                brush = Brush.verticalGradient(
                    listOf(NeonBlue, ElectricPurple, CyanGlow, EmeraldGreen)
                ),
                style = Stroke(width = 2.5.dp.toPx(), cap = StrokeCap.Round)
            )

            // 3. Thoracic Ribcage & Spine Shading
            for (i in 1..6) {
                val ribY = h * (0.22f + i * 0.035f)
                val ribWidth = w * (0.12f - i * 0.008f)
                drawOval(
                    color = NeonBlue.copy(alpha = 0.22f),
                    topLeft = Offset(cx - ribWidth, ribY),
                    size = Size(ribWidth * 2f, h * 0.025f),
                    style = Stroke(width = 1.2.dp.toPx())
                )
            }

            drawLine(
                color = ElectricPurple.copy(alpha = 0.35f),
                start = Offset(cx, h * 0.16f),
                end = Offset(cx, h * 0.56f),
                strokeWidth = 2.dp.toPx()
            )

            // 4. Animated Laser Scanner Sweep
            val scanYPos = scanLineY * (h * 0.85f)
            drawLine(
                brush = Brush.horizontalGradient(
                    listOf(Color.Transparent, NeonBlue, CyanGlow, NeonBlue, Color.Transparent)
                ),
                start = Offset(cx - w * 0.38f, scanYPos),
                end = Offset(cx + w * 0.38f, scanYPos),
                strokeWidth = 3.dp.toPx()
            )

            // 5. Anatomical 3D Organs rendering with exact anatomical positions
            organs.forEach { organ ->
                val organY = organ.normalizedY * h
                val organX = when (organ.id) {
                    "brain" -> cx                     // Cranium/Head center
                    "heart" -> cx - w * 0.06f         // Left thoracic chamber
                    "liver" -> cx + w * 0.07f         // Right upper abdominal lobe
                    "pancreas" -> cx - w * 0.04f      // Center-left abdomen
                    "muscles" -> cx                   // Thigh kinetic gait center
                    else -> cx
                }

                val isSelected = organ.id == selectedOrganId
                val baseRadius = if (isSelected) 22.dp.toPx() else 14.dp.toPx()
                val pulseRadius = baseRadius * (if (isSelected) organPulse else 1f)

                val organColor = when (organ.id) {
                    "brain" -> ElectricPurple
                    "heart" -> HolographicPink
                    "liver" -> CyanGlow
                    "pancreas" -> NeonBlue
                    "muscles" -> EmeraldGreen
                    else -> NeonBlue
                }

                // Core glowing organ sphere
                drawCircle(
                    color = organColor.copy(alpha = if (isSelected) 0.5f else 0.22f),
                    radius = pulseRadius * 1.5f,
                    center = Offset(organX, organY)
                )
                drawCircle(
                    color = organColor,
                    radius = pulseRadius * 0.65f,
                    center = Offset(organX, organY)
                )

                // Connecting vascular line to selector side label (Brain, Heart, Liver -> Left | Pancreas, Muscles -> Right)
                val labelSideX = if (organ.id in listOf("brain", "heart", "liver")) cx - w * 0.38f else cx + w * 0.38f
                drawLine(
                    color = organColor.copy(alpha = if (isSelected) 0.9f else 0.4f),
                    start = Offset(organX, organY),
                    end = Offset(labelSideX, organY),
                    strokeWidth = if (isSelected) 3f else 1.5f
                )
            }
        }
    }
}

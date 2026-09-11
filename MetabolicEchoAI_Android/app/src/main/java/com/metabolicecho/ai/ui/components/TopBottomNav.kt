package com.metabolicecho.ai.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.metabolicecho.ai.ui.theme.*

data class NavItem(
    val route: String,
    val title: String,
    val icon: ImageVector
)

@Composable
fun FuturisticBottomBar(
    currentRoute: String,
    onNavigate: (String) -> Unit,
    onFloatingAIClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val items = listOf(
        NavItem("home", "Home", Icons.Default.Dashboard),
        NavItem("timeline", "Timeline", Icons.Default.Timeline),
        NavItem("insights", "AI Assistant", Icons.Default.AutoAwesome),
        NavItem("report", "Report", Icons.Default.Description),
        NavItem("settings", "Profile", Icons.Default.Person)
    )

    val infiniteTransition = rememberInfiniteTransition(label = "aiPulse")
    val aiGlow by infiniteTransition.animateFloat(
        initialValue = 0.5f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(1400, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "aiGlow"
    )

    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 12.dp)
            .height(82.dp),
        contentAlignment = Alignment.Center
    ) {
        // Glassmorphic Nav Base
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(68.dp)
                .align(Alignment.BottomCenter)
                .glassCard(
                    shape = RoundedCornerShape(34.dp),
                    borderColor = GlassBorder,
                    backgroundColor = Color(0xDE0A0E24)
                )
                .padding(horizontal = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            items.forEachIndexed { index, item ->
                if (index == 2) {
                    // Spacer for central floating AI button
                    Spacer(modifier = Modifier.width(56.dp))
                } else {
                    val isSelected = currentRoute == item.route
                    val tint = if (isSelected) NeonBlue else TextSecondary

                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .clickable { onNavigate(item.route) }
                            .padding(vertical = 6.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = item.icon,
                            contentDescription = item.title,
                            tint = tint,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = item.title,
                            color = tint,
                            fontSize = 11.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                        )
                    }
                }
            }
        }

        // Center Floating Glowing AI Button
        Box(
            modifier = Modifier
                .size(64.dp)
                .align(Alignment.TopCenter)
                .clip(CircleShape)
                .background(
                    brush = Brush.sweepGradient(
                        colors = listOf(NeonBlue, ElectricPurple, EmeraldGreen, CyanGlow, NeonBlue)
                    )
                )
                .border(2.dp, TextPrimary.copy(alpha = aiGlow), CircleShape)
                .clickable { onFloatingAIClick() },
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.AutoAwesome,
                contentDescription = "AI Assistant",
                tint = DeepBlack,
                modifier = Modifier.size(32.dp)
            )
        }
    }
}

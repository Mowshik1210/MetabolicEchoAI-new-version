package com.metabolicecho.ai.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.metabolicecho.ai.ui.components.GlassCard
import com.metabolicecho.ai.ui.components.NeonButton
import com.metabolicecho.ai.ui.components.ParticleBackground
import com.metabolicecho.ai.ui.theme.*

@Composable
fun SettingsScreen(
    isDarkTheme: Boolean = true,
    onThemeToggle: () -> Unit = {},
    onNavigateToPrivacy: () -> Unit,
    onNavigateToReport: () -> Unit,
    onRecalibrateBaseline: () -> Unit,
    modifier: Modifier = Modifier
) {
    var notificationsEnabled by remember { mutableStateOf(true) }
    val scrollState = rememberScrollState()
    val context = androidx.compose.ui.platform.LocalContext.current

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        ParticleBackground(particleCount = 16)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(horizontal = 20.dp, vertical = 20.dp)
        ) {
            Text(
                text = "SYSTEM PREFERENCES & PROFILE",
                color = NeonBlue,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 2.sp
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Customization & Theme Switcher",
                color = MaterialTheme.colorScheme.onBackground,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(24.dp))

            GlassCard(
                modifier = Modifier.fillMaxWidth(),
                borderColor = if (isDarkTheme) GlassBorderDark else GlassBorderLight
            ) {
                Column {
                    Text(
                        text = "DISPLAY & THEME SETTINGS",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.2.sp
                    )
                    Spacer(modifier = Modifier.height(16.dp))

                    // WORKING Light/Dark Theme Toggle Row
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .clickable { onThemeToggle() }
                            .padding(vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = if (isDarkTheme) Icons.Default.DarkMode else Icons.Default.LightMode,
                                contentDescription = "Toggle Theme",
                                tint = NeonBlue
                            )
                            Spacer(modifier = Modifier.width(14.dp))
                            Column {
                                Text(
                                    text = if (isDarkTheme) "Dark Futuristic Mode (Active)" else "Light Clinical Mode (Active)",
                                    color = MaterialTheme.colorScheme.onBackground,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "Tap to switch between Light and Dark themes",
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    fontSize = 12.sp
                                )
                            }
                        }
                        Switch(
                            checked = isDarkTheme,
                            onCheckedChange = { onThemeToggle() },
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = DeepBlack,
                                checkedTrackColor = NeonBlue,
                                uncheckedThumbColor = Color.White,
                                uncheckedTrackColor = CyanGlow
                            )
                        )
                    }
            // ... (keep the rest of your SettingsScreen cards below this)

                    Box(modifier = Modifier.fillMaxWidth().height(1.dp).background(DividerColor))

                    // Notification Toggle
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(imageVector = Icons.Default.Notifications, contentDescription = null, tint = ElectricPurple)
                            Spacer(modifier = Modifier.width(14.dp))
                            Column {
                                Text(text = "Circadian Drift Notifications", color = TextPrimary, fontSize = 15.sp, fontWeight = FontWeight.Medium)
                                Text(text = "Alerts when metabolic score deviates > 15%", color = TextMuted, fontSize = 12.sp)
                            }
                        }
                        Switch(
                            checked = notificationsEnabled,
                            onCheckedChange = { notificationsEnabled = it },
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = DeepBlack,
                                checkedTrackColor = ElectricPurple
                            )
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Settings Group 2: SYSTEM PERMISSIONS (Activity Recognition, Body Sensors)
            GlassCard(
                modifier = Modifier.fillMaxWidth(),
                borderColor = EmeraldGreen,
                backgroundColor = Color(0x2600FF88)
            ) {
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "SYSTEM SENSOR PERMISSIONS",
                            color = EmeraldGreen,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.2.sp
                        )
                        Icon(imageVector = Icons.Default.Security, contentDescription = null, tint = EmeraldGreen)
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "Activity Recognition & Health Vitals",
                        color = MaterialTheme.colorScheme.onBackground,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "To allow the step counter and kinetic health vitals to run without manual setup, tap below to open Android App Permissions.",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 12.sp,
                        lineHeight = 18.sp
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    NeonButton(
                        text = "ENABLE SENSOR PERMISSIONS(SETTINGS)→",
                        onClick = {
                            try {
                                val intent = android.content.Intent(android.provider.Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
                                    data = android.net.Uri.fromParts("package", context.packageName, null)
                                }
                                context.startActivity(intent)
                            } catch (e: Exception) {
                                context.startActivity(android.content.Intent(android.provider.Settings.ACTION_SETTINGS))
                            }
                        },
                        primaryColor = EmeraldGreen,
                        secondaryColor = NeonBlue
                    )
                }
            }

            // Settings Group 2: Data & Privacy
            GlassCard(
                modifier = Modifier.fillMaxWidth(),
                borderColor = GlassBorder,
                backgroundColor = CardBackground
            ) {
                Column {
                    Text(
                        text = "PRIVACY & EXPORTS",
                        color = TextSecondary,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.2.sp
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    // Export Data
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onNavigateToReport() }
                            .padding(vertical = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(imageVector = Icons.Default.FileDownload, contentDescription = null, tint = EmeraldGreen)
                            Spacer(modifier = Modifier.width(14.dp))
                            Column {
                                Text(text = "Export Clinical Data Report", color = TextPrimary, fontSize = 15.sp, fontWeight = FontWeight.Medium)
                                Text(text = "Generate HIPAA-ready PDF for physician", color = TextMuted, fontSize = 12.sp)
                            }
                        }
                        Icon(imageVector = Icons.Default.ChevronRight, contentDescription = null, tint = TextSecondary)
                    }

                    Box(modifier = Modifier.fillMaxWidth().height(1.dp).background(DividerColor))

                    // Privacy Center
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onNavigateToPrivacy() }
                            .padding(vertical = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(imageVector = Icons.Default.Security, contentDescription = null, tint = NeonBlue)
                            Spacer(modifier = Modifier.width(14.dp))
                            Column {
                                Text(text = "Privacy First Center", color = TextPrimary, fontSize = 15.sp, fontWeight = FontWeight.Medium)
                                Text(text = "Inspect Edge-AI zero-cloud guarantee", color = TextMuted, fontSize = 12.sp)
                            }
                        }
                        Icon(imageVector = Icons.Default.ChevronRight, contentDescription = null, tint = TextSecondary)
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Settings Group 3: About & Hackathon Badge
            GlassCard(
                modifier = Modifier.fillMaxWidth(),
                borderColor = ElectricPurple,
                backgroundColor = Color(0x268A2BE2)
            ) {
                Column {
                    Text(
                        text = "ABOUT METABOLIC ECHO AI",
                        color = ElectricPurple,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.2.sp
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "Hackathon Edition • v1.0.0-HACKATHON",
                        color = TextPrimary,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "An Edge-AI Framework for Privacy-Preserving Digital Biomarker Discovery and Metabolic Health Monitoring.",
                        color = TextSecondary,
                        fontSize = 13.sp,
                        lineHeight = 18.sp
                    )

                    Spacer(modifier = Modifier.height(16.dp))
                    NeonButton(
                        text = "RE-CALIBRATE 2-MIN BASELINE",
                        onClick = onRecalibrateBaseline,
                        primaryColor = ElectricPurple,
                        secondaryColor = NeonBlue
                    )
                }
            }

            Spacer(modifier = Modifier.height(90.dp))
        }
    }
}

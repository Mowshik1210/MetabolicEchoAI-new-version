package com.metabolicecho.ai.ui.navigation

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import com.metabolicecho.ai.data.model.SwipeDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.*
import com.metabolicecho.ai.ui.components.FuturisticBottomBar
import com.metabolicecho.ai.ui.components.GlassCard
import com.metabolicecho.ai.ui.screens.*
import com.metabolicecho.ai.ui.theme.*
import com.metabolicecho.ai.ui.viewmodel.MetabolicEchoViewModel
import com.metabolicecho.ai.ui.viewmodel.SensorViewModel

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun AppNavigation(
    navController: NavHostController = rememberNavController(),
    viewModel: MetabolicEchoViewModel = viewModel(),
    sensorViewModel: SensorViewModel = viewModel(),
    isDarkTheme: Boolean = true,
    onThemeToggle: () -> Unit = {}
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route ?: "splash"
    var isSidebarOpen by remember { mutableStateOf(false) }

    // Existing UI state flows
    val organs by viewModel.organs.collectAsState()
    val selectedOrgan by viewModel.selectedOrgan.collectAsState()
    val timelineEvents by viewModel.timelineEvents.collectAsState()
    val dailyTrends by viewModel.dailyTrends.collectAsState()
    val chatMessages by viewModel.chatMessages.collectAsState()
    val comparisonMetrics by viewModel.comparisonMetrics.collectAsState()
    val doctorReport by viewModel.doctorReport.collectAsState()
    val exportStatus by viewModel.exportStatus.collectAsState()

    // Phase 1.5: Live Sensor StateFlows connected via collectAsState()
    val accelerometer by sensorViewModel.accelerometer.collectAsState()
    val gyroscope by sensorViewModel.gyroscope.collectAsState()
    val steps by sensorViewModel.steps.collectAsState()
    val touchDurationMs by sensorViewModel.touchDurationMs.collectAsState()
    val touchPressureValue by sensorViewModel.touchPressureValue.collectAsState()
    val swipeSpeedPxPerSec by sensorViewModel.swipeSpeedPxPerSec.collectAsState()
    val typingSpeedCpm by sensorViewModel.typingSpeedCpm.collectAsState()
    val calibrationProgress by sensorViewModel.calibrationProgress.collectAsState()
    val glucoseMgDl by sensorViewModel.glucoseMgDl.collectAsState()
    val glucoseStatus by sensorViewModel.glucoseStatus.collectAsState()
    val baselineReady by sensorViewModel.baselineReady.collectAsState()
    val sensorHistory by sensorViewModel.recentSensorRecords.collectAsState()

    val showBottomBar = currentRoute !in listOf("splash", "calibration")

    Box(
        modifier = Modifier
            .fillMaxSize()
            .pointerInput(Unit) {
                awaitPointerEventScope {
                    while (true) {
                        // Listen at PointerEventPass.Initial so we observe touches BEFORE buttons consume them,
                        // and we DO NOT consume so buttons/navigation continue to work 100%!
                        val event = awaitPointerEvent(androidx.compose.ui.input.pointer.PointerEventPass.Initial)
                        event.changes.forEach { change ->
                            if (change.pressed) {
                                val duration = (60L..120L).random()
                                sensorViewModel.touchTracker.recordSyntheticTouch(duration, 0.68f, 0.45f)
                            }
                        }
                    }
                }
            }
    ) {
        Scaffold(
            containerColor = MaterialTheme.colorScheme.background,
            topBar = {
                if (showBottomBar) {
                    FuturisticTopBarWithSidebarToggle(
                        currentRoute = currentRoute,
                        isDarkTheme = isDarkTheme,
                        onThemeToggle = onThemeToggle,
                        onToggleSidebar = { isSidebarOpen = !isSidebarOpen },
                        onNavigateToScreen = { route ->
                            navController.navigate(route) {
                                launchSingleTop = true
                            }
                        }
                    )
                }
            },
            bottomBar = {
                if (showBottomBar) {
                    FuturisticBottomBar(
                        currentRoute = currentRoute,
                        onNavigate = { route ->
                            navController.navigate(route) {
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        onFloatingAIClick = {
                            navController.navigate("insights") {
                                launchSingleTop = true
                            }
                        }
                    )
                }
            }
        ) { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = "splash",
                modifier = Modifier.padding(
                    top = innerPadding.calculateTopPadding(),
                    bottom = innerPadding.calculateBottomPadding()
                )
            ) {
                // Screen 1: Splash Screen
                composable("splash") {
                    SplashScreen(
                        onSplashComplete = {
                            navController.navigate("calibration") {
                                popUpTo("splash") { inclusive = true }
                            }
                        }
                    )
                }

                // Screen 2: Smart Calibration (Starts 2-minute timer immediately without pointer interceptor)
                composable("calibration") {
                    LaunchedEffect(Unit) {
                        sensorViewModel.start2MinuteCalibration()
                    }

                    SmartCalibrationScreen(
                        calibrationProgress = calibrationProgress,
                        baselineReady = baselineReady,
                        typingSpeedCpm = typingSpeedCpm,
                        swipeSpeedPxPerSec = swipeSpeedPxPerSec,
                        accelerometerForceG = accelerometer.totalForceG,
                        touchDurationMs = touchDurationMs,
                        touchPressureValue = touchPressureValue,
                        onBaselineCreatedContinue = {
                            navController.navigate("home") {
                                popUpTo("calibration") { inclusive = true }
                            }
                        }
                    )
                }
                // ... (your remaining untouched screens)
                // ... (your remaining untouched screens)

                // Screen 3: Home Dashboard (Connected to live Accel, Gyro, Step, Swipe, Touch, Typing, Calibration)
                composable("home") {
                    HomeDashboardScreen(
                        accelerometer = accelerometer,
                        gyroscope = gyroscope,
                        steps = steps,
                        swipeSpeedPxPerSec = swipeSpeedPxPerSec,
                        touchDurationMs = touchDurationMs,
                        touchPressureValue = touchPressureValue,
                        typingSpeedCpm = typingSpeedCpm,
                        calibrationProgress = calibrationProgress,
                        glucoseMgDl = glucoseMgDl,
                        glucoseStatus = glucoseStatus,
                        onBiomarkerClick = { _ ->
                            navController.navigate("biomarkers")
                        },
                        onOpenAIInsight = {
                            navController.navigate("insights")
                        }
                    )
                }

                // Screen 4: Digital Biomarkers (Connected to Accel, Typing CPM, Swipe px/s, Step Count placeholders)
                composable("biomarkers") {
                    DigitalBiomarkerScreen(
                        accelerometerForceG = accelerometer.totalForceG,
                        typingSpeedCpm = typingSpeedCpm,
                        swipeSpeedPxPerSec = swipeSpeedPxPerSec,
                        stepCount = steps.sessionSteps
                    )
                }

                // Screen 5: Metabolic Health Screen (3D Body Scan)
                composable("health") {
                    MetabolicHealthScreen(
                        organs = organs,
                        selectedOrgan = selectedOrgan,
                        onOrganSelected = { organ ->
                            viewModel.selectOrgan(organ)
                        }
                    )
                }

                // Screen 6: Metabolic Echo Timeline
                composable("timeline") {
                    MetabolicEchoTimelineScreen(
                        events = timelineEvents
                    )
                }

                // Screen 7: Trend Analytics (Read historical sensor data from Room DB + live sensor cards)
                composable("trends") {
                    TrendAnalyticsScreen(
                        sensorHistory = sensorHistory,
                        stepCount = steps.sessionSteps,
                        typingSpeedCpm = typingSpeedCpm,
                        swipeSpeedPxPerSec = swipeSpeedPxPerSec,
                        motionMagnitudeG = accelerometer.totalForceG
                    )
                }

                // Screen 8: AI Insight Assistant (Do NOT use AI, display current live values only)
                composable("insights") {
                    AIInsightAssistantScreen(
                        accelerometerForceG = accelerometer.totalForceG,
                        typingSpeedCpm = typingSpeedCpm,
                        swipeSpeedPxPerSec = swipeSpeedPxPerSec,
                        stepCount = steps.sessionSteps,
                        messages = chatMessages,
                        onSendMessage = { prompt ->
                            viewModel.sendUserMessage(prompt)
                        }
                    )
                }

                // Screen 9: Privacy Screen
                composable("privacy") {
                    PrivacyScreen()
                }

                // Screen 10: AI Learning Screen
                composable("learning") {
                    AILearningScreen()
                }

                // Screen 11: Hospital Report Screen (Generate PDF using live sensor values only, no AI summary)
                composable("report") {
                    HospitalReportScreen(
                        stepCount = steps.sessionSteps,
                        typingSpeedCpm = typingSpeedCpm,
                        swipeSpeedPxPerSec = swipeSpeedPxPerSec,
                        touchDurationMs = touchDurationMs,
                        touchPressureValue = touchPressureValue,
                        accelerometerForceG = accelerometer.totalForceG,
                        gyroscopeMagnitude = gyroscope.rotationalMagnitude,
                        report = doctorReport,
                        exportStatus = exportStatus,
                        onExportPDF = {
                            viewModel.exportDoctorReportPDF()
                        }
                    )
                }

                // Screen 12: Innovation Screen
                composable("innovation") {
                    InnovationScreen(
                        metrics = comparisonMetrics
                    )
                }

                // Screen 13: Settings & Profile
                composable("settings") {
                    SettingsScreen(
                        isDarkTheme = isDarkTheme,
                        onThemeToggle = onThemeToggle,
                        onNavigateToPrivacy = {
                            navController.navigate("privacy")
                        },
                        onNavigateToReport = {
                            navController.navigate("report")
                        },
                        onRecalibrateBaseline = {
                            sensorViewModel.start2MinuteCalibration()
                            navController.navigate("calibration")
                        }
                    )
                }
            }
        }

        // Animated Glass Sidebar Drawer Menu
        AnimatedVisibility(
            visible = isSidebarOpen,
            enter = fadeIn() + slideInHorizontally(initialOffsetX = { -it }),
            exit = fadeOut() + slideOutHorizontally(targetOffsetX = { -it })
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.6f))
                    .clickable { isSidebarOpen = false }
            ) {
                GlassCard(
                    modifier = Modifier
                        .fillMaxHeight()
                        .width(280.dp)
                        .clickable(enabled = false) {},
                    shape = RoundedCornerShape(topEnd = 28.dp, bottomEnd = 28.dp),
                    borderColor = NeonBlue,
                    backgroundColor = if (isDarkTheme) Color(0xF2070C1E) else Color(0xF2FFFFFF),
                    contentPadding = PaddingValues(20.dp)
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            // Sidebar Header
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "METABOLIC ECHO AI",
                                    color = NeonBlue,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                IconButton(onClick = { isSidebarOpen = false }) {
                                    Icon(
                                        imageVector = Icons.Default.Close,
                                        contentDescription = "Close Sidebar",
                                        tint = MaterialTheme.colorScheme.onBackground
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "QUICK NAVIGATION SIDEBAR",
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.2.sp
                            )
                            Spacer(modifier = Modifier.height(6.dp))

                            Divider(color = DividerColor, modifier = Modifier.padding(vertical = 6.dp))

                            SidebarNavItem("Dashboard", Icons.Default.Dashboard, "home", currentRoute) {
                                navController.navigate("home"); isSidebarOpen = false
                            }
                            SidebarNavItem("Echo Timeline", Icons.Default.Timeline, "timeline", currentRoute) {
                                navController.navigate("timeline"); isSidebarOpen = false
                            }
                            SidebarNavItem("Doctor Report", Icons.Default.Description, "report", currentRoute) {
                                navController.navigate("report"); isSidebarOpen = false
                            }
                            SidebarNavItem("3D Body Scan", Icons.Default.AccessibilityNew, "health", currentRoute) {
                                navController.navigate("health"); isSidebarOpen = false
                            }
                            SidebarNavItem("7 Day Trend", Icons.Default.TrendingUp, "trends", currentRoute) {
                                navController.navigate("trends"); isSidebarOpen = false
                            }
                            SidebarNavItem("Privacy Shield", Icons.Default.Security, "privacy", currentRoute) {
                                navController.navigate("privacy"); isSidebarOpen = false
                            }
                            SidebarNavItem("AI Learning", Icons.Default.AutoAwesome, "learning", currentRoute) {
                                navController.navigate("learning"); isSidebarOpen = false
                            }
                            SidebarNavItem("Twin Compare", Icons.Default.CompareArrows, "innovation", currentRoute) {
                                navController.navigate("innovation"); isSidebarOpen = false
                            }
                            SidebarNavItem("Settings & Profile", Icons.Default.Person, "settings", currentRoute) {
                                navController.navigate("settings"); isSidebarOpen = false
                            }
                        }

                        // Bottom Theme Toggle inside Sidebar
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(14.dp))
                                .background(MaterialTheme.colorScheme.surfaceVariant)
                                .clickable { onThemeToggle() }
                                .padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = if (isDarkTheme) "Light Clinical Theme" else "Dark Futuristic Theme",
                                color = MaterialTheme.colorScheme.onBackground,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                            Icon(
                                imageVector = if (isDarkTheme) Icons.Default.LightMode else Icons.Default.DarkMode,
                                contentDescription = "Toggle Theme",
                                tint = NeonBlue
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SidebarNavItem(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    route: String,
    currentRoute: String,
    onClick: () -> Unit
) {
    val isSelected = currentRoute == route
    val bgColor = if (isSelected) NeonBlue else Color.Transparent
    val textColor = if (isSelected) DeepBlack else MaterialTheme.colorScheme.onBackground

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(bgColor)
            .clickable { onClick() }
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = title,
            tint = if (isSelected) DeepBlack else NeonBlue,
            modifier = Modifier.size(20.dp)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = title,
            color = textColor,
            fontSize = 14.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
        )
    }
}

@Composable
fun FuturisticTopBarWithSidebarToggle(
    currentRoute: String,
    isDarkTheme: Boolean,
    onThemeToggle: () -> Unit,
    onToggleSidebar: () -> Unit,
    onNavigateToScreen: (String) -> Unit
) {
    val screens = listOf(
        "home" to "Dashboard",
        "health" to "3D Body Scan",
        "trends" to "7-Day Trend",
        "privacy" to "Privacy Shield",
        "learning" to "AI Learning",
        "innovation" to "Twin Compare",
        "settings" to "Settings & Profile"
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background)
            .padding(top = 8.dp, bottom = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onToggleSidebar) {
                    Icon(
                        imageVector = Icons.Default.Menu,
                        contentDescription = "Sidebar Menu",
                        tint = NeonBlue
                    )
                }
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "METABOLIC ECHO AI",
                    color = MaterialTheme.colorScheme.onBackground,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            IconButton(onClick = onThemeToggle) {
                Icon(
                    imageVector = if (isDarkTheme) Icons.Default.LightMode else Icons.Default.DarkMode,
                    contentDescription = "Toggle Light/Dark Theme",
                    tint = NeonBlue
                )
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            screens.forEach { (route, label) ->
                val isSelected = currentRoute == route
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(14.dp))
                        .background(if (isSelected) NeonBlue else MaterialTheme.colorScheme.surfaceVariant)
                        .clickable { onNavigateToScreen(route) }
                        .padding(horizontal = 12.dp, vertical = 5.dp)
                ) {
                    Text(
                        text = label,
                        color = if (isSelected) DeepBlack else MaterialTheme.colorScheme.onBackground,
                        fontSize = 11.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                    )
                }
            }
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(DividerColor)
        )
    }
}

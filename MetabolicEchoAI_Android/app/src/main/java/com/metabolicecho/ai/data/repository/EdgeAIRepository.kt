package com.metabolicecho.ai.data.repository

import com.metabolicecho.ai.data.model.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.delay

class EdgeAIRepository {

    fun getBiomarkerScores(): List<BiomarkerScore> = listOf(
        BiomarkerScore(
            id = "motor",
            name = "Motor Biomarker",
            percentage = 92,
            description = "Typing cadence, touch latency, and micro-motion stability match peak healthy neural-motor output.",
            category = "Neuro-Kinetic",
            colorHex = "#00F0FF",
            trend = "+3% vs Baseline"
        ),
        BiomarkerScore(
            id = "cognitive",
            name = "Cognitive Biomarker",
            percentage = 81,
            description = "App navigation speed, swipe precision, and decision fluidity show minimal cognitive fatigue.",
            category = "Executive",
            colorHex = "#8A2BE2",
            trend = "Stable"
        ),
        BiomarkerScore(
            id = "behaviour",
            name = "Behaviour Biomarker",
            percentage = 89,
            description = "Circadian phone usage and scroll rhythm align with healthy metabolic balance.",
            category = "Circadian",
            colorHex = "#00E5FF",
            trend = "+5% Today"
        ),
        BiomarkerScore(
            id = "recovery",
            name = "Recovery Biomarker",
            percentage = 75,
            description = "Post-exertion stillness and evening sensor quietness indicate active metabolic restoration.",
            category = "Restoration",
            colorHex = "#00FF88",
            trend = "Improving"
        )
    )

    fun getMetabolicOrgans(): List<MetabolicOrgan> = listOf(
        MetabolicOrgan(
            id = "brain",
            name = "Brain",
            status = "Optimal Cadence",
            wellnessScore = 91,
            details = "Normal neuro-motor touch latency & typing fluidity. Zero tremor artifacts in cranium.",
            colorHex = "#8A2BE2",
            normalizedY = 0.11f // Placed exactly in the cranium/head
        ),
        MetabolicOrgan(
            id = "heart",
            name = "Heart",
            status = "Rhythm Stable",
            wellnessScore = 88,
            details = "Stable 60 BPM cardiothoracic pulse pressure proxy via gyroscope micro-vibration analysis.",
            colorHex = "#FF007F",
            normalizedY = 0.31f // Left chest cardiothoracic cavity
        ),
        MetabolicOrgan(
            id = "liver",
            name = "Liver",
            status = "Metabolic Calm",
            wellnessScore = 84,
            details = "Regular overnight fasting cadence detected via zero-interaction windows.",
            colorHex = "#00E5FF",
            normalizedY = 0.45f // Right upper abdomen below ribs (NOT under the leg!)
        ),
        MetabolicOrgan(
            id = "pancreas",
            name = "Pancreas",
            status = "Glycemic Steady",
            wellnessScore = 86,
            details = "Postprandial glycemic stability inferred from swipe velocity recovery curve.",
            colorHex = "#00F0FF",
            normalizedY = 0.54f // Center-left upper abdomen below stomach
        ),
        MetabolicOrgan(
            id = "muscles",
            name = "Muscles",
            status = "High Kinetic Efficiency",
            wellnessScore = 89,
            details = "Walking gait symmetry & accelerometer kinetic efficiency across thigh/quadriceps.",
            colorHex = "#00FF88",
            normalizedY = 0.74f // Thigh/quadriceps kinetic gait center
        )
    )

    fun getTimelineEvents(): List<TimelineEvent> = listOf(
        TimelineEvent(
            id = "morning",
            timeOfDay = "Morning",
            timeRange = "08:30 AM",
            status = "Stable",
            score = 90,
            detail = "Morning baseline established. Typing rhythm crisp, touch latency < 42ms.",
            isDrift = false,
            iconName = "stable"
        ),
        TimelineEvent(
            id = "lunch",
            timeOfDay = "After Lunch",
            timeRange = "01:30 PM",
            status = "Slight Behaviour Drift",
            score = 79,
            detail = "Slight swipe latency dip (+14ms) typical of postprandial glycemic response.",
            isDrift = true,
            iconName = "drift"
        ),
        TimelineEvent(
            id = "walk",
            timeOfDay = "Evening Walk",
            timeRange = "06:15 PM",
            status = "Recovery",
            score = 86,
            detail = "Accelerated kinetic gait detected. Motor stability improving rapidly.",
            isDrift = false,
            iconName = "recovery"
        ),
        TimelineEvent(
            id = "night",
            timeOfDay = "Night",
            timeRange = "09:45 PM",
            status = "Back to Stable",
            score = 89,
            detail = "Pre-sleep interaction calm. All digital biomarkers nominal.",
            isDrift = false,
            iconName = "stable"
        )
    )

    fun getDailyTrends(): List<DailyTrend> = listOf(
        DailyTrend("Mon", 82, 6400, 84, "Walking increased."),
        DailyTrend("Tue", 84, 7100, 86, "Typing rhythm improved."),
        DailyTrend("Wed", 85, 7800, 87, "Motion became more stable."),
        DailyTrend("Thu", 83, 6900, 85, "Swipe consistency increased."),
        DailyTrend("Fri", 86, 8400, 89, "Walking increased."),
        DailyTrend("Sat", 88, 9200, 91, "Typing rhythm improved."),
        DailyTrend("Sun", 89, 9600, 93, "Motion became more stable.")
    )

    fun getInitialAIConversation(): List<AIChatMessage> = listOf(
        AIChatMessage(
            id = "1",
            sender = "Metabolic Echo AI",
            text = "Today's behavioural pattern suggests improved motor consistency.",
            timestamp = "09:12 AM",
            isAI = true
        ),
        AIChatMessage(
            id = "2",
            sender = "Metabolic Echo AI",
            text = "Increased walking activity positively influenced your digital biomarker score.",
            timestamp = "09:13 AM",
            isAI = true
        ),
        AIChatMessage(
            id = "3",
            sender = "Metabolic Echo AI",
            text = "Maintain your current lifestyle. Your post-meal swipe recovery has accelerated by 18% compared to last week.",
            timestamp = "09:14 AM",
            isAI = true
        )
    )

    fun getComparisonMetrics(): List<ComparisonMetric> = listOf(
        ComparisonMetric("Motor", 90, 92, "Above healthy baseline (+2%)"),
        ComparisonMetric("Recovery", 85, 75, "Rest period ongoing (-10%)"),
        ComparisonMetric("Behaviour", 88, 89, "Optimal circadian alignment (+1%)"),
        ComparisonMetric("Cognition", 85, 81, "Slight afternoon variance (-4%)")
    )

    fun getDoctorReport(): DoctorReportData = DoctorReportData()

    fun streamSensorCalibration(): Flow<List<CalibrationSensorMetric>> = flow {
        var progress = 0f
        while (progress <= 1f) {
            val typingRhythm = 42 + (Math.random() * 4).toInt()
            val swipeVelocity = 840 + (Math.random() * 50).toInt()
            val accelG = 0.98 + (Math.random() * 0.04)
            val touchPrecision = 96 + (Math.random() * 3).toInt()

            emit(
                listOf(
                    CalibrationSensorMetric("Typing Rhythm", "$typingRhythm ms", "latency", progress),
                    CalibrationSensorMetric("Swipe Velocity", "$swipeVelocity px/s", "speed", progress),
                    CalibrationSensorMetric("Motion Stability", "%.2f G".format(accelG), "gyro/accel", progress),
                    CalibrationSensorMetric("Touch Precision", "$touchPrecision %", "accuracy", progress)
                )
            )
            delay(100L)
            progress += 0.02f
        }
    }
}

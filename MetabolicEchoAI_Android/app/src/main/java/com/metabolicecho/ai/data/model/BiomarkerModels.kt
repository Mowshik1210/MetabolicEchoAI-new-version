package com.metabolicecho.ai.data.model

data class BiomarkerScore(
    val id: String,
    val name: String,
    val percentage: Int,
    val description: String,
    val category: String,
    val colorHex: String,
    val trend: String = "Stable"
)

data class MetabolicOrgan(
    val id: String,
    val name: String,
    val status: String,
    val wellnessScore: Int,
    val details: String,
    val colorHex: String,
    val normalizedY: Float // Vertical position on human body canvas (0.0 to 1.0)
)

data class TimelineEvent(
    val id: String,
    val timeOfDay: String,
    val timeRange: String,
    val status: String,
    val score: Int,
    val detail: String,
    val isDrift: Boolean = false,
    val iconName: String = "stable"
)

data class DailyTrend(
    val dayName: String,
    val score: Int,
    val walkingSteps: Int,
    val typingStability: Int,
    val detail: String
)

data class AIChatMessage(
    val id: String,
    val sender: String,
    val text: String,
    val timestamp: String,
    val isAI: Boolean
)

data class DoctorReportData(
    val patientId: String = "M-ECHO-8842",
    val patientName: String = "Alex Rivera",
    val baselineEstablishedDate: String = "2026-08-04",
    val digitalBiomarkerScore: Int = 88,
    val behaviourTrend: String = "Stable & Improving",
    val activityTrend: String = "+14% Daily Movement Consistency",
    val aiSummary: String = "Passive interaction analysis over 7 days confirms healthy metabolic regulation. Sensor metrics indicate zero neuro-motor tremors and steady postprandial glycemic recovery markers.",
    val weeklyScores: List<Int> = listOf(82, 84, 85, 83, 86, 88, 89)
)

data class ComparisonMetric(
    val category: String,
    val healthyScore: Int,
    val currentScore: Int,
    val insight: String
)

data class CalibrationSensorMetric(
    val name: String,
    val currentValue: String,
    val unit: String,
    val progress: Float
)

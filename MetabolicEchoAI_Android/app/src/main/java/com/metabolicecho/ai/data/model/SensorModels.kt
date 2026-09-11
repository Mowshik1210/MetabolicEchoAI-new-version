package com.metabolicecho.ai.data.model

data class AccelerometerData(
    val x: Float = 0f,
    val y: Float = 0f,
    val z: Float = 0f,
    val totalForceG: Float = 1.0f,
    val timestamp: Long = System.currentTimeMillis()
)

data class GyroscopeData(
    val x: Float = 0f,
    val y: Float = 0f,
    val z: Float = 0f,
    val rotationalMagnitude: Float = 0f,
    val timestamp: Long = System.currentTimeMillis()
)

data class StepCountData(
    val totalSteps: Int = 0,
    val sessionSteps: Int = 0,
    val cadenceStepsPerMin: Float = 0f,
    val timestamp: Long = System.currentTimeMillis()
)

data class TouchMetrics(
    val lastTouchDurationMs: Long = 0L,
    val averageTouchDurationMs: Long = 0L,
    val currentPressure: Float = 1.0f,
    val touchSize: Float = 0.5f,
    val totalTouchCount: Int = 0,
    val timestamp: Long = System.currentTimeMillis()
)

data class SwipeMetrics(
    val lastSwipeDistancePx: Float = 0f,
    val lastSwipeSpeedPxPerSec: Float = 0f,
    val swipeDirection: SwipeDirection = SwipeDirection.NONE,
    val averageSwipeSpeedPxPerSec: Float = 0f,
    val totalSwipeCount: Int = 0,
    val timestamp: Long = System.currentTimeMillis()
)

enum class SwipeDirection {
    UP, DOWN, LEFT, RIGHT, NONE
}

data class TypingMetrics(
    val keyIntervalMs: Long = 0L,
    val averageKeyIntervalMs: Long = 0L,
    val charactersPerMinute: Int = 0,
    val wordsPerMinute: Int = 0,
    val backspaceCount: Int = 0,
    val typingAccuracyPercentage: Float = 100f,
    val totalCharactersTyped: Int = 0,
    val timestamp: Long = System.currentTimeMillis()
)

data class SensorSessionBaseline(
    val avgAccelG: Float = 1.0f,
    val avgGyroMagnitude: Float = 0f,
    val avgStepCadence: Float = 0f,
    val avgTouchDurationMs: Long = 0L,
    val avgTouchPressure: Float = 1.0f,
    val avgSwipeSpeedPxPerSec: Float = 0f,
    val avgKeyIntervalMs: Long = 0L,
    val avgCpm: Int = 0,
    val accuracyPercentage: Float = 100f,
    val durationSeconds: Int = 120,
    val timestamp: Long = System.currentTimeMillis()
)

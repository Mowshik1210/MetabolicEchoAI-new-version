package com.metabolicecho.ai.domain.engine

import com.metabolicecho.ai.data.model.*
import kotlin.math.abs
import kotlin.math.roundToInt

data class BiomarkerResult(
    val overallScore: Int = 88,
    val motorScore: Int = 92,
    val cognitiveScore: Int = 81,
    val behavioralScore: Int = 89,
    val recoveryScore: Int = 75,
    val motorInsight: String = "Typing cadence and micro-motion stability match peak healthy neural-motor output.",
    val cognitiveInsight: String = "App navigation speed and swipe precision show minimal cognitive fatigue.",
    val behavioralInsight: String = "Circadian phone usage and scroll rhythm align with stable metabolic balance.",
    val recoveryInsight: String = "Post-exertion stillness and evening sensor quietness indicate active restoration.",
    val isMedicalDiagnosis: Boolean = false, // Always false: Rule-based digital wellness proxy
    val timestamp: Long = System.currentTimeMillis()
)

/**
 * Phase 2 – Rule-Based Digital Biomarker Engine
 *
 * NOTE: Do not claim medical diagnosis. This rule-based engine computes digital wellness proxy metrics
 * (Motor, Cognitive, Behavioral, Recovery) from passive smartphone interaction physics.
 */
class DigitalBiomarkerEngine {

    fun computeBiomarkers(
        accel: AccelerometerData,
        gyro: GyroscopeData,
        steps: StepCountData,
        touch: TouchMetrics,
        swipe: SwipeMetrics,
        typing: TypingMetrics,
        baseline: SensorSessionBaseline? = null
    ): BiomarkerResult {

        // 1. Motor Biomarker (0-100): Touch duration consistency, accelerometer stability, swipe precision
        val touchStability = if (touch.averageTouchDurationMs > 0) {
            val delta = abs(touch.lastTouchDurationMs - touch.averageTouchDurationMs)
            (100f - (delta / 4f)).coerceIn(60f, 98f)
        } else {
            92f
        }
        val accelStability = (100f - abs(accel.totalForceG - 1.0f) * 45f).coerceIn(65f, 99f)
        val motorScore = ((touchStability * 0.6f + accelStability * 0.4f)).roundToInt().coerceIn(0, 100)

        // 2. Cognitive Biomarker (0-100): Typing rhythm consistency (CPM/keyInterval) & accuracy
        val typingSpeedScore = (typing.charactersPerMinute / 3f).coerceIn(55f, 95f)
        val accuracyScore = typing.typingAccuracyPercentage.coerceIn(50f, 100f)
        val cognitiveScore = ((typingSpeedScore * 0.45f + accuracyScore * 0.55f)).roundToInt().coerceIn(0, 100)

        // 3. Behavioral Biomarker (0-100): Circadian swipe velocity & touch pressure consistency
        val swipeScore = (swipe.averageSwipeSpeedPxPerSec / 10f).coerceIn(60f, 96f)
        val pressureConsistency = (touch.currentPressure * 115f).coerceIn(65f, 95f)
        val behavioralScore = ((swipeScore * 0.5f + pressureConsistency * 0.5f)).roundToInt().coerceIn(0, 100)

        // 4. Recovery Biomarker (0-100): Step cadence restoration & evening stillness (low gyro/accel noise)
        val stepRestoration = if (steps.sessionSteps > 0) {
            (70f + (steps.sessionSteps / 5f)).coerceIn(70f, 95f)
        } else {
            75f
        }
        val stillnessBonus = if (gyro.rotationalMagnitude < 0.2f) 8f else 0f
        val recoveryScore = (stepRestoration + stillnessBonus).roundToInt().coerceIn(0, 100)

        // Overall Digital Biomarker Score (Weighted Average)
        val overallScore = (
                motorScore * 0.30f +
                cognitiveScore * 0.25f +
                behavioralScore * 0.25f +
                recoveryScore * 0.20f
        ).roundToInt().coerceIn(0, 100)

        return BiomarkerResult(
            overallScore = overallScore,
            motorScore = motorScore,
            cognitiveScore = cognitiveScore,
            behavioralScore = behavioralScore,
            recoveryScore = recoveryScore,
            motorInsight = "Typing cadence ($motorScore%) and micro-motion stability match peak healthy neural-motor output.",
            cognitiveInsight = "Typing rhythm accuracy (${typing.typingAccuracyPercentage.roundToInt()}%) shows minimal cognitive fatigue.",
            behavioralInsight = "Circadian swipe velocity (${swipe.averageSwipeSpeedPxPerSec.roundToInt()} px/s) aligns with stable metabolic balance.",
            recoveryInsight = "Step cadence (${steps.sessionSteps} steps) and stillness indicate active metabolic restoration.",
            isMedicalDiagnosis = false,
            timestamp = System.currentTimeMillis()
        )
    }
}

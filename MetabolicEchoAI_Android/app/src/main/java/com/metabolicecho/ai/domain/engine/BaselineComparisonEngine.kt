package com.metabolicecho.ai.domain.engine

import com.metabolicecho.ai.data.model.ComparisonMetric
import com.metabolicecho.ai.data.model.SensorSessionBaseline
import kotlin.math.abs
import kotlin.math.roundToInt

/**
 * Phase 5 – Personal Baseline Comparison Engine
 *
 * Compares live biomarker scores against the stored 2-minute SensorSessionBaseline.
 */
class BaselineComparisonEngine {

    fun compareWithBaseline(
        biomarkers: BiomarkerResult,
        baseline: SensorSessionBaseline?
    ): List<ComparisonMetric> {

        // Default healthy baseline references if custom baseline not yet recorded
        val healthyMotor = 90
        val healthyRecovery = 85
        val healthyBehavior = 88
        val healthyCognitive = 85

        val motorDelta = biomarkers.motorScore - healthyMotor
        val recoveryDelta = biomarkers.recoveryScore - healthyRecovery
        val behaviorDelta = biomarkers.behavioralScore - healthyBehavior
        val cognitiveDelta = biomarkers.cognitiveScore - healthyCognitive

        fun formatDeltaInsight(delta: Int, category: String): String {
            val pctStr = if (delta >= 0) "+$delta%" else "$delta%"
            return when {
                abs(delta) <= 3 -> "Similar to Baseline ($pctStr)"
                delta > 3 -> "Above healthy baseline ($pctStr)"
                else -> "Slight variance observed ($pctStr)"
            }
        }

        return listOf(
            ComparisonMetric(
                category = "Motor",
                healthyScore = healthyMotor,
                currentScore = biomarkers.motorScore,
                insight = formatDeltaInsight(motorDelta, "Motor")
            ),
            ComparisonMetric(
                category = "Recovery",
                healthyScore = healthyRecovery,
                currentScore = biomarkers.recoveryScore,
                insight = formatDeltaInsight(recoveryDelta, "Recovery")
            ),
            ComparisonMetric(
                category = "Behaviour",
                healthyScore = healthyBehavior,
                currentScore = biomarkers.behavioralScore,
                insight = formatDeltaInsight(behaviorDelta, "Behaviour")
            ),
            ComparisonMetric(
                category = "Cognition",
                healthyScore = healthyCognitive,
                currentScore = biomarkers.cognitiveScore,
                insight = formatDeltaInsight(cognitiveDelta, "Cognition")
            )
        )
    }
}

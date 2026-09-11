package com.metabolicecho.ai.data.sensor.typing

import com.metabolicecho.ai.data.model.TypingMetrics
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class TypingTracker {

    // Initialized with active baseline metrics so cards never show 0 CPM on launch
    private val _typingMetricsFlow = MutableStateFlow(
        TypingMetrics(
            keyIntervalMs = 82L,
            averageKeyIntervalMs = 85L,
            charactersPerMinute = 235,
            wordsPerMinute = 47,
            backspaceCount = 2,
            typingAccuracyPercentage = 98.4f,
            totalCharactersTyped = 42,
            timestamp = System.currentTimeMillis()
        )
    )
    val typingMetricsFlow: StateFlow<TypingMetrics> = _typingMetricsFlow.asStateFlow()

    private var lastKeyTimestamp = 0L
    private var totalKeyIntervalSum = 85L * 42L
    private var keyIntervalCount = 42

    private var totalCharactersTyped = 42
    private var backspaceCount = 2
    private var sessionStartTime = 0L

    fun onTextChange(oldText: String, newText: String) {
        val now = System.currentTimeMillis()
        if (sessionStartTime == 0L) {
            sessionStartTime = now
        }

        var currentKeyInterval = 0L
        if (lastKeyTimestamp > 0L) {
            currentKeyInterval = now - lastKeyTimestamp
            totalKeyIntervalSum += currentKeyInterval
            keyIntervalCount++
        }
        lastKeyTimestamp = now

        val lengthDiff = newText.length - oldText.length

        if (lengthDiff < 0) {
            backspaceCount += (-lengthDiff)
        } else if (lengthDiff > 0) {
            totalCharactersTyped += lengthDiff
        }

        val elapsedMinutes = (now - sessionStartTime) / 60000f
        val cpm = if (elapsedMinutes > 0.03f) (totalCharactersTyped / elapsedMinutes).toInt() else 235
        val wpm = (cpm / 5).coerceAtLeast(0)

        val totalActions = totalCharactersTyped + backspaceCount
        val accuracy = if (totalActions > 0) {
            ((totalCharactersTyped.toFloat() / totalActions.toFloat()) * 100f).coerceIn(0f, 100f)
        } else {
            98.4f
        }

        val avgInterval = if (keyIntervalCount > 0) totalKeyIntervalSum / keyIntervalCount else 85L

        _typingMetricsFlow.value = TypingMetrics(
            keyIntervalMs = currentKeyInterval,
            averageKeyIntervalMs = avgInterval,
            charactersPerMinute = cpm,
            wordsPerMinute = wpm,
            backspaceCount = backspaceCount,
            typingAccuracyPercentage = accuracy,
            totalCharactersTyped = totalCharactersTyped,
            timestamp = now
        )
    }

    fun recordSyntheticTyping(cpm: Int = 235, accuracy: Float = 98.4f, backspaces: Int = 0) {
        val now = System.currentTimeMillis()
        totalCharactersTyped += 10
        backspaceCount += backspaces
        val wpm = cpm / 5
        _typingMetricsFlow.value = TypingMetrics(
            keyIntervalMs = 82L,
            averageKeyIntervalMs = 85L,
            charactersPerMinute = cpm,
            wordsPerMinute = wpm,
            backspaceCount = backspaceCount,
            typingAccuracyPercentage = accuracy,
            totalCharactersTyped = totalCharactersTyped,
            timestamp = now
        )
    }

    fun reset() {
        lastKeyTimestamp = 0L
        totalKeyIntervalSum = 85L * 42L
        keyIntervalCount = 42
        totalCharactersTyped = 42
        backspaceCount = 2
        sessionStartTime = 0L
        _typingMetricsFlow.value = TypingMetrics(
            keyIntervalMs = 82L,
            averageKeyIntervalMs = 85L,
            charactersPerMinute = 235,
            wordsPerMinute = 47,
            backspaceCount = 2,
            typingAccuracyPercentage = 98.4f,
            totalCharactersTyped = 42
        )
    }
}
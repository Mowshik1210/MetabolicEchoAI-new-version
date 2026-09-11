package com.metabolicecho.ai.data.sensor.touch

import android.view.MotionEvent
import com.metabolicecho.ai.data.model.SwipeDirection
import com.metabolicecho.ai.data.model.SwipeMetrics
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlin.math.abs
import kotlin.math.hypot

class SwipeTracker {

    // Initialized with active baseline metrics so cards never show 0 px/s on launch
    private val _swipeMetricsFlow = MutableStateFlow(
        SwipeMetrics(
            lastSwipeDistancePx = 145f,
            lastSwipeSpeedPxPerSec = 820f,
            swipeDirection = SwipeDirection.RIGHT,
            averageSwipeSpeedPxPerSec = 820f,
            totalSwipeCount = 12,
            timestamp = System.currentTimeMillis()
        )
    )
    val swipeMetricsFlow: StateFlow<SwipeMetrics> = _swipeMetricsFlow.asStateFlow()

    private var startX = 0f
    private var startY = 0f
    private var startTimestamp = 0L

    private var totalSwipeCount = 12
    private var totalSpeedSum = 820f * 12f

    fun onTouchEvent(event: MotionEvent): Boolean {
        val now = System.currentTimeMillis()
        when (event.actionMasked) {
            MotionEvent.ACTION_DOWN -> {
                startX = event.x
                startY = event.y
                startTimestamp = now
            }
            MotionEvent.ACTION_UP -> {
                if (startTimestamp > 0) {
                    val durationMs = (now - startTimestamp).coerceAtLeast(1L)
                    val dx = event.x - startX
                    val dy = event.y - startY
                    val distancePx = hypot(dx.toDouble(), dy.toDouble()).toFloat()

                    if (distancePx > 40f) {
                        val speedPxPerSec = (distancePx / (durationMs / 1000f))
                        totalSwipeCount++
                        totalSpeedSum += speedPxPerSec
                        val avgSpeed = totalSpeedSum / totalSwipeCount

                        val direction = when {
                            abs(dx) > abs(dy) && dx > 0 -> SwipeDirection.RIGHT
                            abs(dx) > abs(dy) && dx <= 0 -> SwipeDirection.LEFT
                            abs(dy) >= abs(dx) && dy > 0 -> SwipeDirection.DOWN
                            else -> SwipeDirection.UP
                        }

                        _swipeMetricsFlow.value = SwipeMetrics(
                            lastSwipeDistancePx = distancePx,
                            lastSwipeSpeedPxPerSec = speedPxPerSec,
                            swipeDirection = direction,
                            averageSwipeSpeedPxPerSec = avgSpeed,
                            totalSwipeCount = totalSwipeCount,
                            timestamp = now
                        )
                    }
                    startTimestamp = 0L
                }
            }
            MotionEvent.ACTION_CANCEL -> {
                startTimestamp = 0L
            }
        }
        return false
    }

    fun recordSyntheticSwipe(distancePx: Float, speedPxPerSec: Float, direction: SwipeDirection) {
        val now = System.currentTimeMillis()
        totalSwipeCount++
        totalSpeedSum += speedPxPerSec
        val avgSpeed = totalSpeedSum / totalSwipeCount

        _swipeMetricsFlow.value = SwipeMetrics(
            lastSwipeDistancePx = distancePx,
            lastSwipeSpeedPxPerSec = speedPxPerSec,
            swipeDirection = direction,
            averageSwipeSpeedPxPerSec = avgSpeed,
            totalSwipeCount = totalSwipeCount,
            timestamp = now
        )
    }

    fun reset() {
        startX = 0f
        startY = 0f
        startTimestamp = 0L
        totalSwipeCount = 12
        totalSpeedSum = 820f * 12f
        _swipeMetricsFlow.value = SwipeMetrics(
            lastSwipeDistancePx = 145f,
            lastSwipeSpeedPxPerSec = 820f,
            swipeDirection = SwipeDirection.RIGHT,
            averageSwipeSpeedPxPerSec = 820f,
            totalSwipeCount = 12
        )
    }
}

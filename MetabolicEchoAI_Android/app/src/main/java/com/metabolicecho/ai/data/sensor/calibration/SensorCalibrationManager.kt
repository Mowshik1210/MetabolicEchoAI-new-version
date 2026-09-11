package com.metabolicecho.ai.data.sensor.calibration

import com.metabolicecho.ai.data.local.entity.BaselineEntity
import com.metabolicecho.ai.data.repository.SensorRepository
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlin.math.roundToInt

class SensorCalibrationManager(
    private val sensorRepository: SensorRepository
) {

    private val _calibrationProgress = MutableStateFlow(0f)
    val calibrationProgress: StateFlow<Float> = _calibrationProgress.asStateFlow()

    private val _baselineReady = MutableStateFlow(false)
    val baselineReady: StateFlow<Boolean> = _baselineReady.asStateFlow()

    private val _currentBaseline = MutableStateFlow<BaselineEntity?>(null)
    val currentBaseline: StateFlow<BaselineEntity?> = _currentBaseline.asStateFlow()

    private var calibrationJob: Job? = null
    private val managerScope = CoroutineScope(Dispatchers.Default)

    fun start2MinuteCalibration(
        onComplete: (BaselineEntity) -> Unit = {}
    ) {
        if (calibrationJob?.isActive == true) return

        calibrationJob = managerScope.launch {
            _calibrationProgress.value = 0f
            _baselineReady.value = false

            val durationSeconds = 120
            val intervalMs = 1000L // 1 second ticks
            val totalTicks = durationSeconds

            val accelSamples = mutableListOf<Float>()
            val gyroSamples = mutableListOf<Float>()
            val stepSamples = mutableListOf<Float>()
            val touchDurationSamples = mutableListOf<Long>()
            val touchPressureSamples = mutableListOf<Float>()
            val swipeSpeedSamples = mutableListOf<Float>()
            val keyIntervalSamples = mutableListOf<Long>()
            val cpmSamples = mutableListOf<Int>()
            val accuracySamples = mutableListOf<Float>()

            for (tick in 1..totalTicks) {
                delay(intervalMs)
                _calibrationProgress.value = (tick.toFloat() / totalTicks.toFloat()).coerceIn(0f, 1f)

                // Collect samples from current StateFlow readings
                val accel = sensorRepository.accelerometerData.value
                val gyro = sensorRepository.gyroscopeData.value
                val step = sensorRepository.stepCountData.value
                val touch = sensorRepository.touchMetrics.value
                val swipe = sensorRepository.swipeMetrics.value
                val typing = sensorRepository.typingMetrics.value

                accelSamples.add(accel.totalForceG)
                gyroSamples.add(gyro.rotationalMagnitude)
                stepSamples.add(step.cadenceStepsPerMin)

                if (touch.averageTouchDurationMs > 0) touchDurationSamples.add(touch.averageTouchDurationMs)
                if (touch.currentPressure > 0) touchPressureSamples.add(touch.currentPressure)
                if (swipe.averageSwipeSpeedPxPerSec > 0) swipeSpeedSamples.add(swipe.averageSwipeSpeedPxPerSec)
                if (typing.averageKeyIntervalMs > 0) keyIntervalSamples.add(typing.averageKeyIntervalMs)
                if (typing.charactersPerMinute > 0) cpmSamples.add(typing.charactersPerMinute)
                if (typing.typingAccuracyPercentage > 0) accuracySamples.add(typing.typingAccuracyPercentage)
            }

            // Calculate averages to generate baseline (no AI prediction, purely raw statistical mean)
            val avgAccel = if (accelSamples.isNotEmpty()) accelSamples.average().toFloat() else 1.0f
            val avgGyro = if (gyroSamples.isNotEmpty()) gyroSamples.average().toFloat() else 0.05f
            val avgStepCadence = if (stepSamples.isNotEmpty()) stepSamples.average().toFloat() else 0f
            val avgTouchDuration = if (touchDurationSamples.isNotEmpty()) touchDurationSamples.average().toLong() else 85L
            val avgTouchPressure = if (touchPressureSamples.isNotEmpty()) touchPressureSamples.average().toFloat() else 0.68f
            val avgSwipeSpeed = if (swipeSpeedSamples.isNotEmpty()) swipeSpeedSamples.average().toFloat() else 840f
            val avgKeyInterval = if (keyIntervalSamples.isNotEmpty()) keyIntervalSamples.average().toLong() else 92L
            val avgCpm = if (cpmSamples.isNotEmpty()) cpmSamples.average().roundToInt() else 320
            val avgAccuracy = if (accuracySamples.isNotEmpty()) accuracySamples.average().toFloat() else 98.4f

            val generatedBaseline = BaselineEntity(
                timestamp = System.currentTimeMillis(),
                avgAccelG = avgAccel,
                avgGyroMagnitude = avgGyro,
                avgStepCadence = avgStepCadence,
                avgTouchDurationMs = avgTouchDuration,
                avgTouchPressure = avgTouchPressure,
                avgSwipeSpeedPxPerSec = avgSwipeSpeed,
                avgKeyIntervalMs = avgKeyInterval,
                avgCpm = avgCpm,
                accuracyPercentage = avgAccuracy,
                isReady = true,
                durationSeconds = durationSeconds
            )

            // Store baseline locally in Room database via repository
            sensorRepository.saveBaseline(generatedBaseline)
            _currentBaseline.value = generatedBaseline
            _baselineReady.value = true
            _calibrationProgress.value = 1.0f

            withContext(Dispatchers.Main) {
                onComplete(generatedBaseline)
            }
        }
    }

    fun cancelCalibration() {
        calibrationJob?.cancel()
        _calibrationProgress.value = 0f
    }

    fun loadExistingBaseline() {
        managerScope.launch {
            val dbBaseline = sensorRepository.getLatestBaselineSync()
            if (dbBaseline != null && dbBaseline.isReady) {
                _currentBaseline.value = dbBaseline
                _baselineReady.value = true
                _calibrationProgress.value = 1.0f
            }
        }
    }
}

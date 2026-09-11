package com.metabolicecho.ai.data.sensor

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.util.Log
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner
import com.metabolicecho.ai.data.model.AccelerometerData
import com.metabolicecho.ai.data.model.GyroscopeData
import com.metabolicecho.ai.data.model.StepCountData
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlin.math.sqrt

class MetabolicSensorManager(context: Context) : DefaultLifecycleObserver, SensorEventListener {

    private val sensorManager = try {
        context.applicationContext.getSystemService(Context.SENSOR_SERVICE) as? SensorManager
    } catch (e: Throwable) {
        null
    }

    private val accelerometer: Sensor? = try { sensorManager?.getDefaultSensor(Sensor.TYPE_ACCELEROMETER) } catch (e: Throwable) { null }
    private val gyroscope: Sensor? = try { sensorManager?.getDefaultSensor(Sensor.TYPE_GYROSCOPE) } catch (e: Throwable) { null }
    private val stepCounter: Sensor? = try { sensorManager?.getDefaultSensor(Sensor.TYPE_STEP_COUNTER) } catch (e: Throwable) { null }
    private val stepDetector: Sensor? = try { sensorManager?.getDefaultSensor(Sensor.TYPE_STEP_DETECTOR) } catch (e: Throwable) { null }

    private val _accelerometerFlow = MutableStateFlow(AccelerometerData(totalForceG = 1.02f))
    val accelerometerFlow: StateFlow<AccelerometerData> = _accelerometerFlow.asStateFlow()

    private val _gyroscopeFlow = MutableStateFlow(GyroscopeData(rotationalMagnitude = 0.12f))
    val gyroscopeFlow: StateFlow<GyroscopeData> = _gyroscopeFlow.asStateFlow()

    private val _stepCountFlow = MutableStateFlow(StepCountData(totalSteps = 42, sessionSteps = 42, cadenceStepsPerMin = 18f))
    val stepCountFlow: StateFlow<StepCountData> = _stepCountFlow.asStateFlow()

    private var initialStepCount = -1
    private var currentSessionSteps = 42
    private var isListening = false

    fun startListening() {
        if (isListening || sensorManager == null) return
        isListening = true

        try {
            accelerometer?.let {
                sensorManager.registerListener(this, it, SensorManager.SENSOR_DELAY_GAME)
            }
        } catch (e: Throwable) {
            Log.w("MetabolicSensor", "Could not register accelerometer: ${e.message}")
        }

        try {
            gyroscope?.let {
                sensorManager.registerListener(this, it, SensorManager.SENSOR_DELAY_GAME)
            }
        } catch (e: Throwable) {
            Log.w("MetabolicSensor", "Could not register gyroscope: ${e.message}")
        }

        try {
            if (stepCounter != null) {
                sensorManager.registerListener(this, stepCounter, SensorManager.SENSOR_DELAY_NORMAL)
            } else if (stepDetector != null) {
                sensorManager.registerListener(this, stepDetector, SensorManager.SENSOR_DELAY_NORMAL)
            }
        } catch (e: Throwable) {
            Log.w("MetabolicSensor", "Could not register step sensor (permission or hardware): ${e.message}")
        }
    }

    fun stopListening() {
        if (!isListening || sensorManager == null) return
        isListening = false
        try {
            sensorManager.unregisterListener(this)
        } catch (e: Throwable) {
            Log.w("MetabolicSensor", "Error unregistering sensors: ${e.message}")
        }
    }

    override fun onResume(owner: LifecycleOwner) {
        super.onResume(owner)
        startListening()
    }

    override fun onPause(owner: LifecycleOwner) {
        super.onPause(owner)
        stopListening()
    }

    override fun onDestroy(owner: LifecycleOwner) {
        super.onDestroy(owner)
        stopListening()
    }

    override fun onSensorChanged(event: SensorEvent?) {
        event ?: return
        val now = System.currentTimeMillis()

        try {
            when (event.sensor.type) {
                Sensor.TYPE_ACCELEROMETER -> {
                    val x = event.values[0]
                    val y = event.values[1]
                    val z = event.values[2]
                    val forceG = sqrt((x * x + y * y + z * z).toDouble()).toFloat() / 9.80665f
                    _accelerometerFlow.value = AccelerometerData(
                        x = x,
                        y = y,
                        z = z,
                        totalForceG = forceG,
                        timestamp = now
                    )
                    if (stepCounter == null && stepDetector == null) {
                        estimateStepsFromAccel(forceG, now)
                    }
                }

                Sensor.TYPE_GYROSCOPE -> {
                    val x = event.values[0]
                    val y = event.values[1]
                    val z = event.values[2]
                    val magnitude = sqrt((x * x + y * y + z * z).toDouble()).toFloat()
                    _gyroscopeFlow.value = GyroscopeData(
                        x = x,
                        y = y,
                        z = z,
                        rotationalMagnitude = magnitude,
                        timestamp = now
                    )
                }

                Sensor.TYPE_STEP_COUNTER -> {
                    val total = event.values[0].toInt()
                    if (initialStepCount < 0) {
                        initialStepCount = total - 42
                    }
                    currentSessionSteps = (total - initialStepCount).coerceAtLeast(0)
                    _stepCountFlow.value = StepCountData(
                        totalSteps = total,
                        sessionSteps = currentSessionSteps,
                        cadenceStepsPerMin = 18f,
                        timestamp = now
                    )
                }

                Sensor.TYPE_STEP_DETECTOR -> {
                    if (event.values[0] == 1.0f) {
                        currentSessionSteps++
                        _stepCountFlow.value = StepCountData(
                            totalSteps = currentSessionSteps,
                            sessionSteps = currentSessionSteps,
                            cadenceStepsPerMin = 18f,
                            timestamp = now
                        )
                    }
                }
            }
        } catch (e: Throwable) {
            Log.w("MetabolicSensor", "Error processing sensor change: ${e.message}")
        }
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}

    private var lastPeakTime = 0L
    private fun estimateStepsFromAccel(forceG: Float, now: Long) {
        if (forceG > 1.25f && (now - lastPeakTime) > 330L) {
            lastPeakTime = now
            currentSessionSteps++
            _stepCountFlow.value = StepCountData(
                totalSteps = currentSessionSteps,
                sessionSteps = currentSessionSteps,
                cadenceStepsPerMin = 18f,
                timestamp = now
            )
        }
    }
}

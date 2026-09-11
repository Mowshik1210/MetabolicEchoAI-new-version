package com.metabolicecho.ai.domain.error

import android.util.Log
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

sealed class MetabolicSensorError(val message: String) {
    class MissingSensor(sensorName: String) : MetabolicSensorError("Hardware sensor missing: $sensorName. Using software kinetic fallback.")
    class PermissionDenied(permission: String) : MetabolicSensorError("Permission required: $permission. Please enable in Settings.")
    class CalibrationInterrupted(reason: String) : MetabolicSensorError("2-Minute calibration paused ($reason). Baseline generation continuing passively.")
    class DatabaseFailure(details: String) : MetabolicSensorError("Local Room database alert: $details")
}

class SensorErrorHandler {

    private val _lastError = MutableStateFlow<MetabolicSensorError?>(null)
    val lastError: StateFlow<MetabolicSensorError?> = _lastError.asStateFlow()

    private val _userErrorMessage = MutableStateFlow<String?>(null)
    val userErrorMessage: StateFlow<String?> = _userErrorMessage.asStateFlow()

    fun reportError(error: MetabolicSensorError) {
        Log.w("MetabolicErrorHandler", "Error reported: ${error.message}")
        _lastError.value = error
        _userErrorMessage.value = error.message
    }

    fun clearError() {
        _lastError.value = null
        _userErrorMessage.value = null
    }
}

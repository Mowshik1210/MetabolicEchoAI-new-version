package com.metabolicecho.ai.data.repository

import android.content.Context
import com.metabolicecho.ai.data.local.MetabolicEchoDatabase
import com.metabolicecho.ai.data.local.entity.BaselineEntity
import com.metabolicecho.ai.data.local.entity.SensorRecordEntity
import com.metabolicecho.ai.data.model.*
import com.metabolicecho.ai.data.sensor.MetabolicSensorManager
import com.metabolicecho.ai.data.sensor.touch.SwipeTracker
import com.metabolicecho.ai.data.sensor.touch.TouchTracker
import com.metabolicecho.ai.data.sensor.typing.TypingTracker
import kotlinx.coroutines.flow.StateFlow

interface SensorRepository {
    val accelerometerData: StateFlow<AccelerometerData>
    val gyroscopeData: StateFlow<GyroscopeData>
    val stepCountData: StateFlow<StepCountData>
    val touchMetrics: StateFlow<TouchMetrics>
    val swipeMetrics: StateFlow<SwipeMetrics>
    val typingMetrics: StateFlow<TypingMetrics>

    suspend fun saveSensorRecord(record: SensorRecordEntity)
    suspend fun saveBaseline(baseline: BaselineEntity)
    suspend fun getLatestBaselineSync(): BaselineEntity?
    suspend fun clearAllSensorRecords()
    fun getRecentRecords(type: String, limit: Int): kotlinx.coroutines.flow.Flow<List<SensorRecordEntity>>
}

class SensorRepositoryImpl(
    context: Context,
    private val sensorManager: MetabolicSensorManager,
    private val touchTracker: TouchTracker,
    private val swipeTracker: SwipeTracker,
    private val typingTracker: TypingTracker
) : SensorRepository {

    private val dao = MetabolicEchoDatabase.getDatabase(context).sensorDao()

    override val accelerometerData: StateFlow<AccelerometerData> = sensorManager.accelerometerFlow
    override val gyroscopeData: StateFlow<GyroscopeData> = sensorManager.gyroscopeFlow
    override val stepCountData: StateFlow<StepCountData> = sensorManager.stepCountFlow
    override val touchMetrics: StateFlow<TouchMetrics> = touchTracker.touchMetricsFlow
    override val swipeMetrics: StateFlow<SwipeMetrics> = swipeTracker.swipeMetricsFlow
    override val typingMetrics: StateFlow<TypingMetrics> = typingTracker.typingMetricsFlow

    override suspend fun saveSensorRecord(record: SensorRecordEntity) {
        dao.insertRecord(record)
    }

    override suspend fun saveBaseline(baseline: BaselineEntity) {
        dao.insertBaseline(baseline)
    }

    override suspend fun getLatestBaselineSync(): BaselineEntity? {
        return dao.getLatestBaselineSync()
    }

    override suspend fun clearAllSensorRecords() {
        dao.deleteAllRecords()
    }

    override fun getRecentRecords(type: String, limit: Int): kotlinx.coroutines.flow.Flow<List<SensorRecordEntity>> {
        return dao.getRecordsByType(type, limit)
    }
}

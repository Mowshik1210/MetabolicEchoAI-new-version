package com.metabolicecho.ai.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "sensor_baselines")
data class BaselineEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,

    @ColumnInfo(name = "timestamp")
    val timestamp: Long = System.currentTimeMillis(),

    @ColumnInfo(name = "avg_accel_g")
    val avgAccelG: Float = 1.0f,

    @ColumnInfo(name = "avg_gyro_magnitude")
    val avgGyroMagnitude: Float = 0f,

    @ColumnInfo(name = "avg_step_cadence")
    val avgStepCadence: Float = 0f,

    @ColumnInfo(name = "avg_touch_duration_ms")
    val avgTouchDurationMs: Long = 0L,

    @ColumnInfo(name = "avg_touch_pressure")
    val avgTouchPressure: Float = 1.0f,

    @ColumnInfo(name = "avg_swipe_speed")
    val avgSwipeSpeedPxPerSec: Float = 0f,

    @ColumnInfo(name = "avg_key_interval_ms")
    val avgKeyIntervalMs: Long = 0L,

    @ColumnInfo(name = "avg_cpm")
    val avgCpm: Int = 0,

    @ColumnInfo(name = "accuracy_percentage")
    val accuracyPercentage: Float = 100f,

    @ColumnInfo(name = "is_ready")
    val isReady: Boolean = true,

    @ColumnInfo(name = "duration_seconds")
    val durationSeconds: Int = 120
)

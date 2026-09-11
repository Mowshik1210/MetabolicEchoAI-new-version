package com.metabolicecho.ai.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "sensor_records")
data class SensorRecordEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,

    @ColumnInfo(name = "timestamp")
    val timestamp: Long = System.currentTimeMillis(),

    @ColumnInfo(name = "record_type")
    val recordType: String, // ACCEL, GYRO, STEP, TOUCH, SWIPE, TYPING

    // Accelerometer fields
    @ColumnInfo(name = "accel_x")
    val accelX: Float = 0f,
    @ColumnInfo(name = "accel_y")
    val accelY: Float = 0f,
    @ColumnInfo(name = "accel_z")
    val accelZ: Float = 0f,
    @ColumnInfo(name = "accel_force_g")
    val accelForceG: Float = 0f,

    // Gyroscope fields
    @ColumnInfo(name = "gyro_x")
    val gyroX: Float = 0f,
    @ColumnInfo(name = "gyro_y")
    val gyroY: Float = 0f,
    @ColumnInfo(name = "gyro_z")
    val gyroZ: Float = 0f,
    @ColumnInfo(name = "gyro_magnitude")
    val gyroMagnitude: Float = 0f,

    // Step Counter fields
    @ColumnInfo(name = "steps_session")
    val stepsSession: Int = 0,
    @ColumnInfo(name = "step_cadence")
    val stepCadence: Float = 0f,

    // Touch fields
    @ColumnInfo(name = "touch_duration_ms")
    val touchDurationMs: Long = 0L,
    @ColumnInfo(name = "touch_pressure")
    val touchPressure: Float = 0f,
    @ColumnInfo(name = "touch_size")
    val touchSize: Float = 0f,
    @ColumnInfo(name = "touch_count")
    val touchCount: Int = 0,

    // Swipe fields
    @ColumnInfo(name = "swipe_distance_px")
    val swipeDistancePx: Float = 0f,
    @ColumnInfo(name = "swipe_speed_px_per_sec")
    val swipeSpeedPxPerSec: Float = 0f,
    @ColumnInfo(name = "swipe_direction")
    val swipeDirection: String = "NONE",
    @ColumnInfo(name = "swipe_count")
    val swipeCount: Int = 0,

    // Typing fields
    @ColumnInfo(name = "key_interval_ms")
    val keyIntervalMs: Long = 0L,
    @ColumnInfo(name = "typing_cpm")
    val typingCpm: Int = 0,
    @ColumnInfo(name = "typing_wpm")
    val typingWpm: Int = 0,
    @ColumnInfo(name = "backspace_count")
    val backspaceCount: Int = 0,
    @ColumnInfo(name = "typing_accuracy")
    val typingAccuracy: Float = 100f
)

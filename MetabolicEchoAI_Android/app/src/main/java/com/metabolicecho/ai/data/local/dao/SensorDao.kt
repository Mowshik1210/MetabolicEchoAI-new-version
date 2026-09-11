package com.metabolicecho.ai.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.metabolicecho.ai.data.local.entity.BaselineEntity
import com.metabolicecho.ai.data.local.entity.SensorRecordEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SensorDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRecord(record: SensorRecordEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRecords(records: List<SensorRecordEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBaseline(baseline: BaselineEntity): Long

    @Query("SELECT * FROM sensor_baselines ORDER BY timestamp DESC LIMIT 1")
    fun getLatestBaseline(): Flow<BaselineEntity?>

    @Query("SELECT * FROM sensor_baselines ORDER BY timestamp DESC LIMIT 1")
    suspend fun getLatestBaselineSync(): BaselineEntity?

    @Query("SELECT * FROM sensor_records WHERE record_type = :type ORDER BY timestamp DESC LIMIT :limit")
    fun getRecordsByType(type: String, limit: Int = 100): Flow<List<SensorRecordEntity>>

    @Query("SELECT * FROM sensor_records WHERE timestamp BETWEEN :startTime AND :endTime ORDER BY timestamp ASC")
    fun getRecordsInTimeRange(startTime: Long, endTime: Long): Flow<List<SensorRecordEntity>>

    @Query("DELETE FROM sensor_records WHERE timestamp < :oldTimestamp")
    suspend fun deleteRecordsOlderThan(oldTimestamp: Long)

    @Query("DELETE FROM sensor_records")
    suspend fun deleteAllRecords()
}

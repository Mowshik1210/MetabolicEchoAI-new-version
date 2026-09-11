package com.metabolicecho.ai.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.metabolicecho.ai.data.local.dao.SensorDao
import com.metabolicecho.ai.data.local.entity.BaselineEntity
import com.metabolicecho.ai.data.local.entity.SensorRecordEntity

@Database(
    entities = [SensorRecordEntity::class, BaselineEntity::class],
    version = 1,
    exportSchema = false
)
abstract class MetabolicEchoDatabase : RoomDatabase() {

    abstract fun sensorDao(): SensorDao

    companion object {
        @Volatile
        private var INSTANCE: MetabolicEchoDatabase? = null

        fun getDatabase(context: Context): MetabolicEchoDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    MetabolicEchoDatabase::class.java,
                    "metabolic_echo_sensor_db"
                )
                    .allowMainThreadQueries()
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
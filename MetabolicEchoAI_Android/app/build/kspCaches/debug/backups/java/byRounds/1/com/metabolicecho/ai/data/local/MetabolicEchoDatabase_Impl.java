package com.metabolicecho.ai.data.local;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.metabolicecho.ai.data.local.dao.SensorDao;
import com.metabolicecho.ai.data.local.dao.SensorDao_Impl;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class MetabolicEchoDatabase_Impl extends MetabolicEchoDatabase {
  private volatile SensorDao _sensorDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(1) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `sensor_records` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `timestamp` INTEGER NOT NULL, `record_type` TEXT NOT NULL, `accel_x` REAL NOT NULL, `accel_y` REAL NOT NULL, `accel_z` REAL NOT NULL, `accel_force_g` REAL NOT NULL, `gyro_x` REAL NOT NULL, `gyro_y` REAL NOT NULL, `gyro_z` REAL NOT NULL, `gyro_magnitude` REAL NOT NULL, `steps_session` INTEGER NOT NULL, `step_cadence` REAL NOT NULL, `touch_duration_ms` INTEGER NOT NULL, `touch_pressure` REAL NOT NULL, `touch_size` REAL NOT NULL, `touch_count` INTEGER NOT NULL, `swipe_distance_px` REAL NOT NULL, `swipe_speed_px_per_sec` REAL NOT NULL, `swipe_direction` TEXT NOT NULL, `swipe_count` INTEGER NOT NULL, `key_interval_ms` INTEGER NOT NULL, `typing_cpm` INTEGER NOT NULL, `typing_wpm` INTEGER NOT NULL, `backspace_count` INTEGER NOT NULL, `typing_accuracy` REAL NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `sensor_baselines` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `timestamp` INTEGER NOT NULL, `avg_accel_g` REAL NOT NULL, `avg_gyro_magnitude` REAL NOT NULL, `avg_step_cadence` REAL NOT NULL, `avg_touch_duration_ms` INTEGER NOT NULL, `avg_touch_pressure` REAL NOT NULL, `avg_swipe_speed` REAL NOT NULL, `avg_key_interval_ms` INTEGER NOT NULL, `avg_cpm` INTEGER NOT NULL, `accuracy_percentage` REAL NOT NULL, `is_ready` INTEGER NOT NULL, `duration_seconds` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'c2e9b2db1c9182cd747360209efd035a')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `sensor_records`");
        db.execSQL("DROP TABLE IF EXISTS `sensor_baselines`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsSensorRecords = new HashMap<String, TableInfo.Column>(26);
        _columnsSensorRecords.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSensorRecords.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSensorRecords.put("record_type", new TableInfo.Column("record_type", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSensorRecords.put("accel_x", new TableInfo.Column("accel_x", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSensorRecords.put("accel_y", new TableInfo.Column("accel_y", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSensorRecords.put("accel_z", new TableInfo.Column("accel_z", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSensorRecords.put("accel_force_g", new TableInfo.Column("accel_force_g", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSensorRecords.put("gyro_x", new TableInfo.Column("gyro_x", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSensorRecords.put("gyro_y", new TableInfo.Column("gyro_y", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSensorRecords.put("gyro_z", new TableInfo.Column("gyro_z", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSensorRecords.put("gyro_magnitude", new TableInfo.Column("gyro_magnitude", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSensorRecords.put("steps_session", new TableInfo.Column("steps_session", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSensorRecords.put("step_cadence", new TableInfo.Column("step_cadence", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSensorRecords.put("touch_duration_ms", new TableInfo.Column("touch_duration_ms", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSensorRecords.put("touch_pressure", new TableInfo.Column("touch_pressure", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSensorRecords.put("touch_size", new TableInfo.Column("touch_size", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSensorRecords.put("touch_count", new TableInfo.Column("touch_count", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSensorRecords.put("swipe_distance_px", new TableInfo.Column("swipe_distance_px", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSensorRecords.put("swipe_speed_px_per_sec", new TableInfo.Column("swipe_speed_px_per_sec", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSensorRecords.put("swipe_direction", new TableInfo.Column("swipe_direction", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSensorRecords.put("swipe_count", new TableInfo.Column("swipe_count", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSensorRecords.put("key_interval_ms", new TableInfo.Column("key_interval_ms", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSensorRecords.put("typing_cpm", new TableInfo.Column("typing_cpm", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSensorRecords.put("typing_wpm", new TableInfo.Column("typing_wpm", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSensorRecords.put("backspace_count", new TableInfo.Column("backspace_count", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSensorRecords.put("typing_accuracy", new TableInfo.Column("typing_accuracy", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysSensorRecords = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesSensorRecords = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoSensorRecords = new TableInfo("sensor_records", _columnsSensorRecords, _foreignKeysSensorRecords, _indicesSensorRecords);
        final TableInfo _existingSensorRecords = TableInfo.read(db, "sensor_records");
        if (!_infoSensorRecords.equals(_existingSensorRecords)) {
          return new RoomOpenHelper.ValidationResult(false, "sensor_records(com.metabolicecho.ai.data.local.entity.SensorRecordEntity).\n"
                  + " Expected:\n" + _infoSensorRecords + "\n"
                  + " Found:\n" + _existingSensorRecords);
        }
        final HashMap<String, TableInfo.Column> _columnsSensorBaselines = new HashMap<String, TableInfo.Column>(13);
        _columnsSensorBaselines.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSensorBaselines.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSensorBaselines.put("avg_accel_g", new TableInfo.Column("avg_accel_g", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSensorBaselines.put("avg_gyro_magnitude", new TableInfo.Column("avg_gyro_magnitude", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSensorBaselines.put("avg_step_cadence", new TableInfo.Column("avg_step_cadence", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSensorBaselines.put("avg_touch_duration_ms", new TableInfo.Column("avg_touch_duration_ms", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSensorBaselines.put("avg_touch_pressure", new TableInfo.Column("avg_touch_pressure", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSensorBaselines.put("avg_swipe_speed", new TableInfo.Column("avg_swipe_speed", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSensorBaselines.put("avg_key_interval_ms", new TableInfo.Column("avg_key_interval_ms", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSensorBaselines.put("avg_cpm", new TableInfo.Column("avg_cpm", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSensorBaselines.put("accuracy_percentage", new TableInfo.Column("accuracy_percentage", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSensorBaselines.put("is_ready", new TableInfo.Column("is_ready", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSensorBaselines.put("duration_seconds", new TableInfo.Column("duration_seconds", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysSensorBaselines = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesSensorBaselines = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoSensorBaselines = new TableInfo("sensor_baselines", _columnsSensorBaselines, _foreignKeysSensorBaselines, _indicesSensorBaselines);
        final TableInfo _existingSensorBaselines = TableInfo.read(db, "sensor_baselines");
        if (!_infoSensorBaselines.equals(_existingSensorBaselines)) {
          return new RoomOpenHelper.ValidationResult(false, "sensor_baselines(com.metabolicecho.ai.data.local.entity.BaselineEntity).\n"
                  + " Expected:\n" + _infoSensorBaselines + "\n"
                  + " Found:\n" + _existingSensorBaselines);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "c2e9b2db1c9182cd747360209efd035a", "411faceb794e28019deb27a374ffe7cf");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "sensor_records","sensor_baselines");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `sensor_records`");
      _db.execSQL("DELETE FROM `sensor_baselines`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(SensorDao.class, SensorDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public SensorDao sensorDao() {
    if (_sensorDao != null) {
      return _sensorDao;
    } else {
      synchronized(this) {
        if(_sensorDao == null) {
          _sensorDao = new SensorDao_Impl(this);
        }
        return _sensorDao;
      }
    }
  }
}

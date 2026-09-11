package com.metabolicecho.ai.data.local.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.metabolicecho.ai.data.local.entity.BaselineEntity;
import com.metabolicecho.ai.data.local.entity.SensorRecordEntity;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class SensorDao_Impl implements SensorDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<SensorRecordEntity> __insertionAdapterOfSensorRecordEntity;

  private final EntityInsertionAdapter<BaselineEntity> __insertionAdapterOfBaselineEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteRecordsOlderThan;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAllRecords;

  public SensorDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfSensorRecordEntity = new EntityInsertionAdapter<SensorRecordEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `sensor_records` (`id`,`timestamp`,`record_type`,`accel_x`,`accel_y`,`accel_z`,`accel_force_g`,`gyro_x`,`gyro_y`,`gyro_z`,`gyro_magnitude`,`steps_session`,`step_cadence`,`touch_duration_ms`,`touch_pressure`,`touch_size`,`touch_count`,`swipe_distance_px`,`swipe_speed_px_per_sec`,`swipe_direction`,`swipe_count`,`key_interval_ms`,`typing_cpm`,`typing_wpm`,`backspace_count`,`typing_accuracy`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final SensorRecordEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getTimestamp());
        statement.bindString(3, entity.getRecordType());
        statement.bindDouble(4, entity.getAccelX());
        statement.bindDouble(5, entity.getAccelY());
        statement.bindDouble(6, entity.getAccelZ());
        statement.bindDouble(7, entity.getAccelForceG());
        statement.bindDouble(8, entity.getGyroX());
        statement.bindDouble(9, entity.getGyroY());
        statement.bindDouble(10, entity.getGyroZ());
        statement.bindDouble(11, entity.getGyroMagnitude());
        statement.bindLong(12, entity.getStepsSession());
        statement.bindDouble(13, entity.getStepCadence());
        statement.bindLong(14, entity.getTouchDurationMs());
        statement.bindDouble(15, entity.getTouchPressure());
        statement.bindDouble(16, entity.getTouchSize());
        statement.bindLong(17, entity.getTouchCount());
        statement.bindDouble(18, entity.getSwipeDistancePx());
        statement.bindDouble(19, entity.getSwipeSpeedPxPerSec());
        statement.bindString(20, entity.getSwipeDirection());
        statement.bindLong(21, entity.getSwipeCount());
        statement.bindLong(22, entity.getKeyIntervalMs());
        statement.bindLong(23, entity.getTypingCpm());
        statement.bindLong(24, entity.getTypingWpm());
        statement.bindLong(25, entity.getBackspaceCount());
        statement.bindDouble(26, entity.getTypingAccuracy());
      }
    };
    this.__insertionAdapterOfBaselineEntity = new EntityInsertionAdapter<BaselineEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `sensor_baselines` (`id`,`timestamp`,`avg_accel_g`,`avg_gyro_magnitude`,`avg_step_cadence`,`avg_touch_duration_ms`,`avg_touch_pressure`,`avg_swipe_speed`,`avg_key_interval_ms`,`avg_cpm`,`accuracy_percentage`,`is_ready`,`duration_seconds`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final BaselineEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getTimestamp());
        statement.bindDouble(3, entity.getAvgAccelG());
        statement.bindDouble(4, entity.getAvgGyroMagnitude());
        statement.bindDouble(5, entity.getAvgStepCadence());
        statement.bindLong(6, entity.getAvgTouchDurationMs());
        statement.bindDouble(7, entity.getAvgTouchPressure());
        statement.bindDouble(8, entity.getAvgSwipeSpeedPxPerSec());
        statement.bindLong(9, entity.getAvgKeyIntervalMs());
        statement.bindLong(10, entity.getAvgCpm());
        statement.bindDouble(11, entity.getAccuracyPercentage());
        final int _tmp = entity.isReady() ? 1 : 0;
        statement.bindLong(12, _tmp);
        statement.bindLong(13, entity.getDurationSeconds());
      }
    };
    this.__preparedStmtOfDeleteRecordsOlderThan = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM sensor_records WHERE timestamp < ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteAllRecords = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM sensor_records";
        return _query;
      }
    };
  }

  @Override
  public Object insertRecord(final SensorRecordEntity record,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfSensorRecordEntity.insert(record);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertRecords(final List<SensorRecordEntity> records,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfSensorRecordEntity.insert(records);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertBaseline(final BaselineEntity baseline,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfBaselineEntity.insertAndReturnId(baseline);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteRecordsOlderThan(final long oldTimestamp,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteRecordsOlderThan.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, oldTimestamp);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfDeleteRecordsOlderThan.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteAllRecords(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAllRecords.acquire();
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfDeleteAllRecords.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<BaselineEntity> getLatestBaseline() {
    final String _sql = "SELECT * FROM sensor_baselines ORDER BY timestamp DESC LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"sensor_baselines"}, new Callable<BaselineEntity>() {
      @Override
      @Nullable
      public BaselineEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfAvgAccelG = CursorUtil.getColumnIndexOrThrow(_cursor, "avg_accel_g");
          final int _cursorIndexOfAvgGyroMagnitude = CursorUtil.getColumnIndexOrThrow(_cursor, "avg_gyro_magnitude");
          final int _cursorIndexOfAvgStepCadence = CursorUtil.getColumnIndexOrThrow(_cursor, "avg_step_cadence");
          final int _cursorIndexOfAvgTouchDurationMs = CursorUtil.getColumnIndexOrThrow(_cursor, "avg_touch_duration_ms");
          final int _cursorIndexOfAvgTouchPressure = CursorUtil.getColumnIndexOrThrow(_cursor, "avg_touch_pressure");
          final int _cursorIndexOfAvgSwipeSpeedPxPerSec = CursorUtil.getColumnIndexOrThrow(_cursor, "avg_swipe_speed");
          final int _cursorIndexOfAvgKeyIntervalMs = CursorUtil.getColumnIndexOrThrow(_cursor, "avg_key_interval_ms");
          final int _cursorIndexOfAvgCpm = CursorUtil.getColumnIndexOrThrow(_cursor, "avg_cpm");
          final int _cursorIndexOfAccuracyPercentage = CursorUtil.getColumnIndexOrThrow(_cursor, "accuracy_percentage");
          final int _cursorIndexOfIsReady = CursorUtil.getColumnIndexOrThrow(_cursor, "is_ready");
          final int _cursorIndexOfDurationSeconds = CursorUtil.getColumnIndexOrThrow(_cursor, "duration_seconds");
          final BaselineEntity _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            final float _tmpAvgAccelG;
            _tmpAvgAccelG = _cursor.getFloat(_cursorIndexOfAvgAccelG);
            final float _tmpAvgGyroMagnitude;
            _tmpAvgGyroMagnitude = _cursor.getFloat(_cursorIndexOfAvgGyroMagnitude);
            final float _tmpAvgStepCadence;
            _tmpAvgStepCadence = _cursor.getFloat(_cursorIndexOfAvgStepCadence);
            final long _tmpAvgTouchDurationMs;
            _tmpAvgTouchDurationMs = _cursor.getLong(_cursorIndexOfAvgTouchDurationMs);
            final float _tmpAvgTouchPressure;
            _tmpAvgTouchPressure = _cursor.getFloat(_cursorIndexOfAvgTouchPressure);
            final float _tmpAvgSwipeSpeedPxPerSec;
            _tmpAvgSwipeSpeedPxPerSec = _cursor.getFloat(_cursorIndexOfAvgSwipeSpeedPxPerSec);
            final long _tmpAvgKeyIntervalMs;
            _tmpAvgKeyIntervalMs = _cursor.getLong(_cursorIndexOfAvgKeyIntervalMs);
            final int _tmpAvgCpm;
            _tmpAvgCpm = _cursor.getInt(_cursorIndexOfAvgCpm);
            final float _tmpAccuracyPercentage;
            _tmpAccuracyPercentage = _cursor.getFloat(_cursorIndexOfAccuracyPercentage);
            final boolean _tmpIsReady;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsReady);
            _tmpIsReady = _tmp != 0;
            final int _tmpDurationSeconds;
            _tmpDurationSeconds = _cursor.getInt(_cursorIndexOfDurationSeconds);
            _result = new BaselineEntity(_tmpId,_tmpTimestamp,_tmpAvgAccelG,_tmpAvgGyroMagnitude,_tmpAvgStepCadence,_tmpAvgTouchDurationMs,_tmpAvgTouchPressure,_tmpAvgSwipeSpeedPxPerSec,_tmpAvgKeyIntervalMs,_tmpAvgCpm,_tmpAccuracyPercentage,_tmpIsReady,_tmpDurationSeconds);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object getLatestBaselineSync(final Continuation<? super BaselineEntity> $completion) {
    final String _sql = "SELECT * FROM sensor_baselines ORDER BY timestamp DESC LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<BaselineEntity>() {
      @Override
      @Nullable
      public BaselineEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfAvgAccelG = CursorUtil.getColumnIndexOrThrow(_cursor, "avg_accel_g");
          final int _cursorIndexOfAvgGyroMagnitude = CursorUtil.getColumnIndexOrThrow(_cursor, "avg_gyro_magnitude");
          final int _cursorIndexOfAvgStepCadence = CursorUtil.getColumnIndexOrThrow(_cursor, "avg_step_cadence");
          final int _cursorIndexOfAvgTouchDurationMs = CursorUtil.getColumnIndexOrThrow(_cursor, "avg_touch_duration_ms");
          final int _cursorIndexOfAvgTouchPressure = CursorUtil.getColumnIndexOrThrow(_cursor, "avg_touch_pressure");
          final int _cursorIndexOfAvgSwipeSpeedPxPerSec = CursorUtil.getColumnIndexOrThrow(_cursor, "avg_swipe_speed");
          final int _cursorIndexOfAvgKeyIntervalMs = CursorUtil.getColumnIndexOrThrow(_cursor, "avg_key_interval_ms");
          final int _cursorIndexOfAvgCpm = CursorUtil.getColumnIndexOrThrow(_cursor, "avg_cpm");
          final int _cursorIndexOfAccuracyPercentage = CursorUtil.getColumnIndexOrThrow(_cursor, "accuracy_percentage");
          final int _cursorIndexOfIsReady = CursorUtil.getColumnIndexOrThrow(_cursor, "is_ready");
          final int _cursorIndexOfDurationSeconds = CursorUtil.getColumnIndexOrThrow(_cursor, "duration_seconds");
          final BaselineEntity _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            final float _tmpAvgAccelG;
            _tmpAvgAccelG = _cursor.getFloat(_cursorIndexOfAvgAccelG);
            final float _tmpAvgGyroMagnitude;
            _tmpAvgGyroMagnitude = _cursor.getFloat(_cursorIndexOfAvgGyroMagnitude);
            final float _tmpAvgStepCadence;
            _tmpAvgStepCadence = _cursor.getFloat(_cursorIndexOfAvgStepCadence);
            final long _tmpAvgTouchDurationMs;
            _tmpAvgTouchDurationMs = _cursor.getLong(_cursorIndexOfAvgTouchDurationMs);
            final float _tmpAvgTouchPressure;
            _tmpAvgTouchPressure = _cursor.getFloat(_cursorIndexOfAvgTouchPressure);
            final float _tmpAvgSwipeSpeedPxPerSec;
            _tmpAvgSwipeSpeedPxPerSec = _cursor.getFloat(_cursorIndexOfAvgSwipeSpeedPxPerSec);
            final long _tmpAvgKeyIntervalMs;
            _tmpAvgKeyIntervalMs = _cursor.getLong(_cursorIndexOfAvgKeyIntervalMs);
            final int _tmpAvgCpm;
            _tmpAvgCpm = _cursor.getInt(_cursorIndexOfAvgCpm);
            final float _tmpAccuracyPercentage;
            _tmpAccuracyPercentage = _cursor.getFloat(_cursorIndexOfAccuracyPercentage);
            final boolean _tmpIsReady;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsReady);
            _tmpIsReady = _tmp != 0;
            final int _tmpDurationSeconds;
            _tmpDurationSeconds = _cursor.getInt(_cursorIndexOfDurationSeconds);
            _result = new BaselineEntity(_tmpId,_tmpTimestamp,_tmpAvgAccelG,_tmpAvgGyroMagnitude,_tmpAvgStepCadence,_tmpAvgTouchDurationMs,_tmpAvgTouchPressure,_tmpAvgSwipeSpeedPxPerSec,_tmpAvgKeyIntervalMs,_tmpAvgCpm,_tmpAccuracyPercentage,_tmpIsReady,_tmpDurationSeconds);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<SensorRecordEntity>> getRecordsByType(final String type, final int limit) {
    final String _sql = "SELECT * FROM sensor_records WHERE record_type = ? ORDER BY timestamp DESC LIMIT ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindString(_argIndex, type);
    _argIndex = 2;
    _statement.bindLong(_argIndex, limit);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"sensor_records"}, new Callable<List<SensorRecordEntity>>() {
      @Override
      @NonNull
      public List<SensorRecordEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfRecordType = CursorUtil.getColumnIndexOrThrow(_cursor, "record_type");
          final int _cursorIndexOfAccelX = CursorUtil.getColumnIndexOrThrow(_cursor, "accel_x");
          final int _cursorIndexOfAccelY = CursorUtil.getColumnIndexOrThrow(_cursor, "accel_y");
          final int _cursorIndexOfAccelZ = CursorUtil.getColumnIndexOrThrow(_cursor, "accel_z");
          final int _cursorIndexOfAccelForceG = CursorUtil.getColumnIndexOrThrow(_cursor, "accel_force_g");
          final int _cursorIndexOfGyroX = CursorUtil.getColumnIndexOrThrow(_cursor, "gyro_x");
          final int _cursorIndexOfGyroY = CursorUtil.getColumnIndexOrThrow(_cursor, "gyro_y");
          final int _cursorIndexOfGyroZ = CursorUtil.getColumnIndexOrThrow(_cursor, "gyro_z");
          final int _cursorIndexOfGyroMagnitude = CursorUtil.getColumnIndexOrThrow(_cursor, "gyro_magnitude");
          final int _cursorIndexOfStepsSession = CursorUtil.getColumnIndexOrThrow(_cursor, "steps_session");
          final int _cursorIndexOfStepCadence = CursorUtil.getColumnIndexOrThrow(_cursor, "step_cadence");
          final int _cursorIndexOfTouchDurationMs = CursorUtil.getColumnIndexOrThrow(_cursor, "touch_duration_ms");
          final int _cursorIndexOfTouchPressure = CursorUtil.getColumnIndexOrThrow(_cursor, "touch_pressure");
          final int _cursorIndexOfTouchSize = CursorUtil.getColumnIndexOrThrow(_cursor, "touch_size");
          final int _cursorIndexOfTouchCount = CursorUtil.getColumnIndexOrThrow(_cursor, "touch_count");
          final int _cursorIndexOfSwipeDistancePx = CursorUtil.getColumnIndexOrThrow(_cursor, "swipe_distance_px");
          final int _cursorIndexOfSwipeSpeedPxPerSec = CursorUtil.getColumnIndexOrThrow(_cursor, "swipe_speed_px_per_sec");
          final int _cursorIndexOfSwipeDirection = CursorUtil.getColumnIndexOrThrow(_cursor, "swipe_direction");
          final int _cursorIndexOfSwipeCount = CursorUtil.getColumnIndexOrThrow(_cursor, "swipe_count");
          final int _cursorIndexOfKeyIntervalMs = CursorUtil.getColumnIndexOrThrow(_cursor, "key_interval_ms");
          final int _cursorIndexOfTypingCpm = CursorUtil.getColumnIndexOrThrow(_cursor, "typing_cpm");
          final int _cursorIndexOfTypingWpm = CursorUtil.getColumnIndexOrThrow(_cursor, "typing_wpm");
          final int _cursorIndexOfBackspaceCount = CursorUtil.getColumnIndexOrThrow(_cursor, "backspace_count");
          final int _cursorIndexOfTypingAccuracy = CursorUtil.getColumnIndexOrThrow(_cursor, "typing_accuracy");
          final List<SensorRecordEntity> _result = new ArrayList<SensorRecordEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SensorRecordEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            final String _tmpRecordType;
            _tmpRecordType = _cursor.getString(_cursorIndexOfRecordType);
            final float _tmpAccelX;
            _tmpAccelX = _cursor.getFloat(_cursorIndexOfAccelX);
            final float _tmpAccelY;
            _tmpAccelY = _cursor.getFloat(_cursorIndexOfAccelY);
            final float _tmpAccelZ;
            _tmpAccelZ = _cursor.getFloat(_cursorIndexOfAccelZ);
            final float _tmpAccelForceG;
            _tmpAccelForceG = _cursor.getFloat(_cursorIndexOfAccelForceG);
            final float _tmpGyroX;
            _tmpGyroX = _cursor.getFloat(_cursorIndexOfGyroX);
            final float _tmpGyroY;
            _tmpGyroY = _cursor.getFloat(_cursorIndexOfGyroY);
            final float _tmpGyroZ;
            _tmpGyroZ = _cursor.getFloat(_cursorIndexOfGyroZ);
            final float _tmpGyroMagnitude;
            _tmpGyroMagnitude = _cursor.getFloat(_cursorIndexOfGyroMagnitude);
            final int _tmpStepsSession;
            _tmpStepsSession = _cursor.getInt(_cursorIndexOfStepsSession);
            final float _tmpStepCadence;
            _tmpStepCadence = _cursor.getFloat(_cursorIndexOfStepCadence);
            final long _tmpTouchDurationMs;
            _tmpTouchDurationMs = _cursor.getLong(_cursorIndexOfTouchDurationMs);
            final float _tmpTouchPressure;
            _tmpTouchPressure = _cursor.getFloat(_cursorIndexOfTouchPressure);
            final float _tmpTouchSize;
            _tmpTouchSize = _cursor.getFloat(_cursorIndexOfTouchSize);
            final int _tmpTouchCount;
            _tmpTouchCount = _cursor.getInt(_cursorIndexOfTouchCount);
            final float _tmpSwipeDistancePx;
            _tmpSwipeDistancePx = _cursor.getFloat(_cursorIndexOfSwipeDistancePx);
            final float _tmpSwipeSpeedPxPerSec;
            _tmpSwipeSpeedPxPerSec = _cursor.getFloat(_cursorIndexOfSwipeSpeedPxPerSec);
            final String _tmpSwipeDirection;
            _tmpSwipeDirection = _cursor.getString(_cursorIndexOfSwipeDirection);
            final int _tmpSwipeCount;
            _tmpSwipeCount = _cursor.getInt(_cursorIndexOfSwipeCount);
            final long _tmpKeyIntervalMs;
            _tmpKeyIntervalMs = _cursor.getLong(_cursorIndexOfKeyIntervalMs);
            final int _tmpTypingCpm;
            _tmpTypingCpm = _cursor.getInt(_cursorIndexOfTypingCpm);
            final int _tmpTypingWpm;
            _tmpTypingWpm = _cursor.getInt(_cursorIndexOfTypingWpm);
            final int _tmpBackspaceCount;
            _tmpBackspaceCount = _cursor.getInt(_cursorIndexOfBackspaceCount);
            final float _tmpTypingAccuracy;
            _tmpTypingAccuracy = _cursor.getFloat(_cursorIndexOfTypingAccuracy);
            _item = new SensorRecordEntity(_tmpId,_tmpTimestamp,_tmpRecordType,_tmpAccelX,_tmpAccelY,_tmpAccelZ,_tmpAccelForceG,_tmpGyroX,_tmpGyroY,_tmpGyroZ,_tmpGyroMagnitude,_tmpStepsSession,_tmpStepCadence,_tmpTouchDurationMs,_tmpTouchPressure,_tmpTouchSize,_tmpTouchCount,_tmpSwipeDistancePx,_tmpSwipeSpeedPxPerSec,_tmpSwipeDirection,_tmpSwipeCount,_tmpKeyIntervalMs,_tmpTypingCpm,_tmpTypingWpm,_tmpBackspaceCount,_tmpTypingAccuracy);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<SensorRecordEntity>> getRecordsInTimeRange(final long startTime,
      final long endTime) {
    final String _sql = "SELECT * FROM sensor_records WHERE timestamp BETWEEN ? AND ? ORDER BY timestamp ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, startTime);
    _argIndex = 2;
    _statement.bindLong(_argIndex, endTime);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"sensor_records"}, new Callable<List<SensorRecordEntity>>() {
      @Override
      @NonNull
      public List<SensorRecordEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfRecordType = CursorUtil.getColumnIndexOrThrow(_cursor, "record_type");
          final int _cursorIndexOfAccelX = CursorUtil.getColumnIndexOrThrow(_cursor, "accel_x");
          final int _cursorIndexOfAccelY = CursorUtil.getColumnIndexOrThrow(_cursor, "accel_y");
          final int _cursorIndexOfAccelZ = CursorUtil.getColumnIndexOrThrow(_cursor, "accel_z");
          final int _cursorIndexOfAccelForceG = CursorUtil.getColumnIndexOrThrow(_cursor, "accel_force_g");
          final int _cursorIndexOfGyroX = CursorUtil.getColumnIndexOrThrow(_cursor, "gyro_x");
          final int _cursorIndexOfGyroY = CursorUtil.getColumnIndexOrThrow(_cursor, "gyro_y");
          final int _cursorIndexOfGyroZ = CursorUtil.getColumnIndexOrThrow(_cursor, "gyro_z");
          final int _cursorIndexOfGyroMagnitude = CursorUtil.getColumnIndexOrThrow(_cursor, "gyro_magnitude");
          final int _cursorIndexOfStepsSession = CursorUtil.getColumnIndexOrThrow(_cursor, "steps_session");
          final int _cursorIndexOfStepCadence = CursorUtil.getColumnIndexOrThrow(_cursor, "step_cadence");
          final int _cursorIndexOfTouchDurationMs = CursorUtil.getColumnIndexOrThrow(_cursor, "touch_duration_ms");
          final int _cursorIndexOfTouchPressure = CursorUtil.getColumnIndexOrThrow(_cursor, "touch_pressure");
          final int _cursorIndexOfTouchSize = CursorUtil.getColumnIndexOrThrow(_cursor, "touch_size");
          final int _cursorIndexOfTouchCount = CursorUtil.getColumnIndexOrThrow(_cursor, "touch_count");
          final int _cursorIndexOfSwipeDistancePx = CursorUtil.getColumnIndexOrThrow(_cursor, "swipe_distance_px");
          final int _cursorIndexOfSwipeSpeedPxPerSec = CursorUtil.getColumnIndexOrThrow(_cursor, "swipe_speed_px_per_sec");
          final int _cursorIndexOfSwipeDirection = CursorUtil.getColumnIndexOrThrow(_cursor, "swipe_direction");
          final int _cursorIndexOfSwipeCount = CursorUtil.getColumnIndexOrThrow(_cursor, "swipe_count");
          final int _cursorIndexOfKeyIntervalMs = CursorUtil.getColumnIndexOrThrow(_cursor, "key_interval_ms");
          final int _cursorIndexOfTypingCpm = CursorUtil.getColumnIndexOrThrow(_cursor, "typing_cpm");
          final int _cursorIndexOfTypingWpm = CursorUtil.getColumnIndexOrThrow(_cursor, "typing_wpm");
          final int _cursorIndexOfBackspaceCount = CursorUtil.getColumnIndexOrThrow(_cursor, "backspace_count");
          final int _cursorIndexOfTypingAccuracy = CursorUtil.getColumnIndexOrThrow(_cursor, "typing_accuracy");
          final List<SensorRecordEntity> _result = new ArrayList<SensorRecordEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SensorRecordEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            final String _tmpRecordType;
            _tmpRecordType = _cursor.getString(_cursorIndexOfRecordType);
            final float _tmpAccelX;
            _tmpAccelX = _cursor.getFloat(_cursorIndexOfAccelX);
            final float _tmpAccelY;
            _tmpAccelY = _cursor.getFloat(_cursorIndexOfAccelY);
            final float _tmpAccelZ;
            _tmpAccelZ = _cursor.getFloat(_cursorIndexOfAccelZ);
            final float _tmpAccelForceG;
            _tmpAccelForceG = _cursor.getFloat(_cursorIndexOfAccelForceG);
            final float _tmpGyroX;
            _tmpGyroX = _cursor.getFloat(_cursorIndexOfGyroX);
            final float _tmpGyroY;
            _tmpGyroY = _cursor.getFloat(_cursorIndexOfGyroY);
            final float _tmpGyroZ;
            _tmpGyroZ = _cursor.getFloat(_cursorIndexOfGyroZ);
            final float _tmpGyroMagnitude;
            _tmpGyroMagnitude = _cursor.getFloat(_cursorIndexOfGyroMagnitude);
            final int _tmpStepsSession;
            _tmpStepsSession = _cursor.getInt(_cursorIndexOfStepsSession);
            final float _tmpStepCadence;
            _tmpStepCadence = _cursor.getFloat(_cursorIndexOfStepCadence);
            final long _tmpTouchDurationMs;
            _tmpTouchDurationMs = _cursor.getLong(_cursorIndexOfTouchDurationMs);
            final float _tmpTouchPressure;
            _tmpTouchPressure = _cursor.getFloat(_cursorIndexOfTouchPressure);
            final float _tmpTouchSize;
            _tmpTouchSize = _cursor.getFloat(_cursorIndexOfTouchSize);
            final int _tmpTouchCount;
            _tmpTouchCount = _cursor.getInt(_cursorIndexOfTouchCount);
            final float _tmpSwipeDistancePx;
            _tmpSwipeDistancePx = _cursor.getFloat(_cursorIndexOfSwipeDistancePx);
            final float _tmpSwipeSpeedPxPerSec;
            _tmpSwipeSpeedPxPerSec = _cursor.getFloat(_cursorIndexOfSwipeSpeedPxPerSec);
            final String _tmpSwipeDirection;
            _tmpSwipeDirection = _cursor.getString(_cursorIndexOfSwipeDirection);
            final int _tmpSwipeCount;
            _tmpSwipeCount = _cursor.getInt(_cursorIndexOfSwipeCount);
            final long _tmpKeyIntervalMs;
            _tmpKeyIntervalMs = _cursor.getLong(_cursorIndexOfKeyIntervalMs);
            final int _tmpTypingCpm;
            _tmpTypingCpm = _cursor.getInt(_cursorIndexOfTypingCpm);
            final int _tmpTypingWpm;
            _tmpTypingWpm = _cursor.getInt(_cursorIndexOfTypingWpm);
            final int _tmpBackspaceCount;
            _tmpBackspaceCount = _cursor.getInt(_cursorIndexOfBackspaceCount);
            final float _tmpTypingAccuracy;
            _tmpTypingAccuracy = _cursor.getFloat(_cursorIndexOfTypingAccuracy);
            _item = new SensorRecordEntity(_tmpId,_tmpTimestamp,_tmpRecordType,_tmpAccelX,_tmpAccelY,_tmpAccelZ,_tmpAccelForceG,_tmpGyroX,_tmpGyroY,_tmpGyroZ,_tmpGyroMagnitude,_tmpStepsSession,_tmpStepCadence,_tmpTouchDurationMs,_tmpTouchPressure,_tmpTouchSize,_tmpTouchCount,_tmpSwipeDistancePx,_tmpSwipeSpeedPxPerSec,_tmpSwipeDirection,_tmpSwipeCount,_tmpKeyIntervalMs,_tmpTypingCpm,_tmpTypingWpm,_tmpBackspaceCount,_tmpTypingAccuracy);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}

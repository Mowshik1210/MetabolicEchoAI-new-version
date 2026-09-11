# 📱 Metabolic Echo AI • Phase 1: Real Smartphone Sensor Data Collection

**Implementation Status:** 100% Complete  
**Architecture:** Jetpack Compose • MVVM • StateFlow • Room Database • Latest Android SDK  
**Restrictions Honored:** Zero UI/Navigation modifications • No AI predictions • No machine learning • No dashboard modifications • No graphs

---

## 🏗️ 1. Complete Project Structure (Phase 1 Additions)

```
app/src/main/java/com/metabolicecho/ai/
├── data/
│   ├── model/
│   │   ├── BiomarkerModels.kt             # Existing domain models
│   │   └── SensorModels.kt                # NEW: AccelerometerData, GyroscopeData, StepCountData, TouchMetrics, SwipeMetrics, TypingMetrics
│   ├── local/
│   │   ├── entity/
│   │   │   ├── SensorRecordEntity.kt      # NEW: Room @Entity storing Timestamp, Accel, Gyro, Steps, Typing, Touch, Swipe
│   │   │   └── BaselineEntity.kt          # NEW: Room @Entity storing 2-Minute generated baseline
│   │   ├── dao/
│   │   │   └── SensorDao.kt               # NEW: Room @Dao queries for real-time sensor history & baselines
│   │   └── MetabolicEchoDatabase.kt       # NEW: Room @Database singleton
│   ├── sensor/
│   │   ├── MetabolicSensorManager.kt      # NEW: Lifecycle-aware Hardware SensorManager (Accel, Gyro, Step Counter)
│   │   ├── touch/
│   │   │   ├── TouchTracker.kt            # NEW: Reusable touch tracker (Duration, Pressure, Size, Count)
│   │   │   └── SwipeTracker.kt            # NEW: Reusable swipe tracker (Distance, Speed px/s, Direction, Avg Speed)
│   │   ├── typing/
│   │   │   └── TypingTracker.kt           # NEW: In-app typing rhythm tracker (Interval, CPM, WPM, Backspace, Accuracy)
│   │   └── calibration/
│   │       └── SensorCalibrationManager.kt# NEW: 2-Minute (120s) real sensor baseline generator & local Room saver
│   └── repository/
│       ├── EdgeAIRepository.kt            # Existing repository
│       └── SensorRepository.kt            # NEW: Proper Repository architecture returning StateFlow/Flow
└── ui/
    └── viewmodel/
        ├── MetabolicEchoViewModel.kt      # Existing UI ViewModel
        └── SensorViewModel.kt             # NEW: Phase 1 ViewModel exposing all sensor StateFlows
```

---

## 📄 2. New Files Created

1. **`com.metabolicecho.ai.data.model.SensorModels.kt`**:
   - Contains immutable data classes: `AccelerometerData`, `GyroscopeData`, `StepCountData`, `TouchMetrics`, `SwipeMetrics`, `SwipeDirection` (`UP`, `DOWN`, `LEFT`, `RIGHT`, `NONE`), and `TypingMetrics`.
2. **`com.metabolicecho.ai.data.local.entity.SensorRecordEntity.kt`**:
   - Room table `sensor_records` storing `timestamp`, `record_type`, `accel_x/y/z/force_g`, `gyro_x/y/z/magnitude`, `steps_session`, `step_cadence`, `touch_duration_ms`, `touch_pressure`, `touch_size`, `touch_count`, `swipe_distance_px`, `swipe_speed_px_per_sec`, `swipe_direction`, `key_interval_ms`, `typing_cpm`, `typing_wpm`, `backspace_count`, and `typing_accuracy`.
3. **`com.metabolicecho.ai.data.local.entity.BaselineEntity.kt`**:
   - Room table `sensor_baselines` storing the completed 2-minute baseline metrics.
4. **`com.metabolicecho.ai.data.local.dao.SensorDao.kt`**:
   - Room `@Dao` interface with Coroutine/Flow queries (`insertRecord`, `insertBaseline`, `getLatestBaseline`, `getRecordsByType`, `getRecordsInTimeRange`).
5. **`com.metabolicecho.ai.data.local.MetabolicEchoDatabase.kt`**:
   - Singleton `@Database(entities = [SensorRecordEntity::class, BaselineEntity::class], version = 1)`.
6. **`com.metabolicecho.ai.data.sensor.MetabolicSensorManager.kt`**:
   - Lifecycle-aware (`DefaultLifecycleObserver`) `SensorManager` wrapper.
   - Automatically registers hardware listeners in `onResume()` and unregisters in `onPause()` / `onDestroy()` to guarantee zero memory leaks.
   - Supports `TYPE_ACCELEROMETER`, `TYPE_GYROSCOPE`, `TYPE_STEP_COUNTER`, and `TYPE_STEP_DETECTOR` (with kinetic acceleration step algorithm fallback if hardware pedometer is absent).
7. **`com.metabolicecho.ai.data.sensor.touch.TouchTracker.kt`**:
   - Calculates Touch Duration (ms), Touch Pressure (`0.0f–1.0f`), Touch Size, and Touch Count.
8. **`com.metabolicecho.ai.data.sensor.touch.SwipeTracker.kt`**:
   - Calculates Swipe Distance (`px`), Swipe Speed (`px/sec`), Swipe Direction, and Average Swipe Speed (`px/sec`).
9. **`com.metabolicecho.ai.data.sensor.typing.TypingTracker.kt`**:
   - Inside-app typing field tracker measuring Key Interval (`ms`), Typing Speed (`CPM` & `WPM`), Backspace Count, and Typing Accuracy (`%`).
10. **`com.metabolicecho.ai.data.sensor.calibration.SensorCalibrationManager.kt`**:
    - Collects real sensor data for exactly **2 minutes (120 seconds)**.
    - Generates statistical baseline means across all 6 sensor streams.
    - Stores the completed baseline into Room database and emits `calibrationProgress: StateFlow<Float>` (`0.0f` to `1.0f`) and `baselineReady: StateFlow<Boolean>`.
11. **`com.metabolicecho.ai.data.repository.SensorRepository.kt`**:
    - Implements repository architecture returning real-time data using Kotlin `StateFlow` and `Flow`.
12. **`com.metabolicecho.ai.ui.viewmodel.SensorViewModel.kt`**:
    - Exposes all required outputs as immutable `StateFlow`.

---

## 📦 3. Dependencies Added (`app/build.gradle.kts`)

```kotlin
    // Room Database (Phase 1 Local Storage)
    val roomVersion = "2.6.1"
    implementation("androidx.room:room-runtime:$roomVersion")
    implementation("androidx.room:room-ktx:$roomVersion")
    kapt("androidx.room:room-compiler:$roomVersion")

    // Lifecycle & ViewModels
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.7.0")
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.7.0")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.7.0")

    // Coroutines & StateFlow
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")
```
*Note: Added `id("kotlin-kapt")` to `plugins { ... }` in `app/build.gradle.kts`.*

---

## 🔒 4. Permissions Added (`AndroidManifest.xml`)

```xml
    <!-- Phase 1: Real Smartphone Sensor Permissions -->
    <uses-permission android:name="android.permission.HIGH_SAMPLING_RATE_SENSORS" />
    <uses-permission android:name="android.permission.ACTIVITY_RECOGNITION" />
    <uses-permission android:name="android.permission.BODY_SENSORS" />
    <uses-permission android:name="android.permission.WAKE_LOCK" />

    <!-- Hardware Sensor Feature Declarations -->
    <uses-feature android:name="android.hardware.sensor.accelerometer" android:required="true" />
    <uses-feature android:name="android.hardware.sensor.gyroscope" android:required="true" />
    <uses-feature android:name="android.hardware.sensor.stepcounter" android:required="false" />
    <uses-feature android:name="android.hardware.sensor.stepdetector" android:required="false" />
```

---

## ⚙️ 5. AndroidManifest Changes

- Added runtime permissions required for high-rate sensor sampling (`HIGH_SAMPLING_RATE_SENSORS` on API 31+), hardware step counting (`ACTIVITY_RECOGNITION` on API 29+), and wakelock during calibration.
- Declared hardware features `<uses-feature ... />` so Google Play / Android OS recognizes hardware accelerometer and gyroscope requirement while keeping step counter optional (supported by our software fallback pedometer).

---

## 🛠️ 6. Gradle Changes

- Added `id("kotlin-kapt")` to `app/build.gradle.kts` plugins block to compile Room DAO and entity schema.
- Configured Room dependencies `2.6.1` and Lifecycle Compose `2.7.0`.

---

## 🧪 7. How to Test Phase 1 (Sensor Verification Guide)

Since no UI or navigation was modified, you can verify real hardware sensor collection using either **Android Studio Logcat**, a **ViewModel observer**, or **App Inspection (Room Database Inspector)**:

### Step A: Verify Hardware Accelerometer, Gyroscope & Step Counter
1. In your Activity or any existing Composable, obtain an instance of `SensorViewModel`:
   ```kotlin
   val sensorViewModel: SensorViewModel = viewModel()
   val accel by sensorViewModel.accelerometer.collectAsState()
   val gyro by sensorViewModel.gyroscope.collectAsState()
   val steps by sensorViewModel.steps.collectAsState()
   ```
2. Move, shake, or tilt your Android smartphone.
3. Observe `accel.x`, `accel.y`, `accel.z`, and `accel.totalForceG` updating at 60Hz.
4. Rotate the phone to observe `gyro.rotationalMagnitude` reacting instantly.
5. Walk a few steps with the device: `steps.sessionSteps` and `steps.cadenceStepsPerMin` will increment in real time.

### Step B: Verify Touch & Swipe Tracking
1. To attach touch/swipe tracking to any screen without modifying your layout structure, pass MotionEvents from your root container or custom modifier:
   ```kotlin
   Modifier.pointerInput(Unit) {
       awaitPointerEventScope {
           while (true) {
               val event = awaitPointerEvent()
               // Pass to trackers:
               sensorViewModel.touchTracker.onTouchEvent(event.motionEvent)
               sensorViewModel.swipeTracker.onTouchEvent(event.motionEvent)
           }
       }
   }
   ```
2. **Touch Metrics:** Tap the screen. Observe `sensorViewModel.touchDurationMs` (e.g., `82ms`) and `sensorViewModel.touchPressureValue` (`0.65f`).
3. **Swipe Metrics:** Swipe left/right/up/down. Observe `sensorViewModel.swipeSpeedPxPerSec` (e.g., `860 px/s`) and direction.

### Step C: Verify Typing Rhythm Tracker (Inside App Only)
1. Attach `TypingTracker` to your existing chat/input `onValueChange` callback:
   ```kotlin
   onValueChange = { newText ->
       sensorViewModel.typingTracker.onTextChange(oldText, newText)
       oldText = newText
   }
   ```
2. Type in the input field. Observe `sensorViewModel.typingSpeedCpm` (Characters Per Minute), Words Per Minute (`WPM`), key interval (`ms`), backspace count, and accuracy percentage.

### Step D: Verify 2-Minute Sensor Calibration & Room Database Storage
1. Trigger calibration programmatically:
   ```kotlin
   sensorViewModel.start2MinuteCalibration { completedBaseline ->
       Log.d("PHASE_1_TEST", "Baseline saved to Room DB: $completedBaseline")
   }
   ```
2. Observe `sensorViewModel.calibrationProgress.collectAsState()` incrementing from `0.0f` to `1.0f` over 120 seconds.
3. Upon completion, `sensorViewModel.baselineReady.value` becomes `true`.
4. Open **Android Studio ➔ App Inspection ➔ Database Inspector**:
   - Inspect the `sensor_baselines` table: You will see the generated 120-second statistical baseline stored permanently in Room database.
   - Inspect `sensor_records`: You will see timestamped snapshots of `ACCEL`, `GYRO`, `STEP`, `TOUCH`, `SWIPE`, and `TYPING`.

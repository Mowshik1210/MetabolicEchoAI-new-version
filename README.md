🧠 Metabolic Echo AI

A Case-Integrated Biometric & Behavioural Fusion Engine for Personal Wellness Insights

Understand your patterns. Explore your signals. Discover a more personal approach to wellness monitoring.

<p align="center">
  <img src="https://img.shields.io/badge/Platform-Android-3DDC84?logo=android&logoColor=white" />
  <img src="https://img.shields.io/badge/Language-Kotlin-7F52FF?logo=kotlin&logoColor=white" />
  <img src="https://img.shields.io/badge/UI-Jetpack%20Compose-4285F4?logo=jetpackcompose&logoColor=white" />
  <img src="https://img.shields.io/badge/AI-TensorFlow%20Lite-FF6F00?logo=tensorflow&logoColor=white" />
  <img src="https://img.shields.io/badge/Database-Room-4479A1" />
  <img src="https://img.shields.io/badge/Status-Research%20Prototype-orange" />
</p>---

📑 Table of Contents

1. "Introduction" (#-introduction)
2. "The Problem" (#-the-problem)
3. "Our Approach" (#-our-approach)
4. "Key Features" (#-key-features)
5. "How It Works" (#-how-it-works)
6. "System Architecture" (#-system-architecture)
7. "Hardware Requirements" (#-hardware-requirements)
8. "Technology Stack" (#-technology-stack)
9. "Machine Learning" (#-machine-learning)
10. "Installation and Setup" (#-installation-and-setup)
11. "Connecting the Hardware" (#-connecting-the-hardware)
12. "Understanding Your Results" (#-understanding-your-results)
13. "Privacy and Data Storage" (#-privacy-and-data-storage)
14. "Current Limitations" (#-current-limitations)
15. "Roadmap" (#-roadmap)
16. "Troubleshooting" (#-troubleshooting)
17. "Contributing" (#-contributing)
18. "Disclaimer" (#-disclaimer)

---

🌟 Introduction

Metabolic Echo AI is an experimental Android-based wellness monitoring project that explores how physiological signals and smartphone interaction patterns can work together to provide personalised insights into stress, fatigue and recovery-related patterns.

Unlike conventional approaches that depend entirely on a smartwatch or a single biometric measurement, Metabolic Echo AI explores a different direction: integrating physiological sensors into a smartphone case prototype and combining their readings with behavioural signals collected through supported smartphone interactions.

The project brings together:

- Physiological signal monitoring.
- Smartphone interaction analysis.
- Personal baseline calibration.
- Multimodal feature fusion.
- On-device machine learning.
- Local data storage and wellness reporting.

The central idea is simple:

«Your body produces signals. Your everyday interactions produce patterns. Metabolic Echo AI explores what we can learn by bringing both together.»

The project is designed around affordability, privacy-conscious processing and a smartphone-first experience. It is currently a research and development prototype, not a finished or clinically validated health product.

🎯 The Problem

Stress and fatigue are complex experiences. They cannot be reliably understood from a single pulse reading or an isolated interaction.

Many existing monitoring approaches depend on dedicated wearable devices, expensive hardware, charging routines or separate subscriptions.

There are also important limitations in interpreting individual signals:

- Heart rate can change because of movement, activity, emotion and other factors.
- Skin conductance can vary with environmental conditions and sensor contact.
- Temperature readings can be affected by placement and surrounding temperature.
- Smartphone interactions can change with workload, context and individual habits.

A single signal may therefore provide an incomplete picture.

Our research question:

Can physiological signals, behavioural patterns and an individual's personal baseline be combined into a more useful wellness-monitoring experience using an affordable smartphone-connected system?

💡 Our Approach

Metabolic Echo AI explores a multimodal sensing approach.

Data source| What it contributes
PPG sensor| Pulse waveform and heart-rate-related features
GSR sensor| Skin-conductance-related features
Temperature sensors| Contact-side and reference temperature information
Smartphone interactions| Supported touch, swipe and typing dynamics
Motion sensors| Movement context and signal-quality support
Personal baseline| A reference for interpreting individual patterns

Rather than treating every reading as an independent result, the application processes available data, checks whether required inputs are valid and explores patterns over time.

What makes the approach interesting?

- Case-integrated sensing: Explore physiological monitoring through a smartphone-case prototype.
- Behavioural + physiological context: Combine different types of information instead of relying on one sensor.
- Personal baseline: Consider individual patterns rather than assuming everybody has the same normal values.
- Edge AI: Run the experimental TensorFlow Lite model locally on Android.
- Local-first design: Use a local Room database for application records.
- Smartphone-first experience: No smartwatch integration is required by the current project design.

✨ Key Features

1. 🏠 Home Dashboard

A central place to review available wellness indicators and the current monitoring status.

- Overview of available metrics.
- Sensor connection and data availability.
- Wellness-related summaries.
- Quick access to other monitoring sections.

2. ❤️ Physiological Monitoring

Collect and process readings from the connected sensor prototype.

- PPG waveform data.
- Heart-rate-related information.
- HRV-related features when valid signal data supports them.
- Skin-conductance-related readings when the GSR module is available and verified.
- Contact-side and reference temperature readings.

3. 📱 Behavioural Analysis

Explore smartphone interaction patterns that may provide additional context.

Examples include:

- Touch duration and interaction patterns.
- Swipe direction, speed and distance.
- Motion-related information.
- Typing speed and correction patterns in supported in-app text fields.

Behavioural monitoring is limited to signals the application is permitted and technically able to observe. The app does not silently read every keystroke in every other application.

4. 🎯 Personal Baseline Calibration

People have different physiological and behavioural patterns.

Calibration helps establish a personal reference from collected data. Later observations can be considered relative to that reference rather than relying only on generic values.

5. 🤖 AI-Based Stress Estimation

The project includes a lightweight TensorFlow Lite model trained using the WESAD research dataset.

The model estimates probabilities for:

- Baseline
- Stress
- Amusement

Inference must only be performed when all required model features are available and valid.

6. 📈 Trend Analytics

Review changes across recorded sessions and time periods.

The goal is to make patterns easier to understand rather than presenting isolated numbers without context.

7. 📄 Monthly Wellness Reports

The report section is designed to summarise:

- Monthly wellness indicators.
- Recovery-related trends.
- Stress-indicator patterns.
- Sensor availability and data coverage.
- Observations and suggested reflection points.

Reports should clearly distinguish real recorded information from unavailable or estimated information.

8. 🔐 Privacy-Conscious Processing

- Local Room database for app records.
- TensorFlow Lite inference on the Android device.
- Wired USB sensor connection in the current hardware design.
- No subscription-dependent inference workflow in the current prototype.

---

🔄 How It Works

The application follows a multi-stage processing workflow.

Step 1 — Data Collection

The ESP32-C3 receives readings from the connected sensor modules and sends data to the Android application through USB serial communication.

At the same time, the app collects supported smartphone interaction and motion information.

Step 2 — Signal Processing

Incoming physiological packets are parsed and checked. Invalid readings, missing values and poor-quality signals should be excluded from feature calculations.

Step 3 — Feature Extraction

The application processes available signal windows and derives features such as heart rate, RMSSD and temperature trends.

Step 4 — Personal Baseline

The application uses calibration data to establish a reference for the individual.

Step 5 — AI and Interpretation

When all required features are valid, the experimental TensorFlow Lite model can estimate the probability of baseline, stress and amusement states.

Other wellness indicators may use separate rule-based logic.

Step 6 — Local Storage

Available records and application history are stored using Room.

Step 7 — Insights and Reports

The dashboard, analytics and report sections present the information in a more understandable format.

🏗️ System Architecture

flowchart TD
    A["ESP32-C3 + Sensor Modules"] --> B["USB-C / USB Serial"]
    B --> C["USB Serial Manager"]
    C --> D["Packet Parser"]
    D --> E["Signal Quality Checks"]
    E --> F["Physiological Feature Extraction"]

    G["Smartphone Interactions"] --> H["Behavioural Feature Extraction"]

    F --> I["Personal Baseline"]
    H --> I

    I --> J["Required Input Validation"]
    J --> K["TensorFlow Lite / Rule-Based Logic"]
    K --> L["Wellness Interpretation"]

    L --> M["Room Database"]
    M --> N["Android Dashboard"]
    M --> O["Trend Analytics"]
    M --> P["Monthly Reports"]

Main Android Components

Component| Responsibility
"PhysiologicalDataSource.kt"| Common physiological data-source interface
"UsbEsp32DataSource.kt"| ESP32 data-source integration
"UsbPermissionManager.kt"| Android USB permission handling
"UsbSerialManager.kt"| USB serial communication
"Esp32PacketParser.kt"| Incoming packet parsing
"SensorViewModel.kt"| Sensor state coordination
"PhysiologicalStreamProcessor"| Physiological stream processing and feature preparation

---

🔌 Hardware Requirements

The current prototype uses the following components.

Component| Purpose
ESP32-C3 SuperMini| Main microcontroller
MAX30102| Optical PPG sensor
CJMCU-6701| GSR / skin conductance module
DS18B20 × 2| Contact-side and reference temperature
USB-C data connection| Wired communication with the Android phone
Android smartphone with USB OTG| Application and sensor-data interface

Prototype Pin Configuration

Sensor| ESP32-C3 Pin
MAX30102 SDA| GPIO 4
MAX30102 SCL| GPIO 5
GSR SCK| GPIO 6
GSR MISO| GPIO 7
GSR CS| GPIO 9
DS18B20 Data| GPIO 10

Hardware note: GPIO 9 may affect ESP32-C3 boot behaviour because of its strapping function. Confirm your exact board pinout and test boot reliability when the GSR module is connected.

Important Sensor Measurement Note

The current GSR firmware reading is a raw prototype value. It must not be presented as calibrated microsiemens (µS) until an appropriate conversion and calibration procedure has been implemented and verified.

A sensor that is disconnected or unavailable must be shown as unavailable, not as a genuine zero reading.

---

🛠️ Technology Stack

Technology| Usage
Kotlin| Android application development
Jetpack Compose| Modern Android UI
Android USB Host| Wired hardware communication
ESP32-C3| Sensor interfacing
Arduino framework| Microcontroller firmware
TensorFlow / Keras| Model development
TensorFlow Lite| On-device model inference
Room Database| Local persistence
Python| ML training and evaluation
Gradle| Android build system

🤖 Machine Learning

Metabolic Echo AI includes an experimental neural network trained using the WESAD (Wearable Stress and Affect Detection) research dataset.

Model Architecture

Input Layer: 7 Features
        │
        ▼
Dense Layer: 32 Neurons
        │
        ▼
Dense Layer: 16 Neurons
        │
        ▼
Output Layer: 3 Neurons
        │
        ▼
Softmax Probabilities

The model contains 835 trainable parameters and is exported to TensorFlow Lite for Android integration.

Input Features

The model requires seven features in this exact order:

No.| Feature| Description
1| "heart_rate_bpm"| Heart-rate estimate
2| "rmssd_ms"| HRV-related RMSSD
3| "gsr_mean_us"| Mean skin conductance
4| "gsr_std_us"| Skin conductance variability
5| "gsr_slope_us_per_sec"| Skin conductance trend
6| "skin_temperature_c"| Skin-side temperature
7| "temperature_trend_c_per_min"| Temperature trend

Model Classes

Class Index| Meaning
0| Baseline
1| Stress
2| Amusement

The application uses the stress probability as an experimental stress estimate when the complete required input vector is available.

Model Window Configuration

Parameter| Value
Window length| 20 seconds
Window stride| 5 seconds
Validation method| Leave-One-Subject-Out (LOSO)
Model format| TensorFlow Lite
Inference location| Android device

Experimental WESAD Results

The current recorded LOSO evaluation produced the following results:

Metric| Result
Evaluated windows| 6,201
3-class accuracy| 58.88%
Macro F1-score| 55.72%
Weighted F1-score| 60.69%
Stress precision| 67%
Stress recall| 73%
Stress F1-score| 70%

These are research-dataset results, not real-world accuracy guarantees.

The evaluation uses overlapping windows. Although LOSO separates subjects between training and testing, adjacent windows from the same held-out subject are correlated.

Important Domain-Shift Limitation

WESAD uses research-grade wearable sensing hardware. Metabolic Echo AI uses a different sensor arrangement and target hardware.

Differences in:

- Sensor placement.
- Signal characteristics.
- Hardware quality.
- Environmental conditions.
- Participant behaviour.
- Feature extraction and calibration.

can affect model performance.

Therefore, WESAD results cannot be assumed to represent the performance of the ESP32-C3 and smartphone-case prototype.

Missing-feature rule: The model requires all seven valid inputs. If a required feature is unavailable, inference must be withheld. Missing GSR must not be replaced with zero or an invented value.

Model Assets

The Android model assets are organised under:

app/src/main/assets/models/
│
├── metabolic_echo_v1.tflite
├── model_metadata.json
└── normalization.json

The feature order, normalization parameters, metadata and class order must remain consistent between model training and Android inference.

---

🚀 Installation and Setup

Prerequisites

Before starting, make sure you have:

- Android Studio.
- A compatible Android SDK.
- JDK compatible with the project's Gradle configuration.
- An Android smartphone.
- A USB data cable.
- ESP32-C3 hardware for live sensor testing.

1. Clone the Repository

git clone <YOUR_REPOSITORY_URL>
cd <YOUR_PROJECT_FOLDER>

Replace the placeholders with your actual GitHub repository URL and folder name.

2. Open in Android Studio

1. Launch Android Studio.
2. Select Open.
3. Choose the cloned project folder.
4. Wait for Gradle sync to complete.
5. Resolve any SDK or JDK configuration prompts.

3. Build the Application

For Windows PowerShell:

.\gradlew.bat :app:assembleDebug

For macOS/Linux:

./gradlew :app:assembleDebug

The APK is normally generated at:

app/build/outputs/apk/debug/app-debug.apk

4. Install on Android

Enable Developer Options and USB Debugging on your phone.

Connect the phone using a USB data cable and approve the debugging authorisation prompt.

Check the connection:

adb devices

If Windows cannot recognise "adb", use its full path:

& "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe" devices

Once your phone appears with the status "device", install the application:

& "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe" install -r ".\app\build\outputs\apk\debug\app-debug.apk"

If the device shows "unauthorized", unlock your phone and accept the USB debugging authorisation popup.

---

📡 Connecting the Hardware

For live physiological monitoring:

1. Connect the sensor modules to the ESP32-C3 according to the verified wiring configuration.
2. Upload the ESP32 firmware.
3. Configure the correct ESP32-C3 board in Arduino IDE.
4. Enable USB CDC On Boot where required by the firmware setup.
5. Confirm the serial configuration is 115200 baud.
6. Connect the ESP32-C3 to an Android phone supporting USB OTG/host mode.
7. Approve the Android USB permission request.
8. Open Metabolic Echo AI and verify the sensor connection status.
9. Check signal quality before interpreting any result.

Live Hardware Checklist

- [ ] ESP32-C3 starts correctly.
- [ ] Android detects the USB device.
- [ ] USB permission is granted.
- [ ] Serial packets are received.
- [ ] PPG readings are valid.
- [ ] Temperature readings are plausible.
- [ ] GSR is available and calibrated before being used as conductance.
- [ ] All seven ML features are valid before model inference.

---

📊 Understanding Your Results

The application is intended to help users review patterns over time.

Wellness Score

An application-generated summary based on available information and the current scoring logic. It is not a clinical health score.

Stress Estimate

An experimental model output based on the required physiological features. A model probability is not a direct measurement of psychological stress.

Recovery Indicator

An exploratory indicator intended to help users review changes in their recorded patterns.

Fatigue Indicator

An experimental wellness indicator, not a measurement of a diagnosed fatigue condition.

Personal Baseline

A reference established using the user's own collected data. Its usefulness depends on sufficient valid readings and appropriate calibration.

Data Coverage

Shows how much expected information was successfully collected and considered usable.

Always consider data coverage and sensor quality before interpreting a score.

---

🔐 Privacy and Data Storage

Privacy is one of the project's core design goals.

- App records are stored locally using Room.
- The experimental TensorFlow Lite inference path runs on the Android device.
- The wired sensor architecture avoids requiring Bluetooth pairing.
- Sensitive interaction and physiological data should only be collected when necessary for the feature being tested.
- Users should be informed about permissions, data collection and report exports.

Local processing alone does not guarantee complete privacy. Android permissions, logs, backups, exported reports and any future network integrations should be reviewed before wider distribution.

Never commit personal sensor records, private reports, passwords, API keys or identifying information to the repository.

---

⚠️ Current Limitations

Metabolic Echo AI is an active research prototype. Important limitations include:

1. Not clinically validated: The application does not diagnose or treat any condition.
2. Hardware integration is ongoing: GSR availability and calibration are not established for every setup.
3. Raw GSR values: Raw module readings must not be labelled as calibrated µS.
4. Model domain shift: WESAD results do not guarantee performance on the target hardware.
5. Missing data: The seven-feature model must not run when any required input is unavailable.
6. Motion artefacts: Movement and poor sensor contact can affect readings.
7. Behavioural coverage: Only supported and permitted interaction signals can be used.
8. Individual variation: Baselines and patterns differ between people.
9. Experimental scores: Wellness, stress, fatigue and recovery indicators are not validated clinical measurements.

🛣️ Development Roadmap

- [x] Android application foundation using Kotlin and Jetpack Compose.
- [x] ESP32-C3 USB serial integration components.
- [x] Sensor packet parser.
- [x] Local Room database integration.
- [x] WESAD-based ML training workflow.
- [x] LOSO evaluation and TensorFlow Lite export.
- [x] Model contract and conversion verification.
- [ ] Complete GSR hardware integration.
- [ ] Verify GSR calibration and unit conversion.
- [ ] Validate PPG and HRV feature extraction on target hardware.
- [ ] Complete end-to-end senso
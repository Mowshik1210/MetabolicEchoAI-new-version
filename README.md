<p align="center">
  <img src="assets/banner.svg" alt="Metabolic Echo AI: biometric and behavioural fusion for wellness insights" width="100%" />
</p>

<h3 align="center">Your body produces signals. Your interactions produce patterns.<br/>What can we learn by bringing both together?</h3>

<p align="center">
  <img src="https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white" alt="Android" />
  <img src="https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white" alt="Kotlin" />
  <img src="https://img.shields.io/badge/Jetpack%20Compose-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white" alt="Jetpack Compose" />
  <img src="https://img.shields.io/badge/TensorFlow%20Lite-FF6F00?style=for-the-badge&logo=tensorflow&logoColor=white" alt="TensorFlow Lite" />
  <img src="https://img.shields.io/badge/ESP32--C3-E7352C?style=for-the-badge&logo=espressif&logoColor=white" alt="ESP32-C3" />
  <br/>
  <img src="https://img.shields.io/badge/Storage-Room-06B6D4?style=flat-square" alt="Room database" />
  <img src="https://img.shields.io/badge/Inference-On--Device-8B5CF6?style=flat-square" alt="On-device inference" />
  <img src="https://img.shields.io/badge/Status-Research%20Prototype-F59E0B?style=flat-square" alt="Research prototype" />
</p>

<p align="center">
  <a href="#-the-idea"><b>💡 Idea</b></a> &nbsp;•&nbsp;
  <a href="#-features"><b>✨ Features</b></a> &nbsp;•&nbsp;
  <a href="#️-architecture"><b>🏗️ Architecture</b></a> &nbsp;•&nbsp;
  <a href="#-hardware"><b>🔌 Hardware</b></a> &nbsp;•&nbsp;
  <a href="#-machine-learning"><b>🤖 ML</b></a> &nbsp;•&nbsp;
  <a href="#-quick-start"><b>🚀 Start</b></a> &nbsp;•&nbsp;
  <a href="#️-roadmap"><b>🛣️ Roadmap</b></a>
</p>

> [!IMPORTANT]
> Metabolic Echo AI is an **experimental research prototype**. It is not a medical device, is not clinically validated, and does not diagnose or treat any condition.

---

## 🌟 What is Metabolic Echo AI?

An **Android wellness-monitoring project** exploring how physiological signals and smartphone interaction patterns can together offer personalised insights into **stress, fatigue and recovery-related patterns**.

Instead of depending on a smartwatch or one biometric reading, it explores **sensors integrated into a smartphone-case prototype**, combined with behavioural signals from supported interactions.

| 🫀 **Sense** | 🧬 **Fuse** | 🎯 **Personalise** | 📊 **Reflect** |
|:---:|:---:|:---:|:---:|
| Body and phone signals | Multimodal features | Your own baseline | Trends and reports |

---

## 🎯 The Problem

Stress and fatigue are complex. A single pulse reading or isolated interaction can give an incomplete picture. Many monitoring approaches also depend on dedicated wearables, costly hardware, charging routines or subscriptions.

| Signal | What else can change it |
|---|---|
| ❤️ Heart rate | Movement, activity, emotion |
| 💧 Skin conductance | Environment, sensor contact |
| 🌡️ Temperature | Placement, surroundings |
| 👆 Phone interaction | Workload, context, personal habits |

> **🔬 Research question:** Can physiological signals, behavioural patterns and a personal baseline be combined into a more useful wellness-monitoring experience using an affordable, smartphone-connected system?

---

## 💡 The Idea

| Data source | What it contributes |
|---|---|
| 🔴 PPG sensor | Pulse waveform and heart-rate-related features |
| 🔵 GSR sensor | Skin-conductance-related features |
| 🟠 Temperature sensors | Contact-side and reference temperature |
| 🟣 Smartphone interactions | Supported touch, swipe and typing dynamics |
| 🟢 Motion sensors | Movement context and signal-quality support |
| 🟡 Personal baseline | A reference for your individual patterns |

### What makes it different

- 📱 **Case-integrated sensing:** physiological monitoring through a smartphone-case prototype
- 🧩 **Two kinds of context:** behaviour and physiology, not one sensor alone
- 🧍 **Personal baseline:** no assumption that everyone shares the same "normal"
- ⚡ **Edge AI:** the experimental TensorFlow Lite model runs on the phone
- 🗄️ **Local-first:** application records live in a Room database
- ⌚ **No smartwatch integration required** by the current design

---

## ✨ Features

| | Module | What it is designed to do |
|:---:|---|---|
| 🏠 | **Home Dashboard** | Show available indicators, sensor status, data availability, summaries and quick access |
| ❤️ | **Physiological Monitoring** | Process PPG waveform, heart rate, HRV (when the signal is valid), GSR (when available and verified) and temperatures |
| 📱 | **Behavioural Analysis** | Explore touch duration, swipe direction, speed and distance, motion, and in-app typing speed and corrections |
| 🎯 | **Baseline Calibration** | Build a personal reference for interpreting later observations |
| 🤖 | **AI Stress Estimation** | Estimate Baseline, Stress and Amusement probabilities when all inputs are valid |
| 📈 | **Trend Analytics** | Compare changes across sessions and time periods |
| 📄 | **Monthly Reports** | Summarise wellness, recovery and stress patterns, data coverage and reflection points |
| 🔐 | **Privacy-Conscious Design** | Use local records, on-device inference and wired USB sensing |

> [!NOTE]
> The app observes only what it is permitted and technically able to. It **does not silently read keystrokes in other apps**. Reports should clearly separate recorded data from unavailable or estimated information.

---

## 🔄 How It Works

| Step | Stage | What happens |
|:---:|---|---|
| **1** | 📡 Collect | The ESP32-C3 sends sensor readings over USB serial; the app gathers supported interaction and motion data |
| **2** | 🧹 Clean | Packets are parsed and checked; invalid, missing or poor-quality data should be excluded |
| **3** | 🔍 Extract | Signal windows become features such as heart rate, RMSSD and temperature trend |
| **4** | 🎯 Compare | Calibration data provides your personal reference |
| **5** | 🧠 Interpret | The model runs only with all required inputs; other indicators may use separate rules |
| **6** | 💾 Store | Records and history are saved in Room |
| **7** | 📊 Present | Dashboard, analytics and reports display the results |

---

## 🏗️ Architecture

```mermaid
flowchart TD
    A["🔌 ESP32-C3 + Sensors"] --> B["USB-C / Serial"]
    B --> C["USB Serial Manager"]
    C --> D["Packet Parser"]
    D --> E["Signal Quality Checks"]
    E --> F["Physiological Features"]
    G["📱 Phone Interactions"] --> H["Behavioural Features"]
    F --> I["🎯 Personal Baseline"]
    H --> I
    I --> J{"Required inputs<br/>valid?"}
    J -->|Yes| K["🧠 TFLite / Rule Logic"]
    J -->|No| U["⏸️ Withhold dependent result"]
    K --> L["Wellness Interpretation"]
    L --> M[("💾 Room Database")]
    M --> N["Dashboard"]
    M --> O["Trend Analytics"]
    M --> P["Monthly Reports"]

    classDef hw fill:#0E7490,stroke:#67E8F9,color:#fff
    classDef phone fill:#6D28D9,stroke:#C4B5FD,color:#fff
    classDef ai fill:#BE123C,stroke:#FDA4AF,color:#fff
    classDef out fill:#047857,stroke:#6EE7B7,color:#fff
    classDef wait fill:#B45309,stroke:#FCD34D,color:#fff
    class A,B,C,D,E,F hw
    class G,H,I phone
    class J,K,L ai
    class M,N,O,P out
    class U wait
```

<details>
<summary><b>🧱 Main Android components</b></summary>
<br/>

| Component | Responsibility |
|---|---|
| `PhysiologicalDataSource.kt` | Common physiological data-source interface |
| `UsbEsp32DataSource.kt` | ESP32 data-source integration |
| `UsbPermissionManager.kt` | Android USB permission handling |
| `UsbSerialManager.kt` | USB serial communication |
| `Esp32PacketParser.kt` | Incoming packet parsing |
| `SensorViewModel.kt` | Sensor state coordination |
| `PhysiologicalStreamProcessor` | Stream processing and feature preparation |

</details>

---

## 🔌 Hardware

| Component | Role |
|---|---|
| 🧠 ESP32-C3 SuperMini | Main microcontroller |
| 🔴 MAX30102 | Optical PPG sensor |
| 🔵 CJMCU-6701 | GSR / skin conductance module |
| 🌡️ DS18B20 × 2 | Contact-side and reference temperature |
| 🔗 USB-C data cable | Wired link to the phone |
| 📱 Android phone with USB OTG | App and sensor-data interface |

### 📍 Prototype pin map

| Signal | ESP32-C3 pin |
|---|:---:|
| MAX30102 SDA | `GPIO 4` |
| MAX30102 SCL | `GPIO 5` |
| GSR SCK | `GPIO 6` |
| GSR MISO | `GPIO 7` |
| GSR CS | `GPIO 9` |
| DS18B20 Data | `GPIO 10` |

> [!WARNING]
> **GPIO 9 is a strapping pin** that can affect boot behaviour. Confirm your board pinout and test boot reliability with the GSR module connected.

> [!CAUTION]
> The current GSR firmware value is a **raw prototype reading, not calibrated µS**. A disconnected sensor must show as **unavailable**, never as a real zero.

---

## 🛠️ Tech Stack

| Layer | Technology |
|---|---|
| 🎨 App and UI | Kotlin, Jetpack Compose |
| 🔌 Communication | Android USB Host |
| ⚙️ Embedded | ESP32-C3, Arduino framework |
| 🧠 ML | Python, TensorFlow / Keras, TensorFlow Lite |
| 💾 Persistence | Room |
| 📦 Build | Gradle |

---

## 🤖 Machine Learning

A lightweight experimental neural network trained on the **WESAD** (Wearable Stress and Affect Detection) research dataset.

```mermaid
flowchart LR
    A["7 Features"] --> B["Dense 32"] --> C["Dense 16"] --> D["Dense 3"] --> E["Softmax"]
    classDef n fill:#5B21B6,stroke:#C4B5FD,color:#fff
    class A,B,C,D,E n
```

**835 trainable parameters** · exported to **TensorFlow Lite** · runs on Android

**Classes:** `0` 🟢 Baseline · `1` 🔴 Stress · `2` 🟡 Amusement

The stress-class probability serves as an experimental stress estimate.

### 📊 LOSO evaluation on WESAD

| Metric | Result |
|---|---:|
| Evaluated windows | **6,201** |
| 3-class accuracy | **58.88%** |
| Macro F1 | **55.72%** |
| Weighted F1 | **60.69%** |
| Stress precision | **67%** |
| Stress recall | **73%** |
| Stress F1 | **70%** |

> [!WARNING]
> These are **research-dataset results, not real-world accuracy guarantees**. Windows overlap, so although Leave-One-Subject-Out (LOSO) separates subjects, adjacent windows from a held-out subject are correlated. WESAD also uses research-grade wearables. Differences in sensors, placement, signal quality, environment, participants, feature extraction and calibration mean performance on this hardware is **not established**.

<details>
<summary><b>🧬 Model input contract (order matters)</b></summary>
<br/>

| # | Feature | Description |
|:---:|---|---|
| 1 | `heart_rate_bpm` | Heart-rate estimate |
| 2 | `rmssd_ms` | HRV-related RMSSD |
| 3 | `gsr_mean_us` | Mean skin conductance |
| 4 | `gsr_std_us` | Skin conductance variability |
| 5 | `gsr_slope_us_per_sec` | Skin conductance trend |
| 6 | `skin_temperature_c` | Skin-side temperature |
| 7 | `temperature_trend_c_per_min` | Temperature trend |

**Window:** 20 s · **Stride:** 5 s

**Assets**

```text
app/src/main/assets/models/
├── metabolic_echo_v1.tflite
├── model_metadata.json
└── normalization.json
```

Feature order, normalisation parameters, metadata and class order must match between training and Android inference.

</details>

> [!IMPORTANT]
> **No guessing:** all seven inputs must be valid, or inference is withheld. Missing GSR is never replaced with zero or an invented value. Three inputs require GSR in µS, so raw uncalibrated readings do not qualify.

---

## 🚀 Quick Start

**You need:** Android Studio, a compatible Android SDK and JDK, an Android phone, a USB data cable, and the ESP32-C3 hardware for live sensing.

### 1️⃣ Clone

```bash
git clone <YOUR_REPOSITORY_URL>
cd <YOUR_PROJECT_FOLDER>
```

### 2️⃣ Open

In Android Studio, select **Open**, choose the project folder, wait for Gradle sync, and resolve any SDK or JDK prompts.

### 3️⃣ Build

```powershell
# Windows PowerShell
.\gradlew.bat :app:assembleDebug
```

```bash
# macOS / Linux
./gradlew :app:assembleDebug
```

The APK is normally created at `app/build/outputs/apk/debug/app-debug.apk`.

### 4️⃣ Install

Enable **Developer Options** and **USB Debugging**, connect the phone, and approve the prompt.

```bash
adb devices
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

<details>
<summary><b>🪟 Windows cannot find <code>adb</code>?</b></summary>
<br/>

```powershell
& "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe" devices
& "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe" install -r ".\app\build\outputs\apk\debug\app-debug.apk"
```

</details>

---

## 📡 Connect the Hardware

1. Wire the sensors using your verified configuration.
2. Select the correct ESP32-C3 board in Arduino IDE.
3. Enable **USB CDC On Boot** if the firmware setup requires it.
4. Upload the firmware and confirm **115200 baud**.
5. Connect the board to a phone that supports USB OTG / host mode.
6. Grant the Android USB permission.
7. Open the app and verify connection status.
8. Check signal quality before interpreting results.

**✅ Live hardware checklist**

- [ ] ESP32-C3 starts correctly
- [ ] Android detects the USB device
- [ ] USB permission is granted
- [ ] Serial packets are received
- [ ] PPG readings are valid
- [ ] Temperature readings are plausible
- [ ] GSR is available and calibrated before use as conductance
- [ ] All seven features are valid before inference

---

## 🧭 Understanding Your Results

| Indicator | What it means | What it is **not** |
|---|---|---|
| 💚 Wellness Score | App-generated summary from available data and scoring logic | A clinical health score |
| 🔥 Stress Estimate | Experimental model output from physiological features | A direct measure of psychological stress |
| 🌙 Recovery Indicator | Exploratory view of changes in recorded patterns | Proof of physical recovery |
| 🔋 Fatigue Indicator | Experimental wellness indicator | A diagnosis of fatigue |
| 🎯 Personal Baseline | Reference from your own data; needs sufficient valid readings and calibration | A medical "normal" |
| 📶 Data Coverage | How much expected data was collected and usable | A model accuracy score |

> 💡 Check **data coverage and sensor quality** before reading any score.

---

## 🔐 Privacy and Data Storage

- 🗄️ App records are stored locally with Room.
- 📲 The experimental TFLite inference runs on the device.
- 🔌 Wired sensing avoids Bluetooth pairing.
- 💸 The prototype's inference workflow needs no subscription.
- ✂️ Collect sensitive data only when the feature being tested needs it.
- 📢 Tell users about permissions, data collection and report exports.

> [!NOTE]
> Local processing alone does not guarantee privacy. Review permissions, logs, backups, exports and any future network features before wider distribution. **Never commit** personal sensor records, private reports, passwords, API keys or identifying information.

---

## ⚠️ Current Limitations

| Area | Limitation |
|---|---|
| 🩺 Clinical | Not validated; no diagnosis or treatment |
| 🔧 Hardware | Integration is ongoing; GSR availability and calibration are not established for every setup |
| 💧 GSR units | Raw readings must not be labelled µS |
| 🧠 Model | WESAD results may not transfer to this hardware |
| 🕳️ Missing data | The model cannot run without all seven inputs |
| 🏃 Motion | Movement and poor contact can affect readings |
| 👆 Behaviour | Only supported and permitted signals are usable |
| 🧍 Individuals | Patterns and baselines vary between people |
| 📊 Scores | Wellness, stress, fatigue and recovery indicators are experimental |

---

## 🛣️ Roadmap

**✅ Completed**

- [x] Android foundation with Kotlin and Jetpack Compose
- [x] ESP32-C3 USB serial integration components
- [x] Sensor packet parser
- [x] Local Room database integration
- [x] WESAD-based training workflow
- [x] LOSO evaluation and TFLite export
- [x] Model contract and conversion verification

**🔜 Next**

- [ ] Complete GSR hardware integration
- [ ] Verify GSR calibration and unit conversion
- [ ] Validate PPG and HRV extraction on target hardware
- [ ] Complete end-to-end sensor testing

---

## 🧯 Troubleshooting

| Problem | Try this |
|---|---|
| Gradle sync or build fails | Check that the SDK and JDK match the project's Gradle configuration |
| `adb` is not recognised | Use the full Windows path shown in Quick Start |
| Phone shows `unauthorized` | Unlock it and accept the USB debugging prompt |
| Phone is not listed | Use a data-capable cable and check USB Debugging |
| ESP32-C3 is not detected | Check the cable and the phone's OTG support, then reconnect and grant permission |
| No serial data | Check firmware upload, **USB CDC On Boot** and **115200 baud** |
| Board fails to boot | Check the GPIO 9 connection |
| Readings are unstable | Check wiring and sensor contact, and reduce movement |
| No stress estimate | Confirm all seven features are valid; withholding is intentional otherwise |

---

## 🤝 Contributing

Ideas, bug reports and improvements are welcome.

1. Fork the repository and create a feature branch.
2. Make a focused change and test it.
3. Open a pull request explaining what changed and how you tested it.

**Project integrity rules:** never present fake or synthetic readings as real, keep unavailable data marked unavailable, preserve the model input contract, and keep personal data out of commits and issues.

---

## 📜 Disclaimer

Metabolic Echo AI is for **research, learning and prototype development**. Its outputs are not medical advice and must not guide diagnosis, treatment or other health decisions. If you have a health concern, speak with a qualified healthcare professional.

---

<p align="center">
  <b>🧠 Metabolic Echo AI</b><br/>
  <i>Understand your patterns. Explore your signals.</i><br/><br/>
  ⭐ If this idea interests you, consider starring the repository.
</p>

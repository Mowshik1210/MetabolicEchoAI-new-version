# ⚡ METABOLIC ECHO AI • 9:16 Android Hackathon Submission

**An Edge-AI Framework for Privacy-Preserving Digital Biomarker Discovery and Metabolic Health Monitoring**  
Designed to resemble a premium healthcare startup product from **Apple, Google DeepMind, Nothing, OpenAI, or Tesla**.

---

## ✨ New Upgrades in this Hackathon Build

1. **☀️ Light Theme & 🌙 Dark Theme Toggle Button**
   - Supports both **Dark Futuristic Theme (`#050816` Deep Black AMOLED mode)** AND **Light Clinical Theme (`#F8FAFC` Crisp Apple Vision / OpenAI white slate)**!
   - Prominent **Light/Dark Theme Toggle Buttons** in the top hackathon header, inside the 9:16 phone status bar, and in the sidebar/settings drawer!

2. **🧭 Primary Sidebar Menu & Sliding Drawer Navigation**
   - We added a dedicated **Primary Navigation Sidebar** (in the desktop panel AND as an in-phone sliding drawer via the `☰ Menu` button) with glowing buttons and badges for:
     - **`🧬 3D Body Scan`** (`health`) — *5-Organ Anatomical Model*
     - **`📈 7 Day Trend`** (`trends`) — *+8.5% Weekly Growth Chart*
     - **`🛡️ Privacy Shield`** (`privacy`) — *Zero Cloud Data Transmission*
     - **`🧠 AI Learning`** (`learning`) — *Day 1 ➔ Day 5 Neural Lock*
     - **`👯 Twin Compare`** (`innovation`) — *Healthy Baseline vs Now*
     - **`⚙️ Settings & Profile`** (`settings`) — *Optional Preferences & Re-calibration*
   - Plus direct access to all other core screens (`Dashboard`, `Echo Timeline`, `Doctor Report`, `AI Assistant`).

3. **🧬 Hyper-Realistic 3D Anatomical Humanoid Body (`Screen 5`)**
   - Replaced flat silhouettes with a **high-detail 3D anatomical humanoid body structure** featuring:
     - **Isometric 3D Pedestal Grid Rings** at the base of the body with rotating radar scan sweeps.
     - Accurate anatomical contours for cranium, neck/clavicles, thoracic ribcage with 3D rib shading, spinal vertebrae column, muscular abdominal torso, pelvis, and kinetic limbs.
     - **5 Anatomical 3D Organs** with glowing inner cores and vascular connection lines:
       1. **Cerebral Cortex (Brain):** Dual brain lobes in upper cranium (`#8A2BE2`).
       2. **Cardiothoracic Heart:** Left-thorax chamber with **live 60 BPM beating pulse animation** (`#FF007F`).
       3. **Hepatic Lobe (Liver):** Right abdominal hepatic lobe (`#00E5FF`).
       4. **Glycemic Pancreas:** Transverse pancreatic loop (`#00F0FF`).
       5. **Musculoskeletal System:** Muscular kinetic gait striations across limbs (`#00FF88`).
     - Includes **Interactive Scan Mode Switcher Pills** (`Anatomical 3D`, `Neuro-Vascular Layer`, `Organ Deep Scan`).

---

## 📱 Deliverables & Directory Structure

### 1. Full Android Studio Kotlin/Jetpack Compose Project (`/home/user/MetabolicEchoAI_Android/`)
- Complete **MVVM Architecture** with Kotlin StateFlow, Coroutines, and repository pattern.
- **30 Pristine Kotlin Files** with custom Compose Canvas shaders, glowing radial charts, wave graphs, anatomical 3D body canvas, and timeline path rendering.

```
app/src/main/java/com/metabolicecho/ai/
├── data/
│   ├── model/BiomarkerModels.kt
│   └── repository/EdgeAIRepository.kt
├── ui/
│   ├── theme/
│   │   ├── Color.kt                       # Dark & Light palettes (#050816, #F8FAFC, #00F0FF, #8A2BE2, #00FF88)
│   │   ├── Theme.kt                       # Dynamic Light / Dark mode switcher
│   │   ├── Type.kt                        # Google Sans / Inter typography
│   │   └── Modifiers.kt                   # .glassCard(), .neonGlow(), animated borders
│   ├── components/
│   │   ├── GlassCard.kt
│   │   ├── NeonButton.kt
│   │   ├── RadialProgress.kt
│   │   ├── WaveGraph.kt
│   │   ├── HolographicHumanBody.kt        # Anatomical 3D humanoid body with 5 organs
│   │   ├── HolographicTwinCanvas.kt       # Healthy You vs Current You
│   │   ├── ParticleBackground.kt
│   │   └── TopBottomNav.kt
│   ├── screens/
│   │   ├── SplashScreen.kt                # Screen 1
│   │   ├── SmartCalibrationScreen.kt      # Screen 2
│   │   ├── HomeDashboardScreen.kt         # Screen 3
│   │   ├── DigitalBiomarkerScreen.kt      # Screen 4
│   │   ├── MetabolicHealthScreen.kt       # Screen 5 (3D Body Scan)
│   │   ├── MetabolicEchoTimelineScreen.kt # Screen 6 (Curved Wave Timeline)
│   │   ├── TrendAnalyticsScreen.kt        # Screen 7 (7 Day Trend)
│   │   ├── AIInsightAssistantScreen.kt    # Screen 8 (AI Assistant)
│   │   ├── PrivacyScreen.kt               # Screen 9 (Privacy Shield)
│   │   ├── AILearningScreen.kt            # Screen 10 (AI Learning)
│   │   ├── HospitalReportScreen.kt        # Screen 11 (Doctor Report)
│   │   ├── InnovationScreen.kt            # Screen 12 (Twin Compare)
│   │   └── SettingsScreen.kt              # Screen 13 (Settings & Profile)
│   ├── navigation/AppNavigation.kt        # Glass Sidebar Drawer & Theme Toggle
│   └── viewmodel/MetabolicEchoViewModel.kt
└── MainActivity.kt
```

### 2. Live Interactive 9:16 Hackathon Prototype (`/home/user/metabolic-echo-showcase/index.html`)
- Now presented in your viewer!
- Test **all 13 screens**, toggle between Light and Dark themes, slide out the 9:16 mobile drawer (`☰`), click organs on the 3D anatomical body scan, chat live with the AI assistant, and inspect Jetpack Compose Kotlin code directly in your browser.

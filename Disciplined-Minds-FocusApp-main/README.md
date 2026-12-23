# 🧠 BHAVYAM Study Focus

> **Block Distractions. Stay Focused. Achieve More.**

BHAVYAM Study Focus is a modern Android productivity and focus application designed to help you regain control over screen time, eliminate digital distractions, and cultivate deep focus habits.

Built with **100% Kotlin**, **Jetpack Compose**, and **Material Design 3**, it combines strict app blocking, scheduled focus sessions, and smart YouTube productivity analysis with gamification.

---

## 📱 App Screenshots
<img width="200" alt="Locked screen" src="https://github.com/user-attachments/assets/ecc866be-9bdf-475f-bf46-762c7c943a30" />
<img width="200" alt="home_timer screen" src="https://github.com/user-attachments/assets/29fca8a8-1411-418d-9c06-f86f6e3deb92" />
<img width="200" alt="schedule screen" src="https://github.com/user-attachments/assets/a3b6817b-103d-489e-bfd8-1eea7067bc4b" />
<img width="200" alt="manage app lock screen- unlocked" src="https://github.com/user-attachments/assets/2bc54b53-81c8-4816-88ef-63813456461b" />
<img width="200" alt="manage app lock screen- locked" src="https://github.com/user-attachments/assets/b1366d55-cdc9-444a-8092-d8dce5fce91e" />
<img width="200" alt="notification screenshot" src="https://github.com/user-attachments/assets/5e30623b-4ddf-4eb5-a04f-9ce5f2a4f664" />
<img width="200" alt="schedule screen 2" src="https://github.com/user-attachments/assets/4a578347-0b70-421e-b9b7-ea4cffdddf22" />

---

## ✨ Key Features

### ⏱️ 1. Focus Timer Sessions
- **Customizable Durations**: Quick-select presets (30, 60, 90, 120 minutes) with real-time circular countdown.
- **Persistent Background Execution**: Powered by a robust Android Foreground Service (`TimerService`) with real-time notification updates that survive app closures.
- **Quick Extension**: Seamlessly extend active sessions by +15 minutes without interrupting your flow.

### 🔒 2. App Blocking & Distraction Shield
- **Per-App Control**: Select exactly which installed apps to block during focus sessions.
- **Instant Full-Screen Overlay**: Automatically detects when a restricted app is opened (via `UsageStatsManager`) and displays a lock overlay.
- **Motivational Quotes**: Displays rotating inspirational quotes on the lock screen to redirect your focus and keep you motivated.
- **Notification Silencing**: Suppresses incoming notifications from blocked apps during active focus sessions using `NotificationListenerService`.

### 📅 3. Smart Focus Scheduling
- **Automated Focus Hours**: Set recurring schedules for study, work, or bedtime routines.
- **Day & Time Customization**: Choose specific days of the week and start/end times.
- **Reliable Automation**: Employs Android `AlarmManager` exact alarms to automatically start and stop focus sessions.

### 🎥 4. YouTube Productivity Intelligence & Gamification
- **Real-Time Video Analysis**: Uses an Accessibility Service to detect currently playing video titles and channels.
- **Productivity Scoring**: Automatically categorizes content (Educational, Tech, Science, Business vs. Entertainment, Memes, Gaming).
- **Floating Nudge Overlays**: Displays subtle, non-intrusive warnings on distracting videos and encouragement on productive content.
- **Gamification & Analytics**: Earn points for educational watching, maintain learning streaks, unlock achievements, and review daily productivity statistics.

### 🎨 5. Modern UI & Premium Experience
- **Jetpack Compose & Material 3**: Sleek dark aesthetic with smooth gradients, custom canvas accents, and micro-interactions.
- **Dark Mode Support**: Toggle between dark and light themes seamlessly.
- **Clear Permissions Onboarding**: Guides you through granting required Android permissions step-by-step.

---

## 🛠️ Tech Stack & Architecture

- **Language**: [Kotlin](https://kotlinlang.org/) (2.0.21, JVM 17)
- **UI Framework**: [Jetpack Compose](https://developer.android.com/jetpack/compose) with [Material 3](https://m3.material.io/)
- **Architecture**: MVVM (Model-View-ViewModel) + Clean separation of concerns
- **Asynchronous & State**: Kotlin Coroutines & `StateFlow` (`collectAsStateWithLifecycle`)
- **Navigation**: Jetpack Navigation Compose
- **Data Persistence**: Jetpack DataStore Preferences & SharedPreferences with Gson
- **Background Processing**:
  - `TimerService` (Foreground Service for session countdown)
  - `AppBlockService` (Foreground Service for continuous app monitoring & overlay)
  - `YouTubeMonitorService` (Accessibility Service for YouTube content analysis)
  - `NotificationService` (Notification Listener Service)
  - `ScheduleReceiver` & `BootReceiver` (AlarmManager broadcasts & reboot recovery)

---

## 📂 Project Structure

```text
DisciplinedMinds/
├── app/
│   ├── src/main/
│   │   ├── AndroidManifest.xml          # Core services, permissions, and receivers
│   │   ├── java/com/disciplinedminds/
│   │   │   ├── MainActivity.kt          # Main navigation host and bottom bar
│   │   │   ├── applist/                 # App info models and AppBlockService
│   │   │   ├── pref/                    # SharedPreferences & DataStore helpers
│   │   │   ├── timer/                   # TimerService and BootReceiver
│   │   │   ├── ui/
│   │   │   │   ├── applock/             # App locking configuration screen
│   │   │   │   ├── components/          # Reusable Compose UI components & animations
│   │   │   │   ├── home/                # Focus timer dashboard & controls
│   │   │   │   ├── permission/          # Permission onboarding flow
│   │   │   │   ├── schedule/            # Focus schedule creation and management
│   │   │   │   ├── settings/            # App preferences & theme toggles
│   │   │   │   ├── theme/               # Material 3 colors, typography, theme
│   │   │   │   └── youtube/             # YouTube productivity screen & stats
│   │   │   ├── utils/                   # Quote providers, string & app utilities
│   │   │   └── youtube/                 # Accessibility monitor, NLP analyzer & gamification
│   │   └── res/                         # Drawables, layout overlays, and strings
├── gradle/                              # Gradle wrapper and version catalog (libs.versions.toml)
├── build.gradle.kts                     # Root build configuration
└── settings.gradle.kts                  # Project settings
```

---

## 🚀 Getting Started

### Prerequisites
- **Android Studio**: Ladybug (2024.2.1) or newer recommended
- **JDK**: Version 17
- **Android Device / Emulator**: Android 8.0 (API level 26) or higher

### Build & Run
1. **Clone the repository**:
   ```bash
   git clone https://github.com/Shriram2005/Disciplined-Minds-FocusApp.git
   cd Disciplined-Minds-FocusApp
   ```
2. **Open in Android Studio**:
   - Open Android Studio and select **Open**, then choose the project folder.
   - Allow Gradle to sync dependencies automatically.
3. **Run on Device / Emulator**:
   - Select your target device and click **Run** (`Shift + F10`) or execute via Gradle:
     ```bash
     ./gradlew assembleDebug
     ```
4. **Grant Permissions**:
   - Follow the in-app onboarding screen to grant Usage Access, Display Over Other Apps, and optional services.

---

## 📄 License

This project is open-source. Feel free to modify and adapt it for personal productivity and learning.

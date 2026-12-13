<h1 align="center"> Passo a Passo </h1>

<p align="center">
Plan a study task, start a Pomodoro timer, and see how many minutes you spent focusing. <br/>
</p>

<p align="center">
  <a href="https://github.com/GustavoFSCode/PassoAPasso/actions/workflows/android.yml"><img alt="Android CI on main" src="https://github.com/GustavoFSCode/PassoAPasso/actions/workflows/android.yml/badge.svg?branch=main"></a>
  <a href="LICENSE"><img alt="MIT license" src="https://img.shields.io/badge/license-MIT-005BBB"></a>
</p>

<br>

<p align="center">
  <img alt="Passo a Passo showing the study task list, a 25-minute Pomodoro timer, and the session summary" src=".github/banner-passo-a-passo.png" width="100%">
</p>

## 🚀 Technologies

- Kotlin, Android SDK, XML layouts and Material Components
- AndroidX ViewModel, RecyclerView, ListAdapter and DiffUtil
- Room, SQLite, Kotlin Coroutines and Flow
- Gradle, KSP, JUnit 4 and GitHub Actions

## 💻 Project

Team 5 built Passo a Passo for the Programming Fundamentals challenge at Escola Nova Era Tech. The app connects each focus session to a study task. The list shows how many tasks you have completed, while the session summary shows how much time you spent on the selected task.

### Try a study session

The interface is in Brazilian Portuguese. Tap **Nova tarefa**, enter **Resolver lista de Cálculo**, and tap **Salvar**. Choose **Iniciar foco** next to the task, then tap **Iniciar** to start the timer.

After 25 minutes of focus, the timer switches to a 5-minute break and starts another focus period automatically. Tap **Concluir** to mark the task complete and open the summary. For example, after 31 minutes of uninterrupted timer time, the summary shows **26 min de foco**. It counts whole focus minutes and excludes the break.

### Features and applied concepts

- Create tasks, check or uncheck them, and delete them immediately with the trash icon.
- Keep tasks and completion status on the device with Room. The list observes changes through Flow and updates the progress bar.
- Pause and resume the timer with **Pausar** and **Retomar**. The circular indicator tracks the current phase.
- Start another session for the same task or return to the list from the summary.

## ▶️ Running the project

### Prerequisites

- Android Studio with Android SDK Platform 37.0 (`platforms;android-37.0`)
- JDK 25 for the Gradle daemon and the included Gradle 9.6.0 wrapper
- An emulator or device running Android 7.0 (API 24) or later

### Cloning the repository

```bash
git clone https://github.com/GustavoFSCode/PassoAPasso.git
cd PassoAPasso
```

### Android Studio

Open the repository folder, sync Gradle, select your device and run the **app** configuration.

### Terminal

With a device connected, run the following commands to build and install the debug APK. Open **Passo a Passo** from the device's app launcher after installation.

**Windows PowerShell**

```powershell
.\gradlew.bat :app:assembleDebug :app:installDebug
```

**macOS or Linux**

```bash
bash ./gradlew :app:assembleDebug :app:installDebug
```

## 🧪 Tests and continuous integration

The [Pomodoro tests](app/src/test/java/com/gustavofscode/passoapasso/PomodoroTimeTest.kt) cover second rounding, focus and break boundaries, and accumulated focus minutes. These JVM tests leave navigation, visual behavior and on-device persistence to emulator or device checks.

```powershell
.\gradlew.bat :app:testDebugUnitTest
```

```bash
bash ./gradlew :app:testDebugUnitTest
```

Open `app/build/reports/tests/testDebugUnitTest/index.html` for local results. [Android CI](.github/workflows/android.yml) runs on pushes and pull requests to `main`, manual runs and version tags. Successful builds provide a demo APK and SHA-256 checksum. Pushing a new `v*` tag publishes the tested build to GitHub Releases.

## 📦 Demo APK

Download `PassoAPasso-demo.apk` and its `.sha256` file from [GitHub Releases](https://github.com/GustavoFSCode/PassoAPasso/releases). Compare the checksum with the output of `Get-FileHash .\PassoAPasso-demo.apk -Algorithm SHA256` in PowerShell or run `sha256sum -c PassoAPasso-demo.apk.sha256` on Linux.

Open the APK on Android 7.0 or later and follow the installation prompts. This demo uses a debug signature. If a previous build used a different signing key, Android may require you to uninstall it first. **Uninstalling can erase your local tasks.**

## Contributing

Update `main` with `git pull --ff-only`, create a feature branch, and test the affected flow. Use English Conventional Commits such as `feat(tasks): add task editing`. Open a pull request against `main` with testing steps and screenshots for UI changes. Ask a teammate to review it.

## 👤 Authors

- [Gustavo Ferreira](https://github.com/GustavoFSCode) — project setup, task list, Pomodoro, session summary, integration and tests
- [Gabriel](https://github.com/gabrielcustodio01) — Room setup, task entity and initial database operations
- [Geriane](https://github.com/Geriane07) — original [task creation screen](https://github.com/Geriane07/NovaTarefa) and form validation

## 📄 License

Passo a Passo is available under the [MIT License](LICENSE). Dependencies retain their respective licenses.

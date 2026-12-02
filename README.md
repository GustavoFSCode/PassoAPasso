# Passo a Passo

![Passo a Passo prototype showing the task list, task creation, Pomodoro timer, and session summary](.github/banner-passo-a-passo-en-us.png)

Passo a Passo is an Android app for students who want to organize study tasks and focus on one task at a time. Team 5 is developing it for the Programming Fundamentals challenge at Escola Nova Era Tech.

## Planned study flow

1. Add a study task and select it from the task list.
2. Start a Pomodoro cycle with 25 minutes of focus and a 5-minute break.
3. Review the session summary and track completed tasks. Tasks and their completion status will be stored on the device.

## Project status

The current Android build has four screens with starter XML layouts and navigation between them. The banner shows the Google Stitch prototype. Task creation, the working timer, the session results, and local storage are planned features.

| Screen | Activity | Layout |
| --- | --- | --- |
| Task list | `TaskListActivity` | [activity_task_list.xml](app/src/main/res/layout/activity_task_list.xml) |
| New task | `NewTaskActivity` | [activity_new_task.xml](app/src/main/res/layout/activity_new_task.xml) |
| Pomodoro | `PomodoroActivity` | [activity_pomodoro.xml](app/src/main/res/layout/activity_pomodoro.xml) |
| Session summary | `SessionSummaryActivity` | [activity_session_summary.xml](app/src/main/res/layout/activity_session_summary.xml) |

## Run locally

The project uses Kotlin, XML layouts, AndroidX AppCompat, Material Components, and the Gradle Wrapper. Each screen is an Activity, and the app uses Android Intents to move between screens.

1. Clone the repository with `git clone https://github.com/GustavoFSCode/PassoAPasso.git`.
2. Open the cloned folder in Android Studio and let Gradle sync. The build requires Android SDK 37. Install it from SDK Manager if Android Studio prompts you.
3. Select an emulator or connected Android device running Android 7.0 (API 24) or later, then run the `app` configuration.

To build the debug APK and run lint from PowerShell:

```powershell
.\gradlew.bat :app:assembleDebug :app:lintDebug
```

## Contributing

1. Choose a task with the team and update your local branch. Run `git switch main` and then `git pull --ff-only`.
2. Create a branch for your change, for example `git switch -c feat/new-task-screen`.
3. Run the app and check the screen or flow you changed. Record the changes with an English Conventional Commit, for example `feat: add task title validation`.
4. Push your branch and open a pull request targeting `main`. Include what changed, how to test it, and a screenshot or short video for UI changes. Ask a teammate to review it before merging.

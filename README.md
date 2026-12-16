# ARC Agent — Android foundation (0.1.0)

An original Android-native starter project for the private ARC Agent project.

## Current scope
- Kotlin + Jetpack Compose dark interface prototype.
- Home screen, navigation, quick-access tiles, task input placeholder, foundation status.
- GitHub Actions workflow that builds and uploads a debug APK artifact.

## Not implemented yet
The current UI is a prototype, not a functioning autonomous agent. AI inference, voice, live camera, OCR, web search, Android device actions, file tools, memory, and background task execution are not connected yet. The interface labels these as not connected rather than pretending they work.

## Build
Requires JDK 17, Android SDK Platform 35, Android Build Tools 35.0.0, and Gradle 8.9.

```bash
gradle --no-daemon :app:assembleDebug
```

APK: `app/build/outputs/apk/debug/app-debug.apk`

## GitHub Actions
Push this project to a GitHub repository's `main` branch. The workflow at `.github/workflows/android-debug.yml` uses `android-actions/setup-android@v4` and installs Android SDK Platform 35 + Build Tools 35.0.0 through the action. It then builds the debug APK and uploads it as the `arc-agent-debug-apk` artifact. It can also be started manually from Actions → ARC Agent Android Debug APK → Run workflow.

## Initial architecture decision
- App/UI: Kotlin + Jetpack Compose.
- Android-native camera: CameraX (planned).
- OCR: ML Kit Text Recognition (planned).
- Local model engine: evaluate Google ADK Kotlin + LiteRT-LM against llama.cpp Android before integration.
- Background jobs: WorkManager (planned).
- Permissions: Android runtime permissions and Storage Access Framework; no unrestricted device-control promise.

## Safety and privacy
Tool execution must be allowlisted and validated. Sending messages, deleting/overwriting files, publishing, sharing private data, purchases, and consequential settings changes must require user confirmation. No model-generated arbitrary shell commands are executed by this app.

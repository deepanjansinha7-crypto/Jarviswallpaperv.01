# JARVIS Live Wallpaper v0.1

A lightweight Android live wallpaper prototype with a companion activity.

## Target
- Android 10+ (minSdk 29)
- Java / Android SDK
- No Gemini API key or separate AI backend

## Build APK with GitHub Actions
1. Create a new GitHub repository.
2. Upload the contents of this folder (not the enclosing ZIP folder).
3. Commit to the `main` branch.
4. Open the repository's Actions tab.
5. Run `Build JARVIS APK` if it does not start automatically.
6. Download the `JARVIS-debug-APK` artifact from the completed workflow.
7. Extract the artifact ZIP and install `app-debug.apk`.

## Install and use
1. Install the APK on the Android tablet.
2. Open JARVIS.
3. Tap `SET JARVIS LIVE WALLPAPER` and apply it to the home screen.
4. Tap the wallpaper to attempt to invoke the Android system assistant.
5. If Android blocks launching the assistant from the wallpaper service, open the JARVIS app and use its assistant button.

Gemini must already be configured as the tablet's default digital assistant. Android decides which assistant UI appears and whether voice listening starts automatically.

## Important limitations
- This is a first prototype, not a full movie-accurate JARVIS system.
- Wallpaper touch-to-assistant activation is device/OS dependent because Android can restrict activity launches from background services.
- The app does not continuously listen to the microphone.
- The app does not embed Gemini's private UI or use a Gemini API.

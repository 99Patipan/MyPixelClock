# My Pixel Clock

Starter Android project for a minimal clock app and resizable Android RemoteViews widget.

## Requirements
- JDK 17
- Android SDK Platform 35
- Gradle 8.9

## Build locally
```bash
gradle assembleDebug
```
The APK is created at `app/build/outputs/apk/debug/app-debug.apk`.

## Build with GitHub Actions
1. Create a GitHub repository.
2. Upload/push the contents of this folder to the repository root.
3. Open **Actions** and run **Android Debug APK**, or push to `main`.
4. Download the `MyPixelClock-debug` artifact from the workflow run.

## Add the widget
Long-press the Android home screen → Widgets → My Pixel Clock.

## Current starter scope
- Compose-based app preview with Dark/Light toggle, date toggle, 12/24-hour preview, and font-size slider.
- Resizable RemoteViews widget using TextClock.
- GitHub Actions workflow for debug APK.

Note: This is a starter scaffold, not yet the full customization engine. In this first build, app preview controls are not yet persisted to or synchronized with the Home Screen widget. That is the next implementation phase.

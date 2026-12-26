# ArakanMedia — Android TV Starter App

An original, ready-to-run **Android TV** application built with **Kotlin**, **Jetpack Compose**, and **AndroidX Media3 (ExoPlayer)**, pre-configured with your test M3U playlist and custom ArakanMedia branding.

## Default Playlist URL
```
https://nexonic-technologies.github.io/nexonic-iptv/playlists/categories/movies.m3u
```
You can change it anytime in `app/build.gradle.kts` (`DEFAULT_M3U_URL`).

## Features Included
- **M3U Parser (`M3uParser.kt`)** — parses `#EXTINF` names, `tvg-logo`, `group-title`, and optional `#EXTVLCOPT` user-agent/referrer headers.
- **TV-friendly Grid UI (`HomeScreen.kt`)** — D-pad focus highlights (glowing amber border + scale animation), category filter chips, channel logos via Coil, and a Refresh button.
- **Media3 ExoPlayer (`PlayerScreen.kt`)** — full-screen HLS/DASH/MP4 playback with auto-hiding channel overlay, loading indicator, and error retry.
- **Screensaver (`ArakanMediaScreensaver.kt`)** — Android TV `DreamService` featuring the ArakanMedia banner with a slow breathing zoom animation.
- **Branding Assets** — generated launcher icons (`mipmap-*`), Android TV banner (`drawable-xhdpi/tv_banner.png`), logo (`drawable/arakan_logo.jpg`), and widescreen banner (`drawable/arakan_banner.jpg`).

## How to Build & Run
1. Unzip `ArakanMedia-AndroidTV.zip`.
2. Open the `ArakanMedia` folder in **Android Studio** (Ladybug or newer).
3. Wait for Gradle sync to complete (it downloads dependencies automatically).
4. Start an **Android TV Emulator** (or connect an Android TV device with ADB debugging enabled).
5. Click **Run ▶** to install and launch **ArakanMedia**.

### To Build an APK File
In Android Studio: **Build → Build Bundle(s) / APK(s) → Build APK(s)**.
The generated APK will appear in `app/build/outputs/apk/debug/app-debug.apk`.

# MerryWOS

**MerryWOS v0.2 — interactive Android shell prototype**

An AOSP-oriented mobile OS project with a dark graphite / field-beige Merryweather identity. This branch currently ships an Android application prototype, not a bootable operating-system image.

## Implemented in v0.2
- Kotlin + Jetpack Compose home screen and in-app navigation.
- Merryweather SVG branding.
- Merry Files: Android's Storage Access Framework for opening and creating documents; access is granted per document.
- Merry Browser: passes a web address to the user's installed browser. The MerryWOS app itself has no INTERNET permission.
- Merry Calc: local four-operation calculator.
- Merry Phone: opens the Android dialer with a number prepared; does not place calls itself.
- Merry Messages: opens the default SMS application with recipient and draft prepared; does not read or send SMS in the background.
- Settings shortcuts to the real Android Wi-Fi, Bluetooth, display, sound, notification, security and app-permission settings.
- Merry Store: local catalogue that opens the bundled modules.

## Not implemented yet
- This is **not an AOSP ROM, system image, privileged launcher or secure device lock screen**.
- Wi-Fi, Bluetooth, screen lock, notifications, telephony and SMS are delegated to Android's existing system apps/services. MerryWOS does not replace those services.
- Merry Store does not download, verify, install or update APK packages.
- No custom Keyguard, LockSettingsService, Gatekeeper, SystemUI, SELinux policy, kernel, HAL or vendor integration is included.
- Google Play and Google Mobile Services are not included.

## Build and test
The GitHub Actions workflow compiles the debug APK and runs an Android Emulator smoke test. To run locally without Android Studio, see [scripts/run-emulator.sh](scripts/run-emulator.sh) and [docs/BUILDING.md](docs/BUILDING.md). Requirements: JDK 17, Gradle 8.9, Android SDK command-line tools and Android Emulator.

## Branch
Active prototype branch: `v.01`.

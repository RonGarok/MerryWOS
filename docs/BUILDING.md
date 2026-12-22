# Building MerryWOS v0.2

## Requirements
- JDK 17
- Gradle 8.9
- Android SDK Command-line Tools
- Android SDK Platform 35 and Build Tools 35.0.0
- Android Emulator and an API 35 x86_64 Google APIs system image

Android Studio is optional.

## Build and run without Android Studio
1. Install the Android SDK Command-line Tools and Android Emulator.
2. Set `ANDROID_HOME` or `ANDROID_SDK_ROOT` to the SDK root.
3. Install Gradle 8.9 and JDK 17.
4. Run:

```bash
chmod +x scripts/run-emulator.sh
./scripts/run-emulator.sh
```

The script creates a Pixel 2 AVD, builds the debug APK, boots the emulator headlessly, installs the app and checks that its process starts. Remove `-no-window` from the script to show the emulator window.

## What the app currently does
- Merry Files opens Android's document picker for read/create operations.
- Merry Browser delegates URLs to an installed browser.
- Merry Calc performs basic arithmetic locally.
- Merry Phone opens the Android dialer with the entered number.
- Merry Messages opens the default SMS app with a prepared draft.
- Settings opens the corresponding Android system settings pages.
- Merry Store opens the modules bundled in this prototype; package distribution is not implemented.

## AOSP product work still required
This is an Android application emulator test, not a MerryWOS system-image test. A full OS build still needs a pinned AOSP manifest, product makefiles, system packages, device tree, kernel, vendor blobs and firmware. Trusted lock integration requires SystemUI/Keyguard, LockSettingsService, Gatekeeper, hardware-backed credentials, encryption, Verified Boot and SELinux policy review. The target device must be validated independently.

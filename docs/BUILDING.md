# Building the MerryWOS v0.1 prototype

## Requirements
- Android Studio with Android SDK Platform 35 installed.
- JDK 17.
- An Android emulator (API 28 or newer).

## Open and run
1. Clone the repository and checkout branch `v.01`.
2. Open the repository root in Android Studio.
3. Allow Gradle sync to complete.
4. Create an Android Virtual Device.
5. Run the `app` configuration.

The project intentionally does not request the INTERNET permission. Store, Phone and Messages are offline UI placeholders at this stage.

## Next AOSP integration step
This app is a prototype, not an AOSP product. A later milestone must:
- create a pinned AOSP `repo` manifest;
- define a MerryWOS product makefile and product packages;
- integrate the shell as a system/privileged app only where required;
- replace the prototype first-run flow with platform credential UI and LockSettingsService/Gatekeeper integration;
- validate SELinux policy, permissions, CTS behavior and device-specific vendor requirements.


## Command-line emulator (without Android Studio)

Install JDK 17, Gradle 8.9 and the Android SDK Command-line Tools. Set `ANDROID_HOME` or `ANDROID_SDK_ROOT` to the SDK directory, then run:

```bash
chmod +x scripts/run-emulator.sh
./scripts/run-emulator.sh
```

The script installs API 35 platform/build tools and the x86_64 Google APIs emulator image, creates a Pixel 2 virtual device, builds the APK, boots the emulator headlessly, installs MerryWOS and verifies that its process starts. A graphical window is intentionally not required. To see the emulator UI, remove `-no-window` from the script.

This is an Android application emulator, not a full MerryWOS AOSP system image.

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

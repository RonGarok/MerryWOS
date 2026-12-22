# MerryWOS

**MerryWOS v0.1 — shell prototype**

An AOSP-oriented mobile OS concept with a distinct dark graphite / field-beige visual identity. This branch contains the first Android application prototype: a home shell, Settings mock-up, and local placeholders for Store, Messages and Phone.

## Current scope
- Kotlin + Jetpack Compose Android application prototype.
- Merryweather branding and military-inspired typography.
- Graphite, black and field-beige color palette.
- SVG brand asset support through Android WebView.
- Home screen and basic Settings sections.
- Local Store / Messages / Phone placeholder screens.
- No Google applications and no network permission.

## Important limitations
This is **not yet an AOSP ROM, system image, launcher replacement installed by the OS, or secure device lock screen**. Settings controls are prototype UI state only; they do not change Android's actual Wi-Fi, Bluetooth, security or other system services. Messages and Phone are placeholders, not functional SMS or telephony clients.

The Store is a local placeholder, not Google Play. Its catalogue does not download, verify, install or update packages. Google Play Store and Google Mobile Services require separate licensing and compatibility arrangements; they are not included here.

Production device authentication must be integrated with Android's platform credential stack (LockSettingsService / Gatekeeper and the appropriate system UI), not implemented as an ordinary app preference.

## Build and test
The GitHub Actions workflow compiles the debug APK and runs an Android Emulator smoke test. To run locally without Android Studio, see [scripts/run-emulator.sh](scripts/run-emulator.sh) and [docs/BUILDING.md](docs/BUILDING.md). The script requires the Android SDK command-line tools, JDK 17 and Gradle.

## Branch
Active prototype branch: `v.01`.

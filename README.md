# MerryWOS

**MerryWOS v0.1 — shell prototype**

An AOSP-oriented mobile OS concept with a distinct dark graphite / field-beige visual identity. This branch contains the first Android application prototype: a home shell, Settings mock-up, first-run PIN-change demonstration, and local placeholders for Store, Messages and Phone.

## Current scope
- Kotlin + Jetpack Compose Android application prototype.
- Merryweather branding and military-inspired typography.
- Graphite, black and field-beige color palette.
- SVG brand asset support through Android WebView.
- Home screen and basic Settings sections.
- Local Store / Messages / Phone placeholder screens.
- No Google applications and no network permission.
- First-run demo flow: bootstrap code `0000`, then mandatory PIN replacement.

## Important limitations
This is **not yet an AOSP ROM, system image, launcher replacement installed by the OS, or secure device lock screen**. The PIN flow is a UI prototype only; it does not secure Android or store a real device credential. Production device authentication must be integrated with Android's platform credential stack (LockSettingsService / Gatekeeper and the appropriate system UI), not implemented as an ordinary app preference.

The Store is a local placeholder, not Google Play. Google Play Store and Google Mobile Services require separate licensing and compatibility arrangements; they are not included here.

## Build
Open this project in Android Studio (recent stable version), allow Gradle sync, then run the `app` configuration on an Android emulator. See [docs/BUILDING.md](docs/BUILDING.md).

## Branch
Active prototype branch: `v.01`.

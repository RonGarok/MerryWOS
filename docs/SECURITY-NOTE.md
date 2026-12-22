# Security and platform boundary

MerryWOS v0.2 is an ordinary Android application prototype. It is not a trusted operating-system component.

- No in-app PIN or password protects the device.
- The Screen security entry opens Android's own security settings.
- Wi-Fi, Bluetooth, notifications, display, sound and app permissions are handed off to Android Settings.
- Phone and Messages hand off to the default dialer and SMS application. MerryWOS does not request call or SMS permissions.
- Merry Files uses Android's Storage Access Framework and per-document user grants.
- MerryWOS intentionally does not request INTERNET permission. Merry Browser delegates navigation to an external browser.

For a real AOSP product, implement the trusted lock flow in SystemUI/Keyguard and integrate with LockSettingsService, Gatekeeper, hardware-backed credential storage, file-based encryption and Verified Boot. Preserve SELinux enforcing and the Android app sandbox. Never ship a universal default PIN.

The current repository does not contain AOSP platform sources, a product definition, kernel/device tree, vendor blobs or a flashable system image. No app-level imitation should be represented as equivalent security.

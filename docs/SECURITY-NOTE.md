# Security note — prototype status

The current MerryWOS application prototype does not implement a device lock screen or a real device credential flow. It must not be presented as securing the Android device.

- Settings screens are application-level demonstrations and do not control Android's protected system services.
- No PIN or password entered in this prototype protects the device.
- The application does not protect user data, recovery mode, bootloader or Android system.

For a real AOSP build, the lock screen must integrate with Android platform credential services (LockSettingsService, Gatekeeper and the appropriate SystemUI/Keyguard components). Do not ship a universal default PIN. The production first-boot flow should require the owner to create a credential through the trusted system setup flow.

## Platform lock implementation

See [platform/AOSP-INTEGRATION.md](../platform/AOSP-INTEGRATION.md) for the required SystemUI/Keyguard, LockSettingsService, Gatekeeper, hardware-backed credential, encryption and Verified Boot integration. These components are not part of this app repository yet; adding fake app-level equivalents would not secure the device.

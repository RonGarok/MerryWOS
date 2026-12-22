# Security note — first-run code

The prototype demonstrates the requested first-run sequence: temporary code `0000`, followed by a mandatory replacement with a code of at least six digits.

This is **not a real lock screen**:
- The flow exists only inside this demonstration app.
- The replacement code is not persisted as a device credential.
- It does not protect the device, user data, recovery mode, bootloader or Android system.
- The temporary code is intentionally visible in source and must never be treated as a secret.

For a real AOSP build, the lock screen must integrate with Android platform credential services (LockSettingsService, Gatekeeper and the appropriate credential UI). Do not ship a universal default PIN. The production first-boot flow should require the owner to create a credential before completing setup.


## Platform lock implementation

See [platform/AOSP-INTEGRATION.md](../platform/AOSP-INTEGRATION.md) for the required SystemUI/Keyguard, LockSettingsService, Gatekeeper, hardware-backed credential, encryption and Verified Boot integration. These components are not part of this app repository yet; adding fake app-level equivalents would not secure the device.

# Security note — first-run code

The prototype demonstrates the requested first-run sequence: temporary code `0000`, followed by a mandatory replacement with a code of at least six digits.

This is **not a real lock screen**:
- The flow exists only inside this demonstration app.
- The replacement code is not persisted as a device credential.
- It does not protect the device, user data, recovery mode, bootloader or Android system.
- The temporary code is intentionally visible in source and must never be treated as a secret.

For a real AOSP build, the lock screen must integrate with Android platform credential services (LockSettingsService, Gatekeeper and the appropriate credential UI). Do not ship a universal default PIN. The production first-boot flow should require the owner to create a credential before completing setup.

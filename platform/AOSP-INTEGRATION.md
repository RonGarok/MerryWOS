# AOSP platform integration — MerryWOS

## Current state

The repository currently builds an Android application shell. It does **not** contain the AOSP platform source tree, a device product, a kernel, vendor files or a bootable system image. An APK cannot replace Android's system lock screen or safely become the trusted credential authority.

## Lock screen integration target

The production lock implementation must be a platform integration, not an app-level PIN screen:

1. **SystemUI / Keyguard** — own the lock-screen UI, trusted system lifecycle, bouncer and lock-state transitions.
2. **LockSettingsService** — store and manage the user's lock credential using Android's supported credential APIs.
3. **Gatekeeper / Weaver (when supported by the device)** — perform secure credential verification, throttling and hardware-backed protection.
4. **BiometricPrompt / BiometricService** — integrate biometrics through the platform's authentication framework; never implement biometric verification in the launcher.
5. **DevicePolicyManager and user lifecycle** — respect enterprise policy, multi-user behavior, recovery and credential reset semantics.
6. **SELinux, Verified Boot and rollback protections** — keep enforcing and validate the full boot chain.

## Security requirements

- Never ship a universal initial PIN or a reusable setup code.
- First boot must require the device owner to create a credential through the trusted system flow.
- Never store a PIN, password, credential hash or recovery secret in the MerryWOS app, SharedPreferences, logs, CI artifacts or Git.
- Do not weaken retry throttling, lockout, encryption-at-rest or secure hardware requirements to make the UI easier.
- A locked UI alone is not data protection: validate file-based encryption and the credential-encrypted storage lifecycle.

## What is needed before implementing the platform patch

- Pin an AOSP manifest/release and fetch the actual platform source.
- Define a supported build host and build target.
- Add a MerryWOS product/device tree and SystemUI overlay/customization.
- Confirm the exact Android release APIs and service implementation before changing framework code.
- For a physical device, obtain its supported device tree, kernel source, vendor blobs, firmware and bootloader-unlock path.

Until those prerequisites exist, the emulator or phone's native Android lock remains the only real lock. The app prototype deliberately does not pretend otherwise.

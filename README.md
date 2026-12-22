# MerryWOS

**MerryWOS — Android-based mobile operating system**

MerryWOS is being developed as a real Android ROM for the Xiaomi 17 (codename pudding), not as an APK or a PC operating system.

## Initial platform

- Phone: Xiaomi 17 (pudding)
- SoC: Qualcomm SM8850 / Snapdragon 8 Elite Gen 5
- Architecture: ARM64
- Android base: LineageOS 24.0 (Android 17), which currently has a community device tree for this phone
- Kernel: the Xiaomi 17 community's GKI Android 16 6.12 kernel prebuilts, DTBs and matching vendor modules
- Build product: merrywos_pudding

The device-specific work is maintained by the Xiaomi 17 community. MerryWOS consumes that work through a local manifest; it does not pretend to have independently written the phone's kernel, drivers or vendor HALs.

## Repository status

This branch contains the first phone-specific ROM build scaffold:
- a local manifest for the Xiaomi 17 device tree, common SM8850 tree, kernel prebuilts and required vendor repositories;
- a MerryWOS product definition inheriting the LineageOS device configuration;
- Linux/WSL2 build scripts;
- ROM build documentation and source-validation CI.

**The MerryWOS ROM has not yet been built or boot-tested.** A successful source validation or APK build is not proof of a working ROM. The old app directory is an optional UI prototype and is not the operating system.

## Build

Read docs/BUILDING.md. Build on Linux or inside WSL2's Linux filesystem. The first source sync and compilation require a large amount of disk space, RAM and time.

The build is based on the Xiaomi 17 community's LineageOS 24.0 device support. That support is itself marked as in testing; several hardware features remain untested. Keep the phone's exact regional model and stock firmware aligned with the device-tree documentation before attempting any installation.

## Dual boot

A conventional MerryWOS ROM build does not create a dual-boot manager. Dual boot on the Xiaomi 17 is a separate boot-chain and partition-layout project and is not claimed to work. No flashing or bootloader modification should be attempted based on this scaffold.

## Project direction

1. Reproduce the upstream Xiaomi 17 ROM build.
2. Build the MerryWOS product and verify the resulting package.
3. Boot-test on a supported test device with a documented recovery path.
4. Integrate MerryUI and MerrySystem into Android as real platform components.
5. Investigate dual-boot feasibility separately, only after the normal ROM is stable.

Active development branch: v.01.

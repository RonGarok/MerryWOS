# Building MerryWOS for Xiaomi 17

## Target

- Device: Xiaomi 17
- Codename: pudding
- SoC: Qualcomm SM8850 / Snapdragon 8 Elite Gen 5
- Architecture: ARM64
- Android base: LineageOS 24.0 (Android 17)
- Kernel package: upstream GKI Android 16 6.12 kernel, matching DTBs and vendor modules
- Product: merrywos_pudding

The device tree and kernel integration are maintained by the Xiaomi 17 community. Its upstream project reports that LineageOS 24.0 runs on-device, but is still in testing. MerryWOS has not yet completed its own build or boot test.

## Host requirements

Use a supported 64-bit Linux environment. On Windows, use WSL2 with Ubuntu. Keep the source checkout inside the WSL Linux filesystem (for example, under ~/android), not on /mnt/c; the source tree contains many files and building from a Windows-mounted directory is substantially slower.

Prepare Git, Git LFS, Python 3, Google's repo tool, the JDK version required by the selected LineageOS 24.0 branch, and the packages listed by the official LineageOS build-preparation documentation.

Plan for several hundred GB of free storage and substantial RAM. The first sync and compilation can take many hours. Do not start if the host cannot provide enough free space.

## Build on Linux / WSL2

From a clone of this MerryWOS repository:

    chmod +x scripts/build-rom.sh
    ./scripts/build-rom.sh

Optional environment variables:

    AOSP_DIR="$HOME/android/merrywos-pudding" JOBS=8 ./scripts/build-rom.sh

The script initializes LineageOS 24.0, installs the Xiaomi 17 local manifest, synchronizes device/kernel/vendor repositories, installs the MerryWOS product definition, selects merrywos_pudding-cp2a-userdebug and runs the ROM build.

On Windows PowerShell, run scripts/build-rom.ps1. This requires WSL2 with Ubuntu and the repository visible inside WSL.

The package and partition images are left in:

    $AOSP_DIR/out/target/product/pudding/

## Hardware / firmware matching

The device tree depends on proprietary vendor files and a matching stock firmware base. The upstream Xiaomi 17 instructions identify a specific firmware build and note regional differences. Before using any resulting package, verify the exact phone model (EEA, Global or China), its installed firmware build, and the current device-tree requirements. Do not mix vendor blobs from different regions or firmware generations.

The selected kernel is the upstream pudding/android16-6.12 variant. The upstream 6.18 kernel is described as still having a rare wake-from-sleep hang, so it is deliberately not selected here.

## What this build does not do

- It does not create a dual-boot menu or preserve two independently bootable ROMs.
- It does not unlock the bootloader, repartition the phone or flash anything.
- It does not yet replace LineageOS SystemUI, Launcher, Settings or core services with finished MerryWOS components.
- It does not prove that the resulting package boots; a successful compile must be followed by controlled boot testing.

Do not attempt installation on a daily-use phone until the exact regional firmware, boot chain, recovery procedure and build output have been independently verified.

## APK prototype

The app/ Gradle project is an earlier interface prototype only. Its APK workflow is separate from the phone ROM build and is not the MerryWOS operating system.

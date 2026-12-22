# Building MerryWOS for Xiaomi 17

## Target

- Device: Xiaomi 17
- Codename: pudding
- SoC: Qualcomm SM8850 / Snapdragon 8 Elite Gen 5
- Architecture: ARM64
- Android base: LineageOS 24.0 (Android 17)
- Kernel package: upstream GKI Android 16 6.12 kernel, matching DTBs and vendor modules
- Product: merrywos_pudding
- Build target: merrywos_pudding-cp2a-userdebug

The device tree and kernel integration are maintained by the Xiaomi 17 community. Its upstream project reports that LineageOS 24.0 builds and runs on-device, but is still in testing. MerryWOS has not yet completed its own ROM build or boot test.

## Host requirements

Use a supported 64-bit Linux environment. On Windows, use WSL2 with Ubuntu. Keep the AOSP source checkout inside the WSL Linux filesystem (for example, under ~/android), not on /mnt/c. The script rejects a source checkout on a Windows-mounted filesystem.

Install Git, Git LFS, Python 3, Google's repo tool, the JDK version required by the selected LineageOS 24.0 branch, and the packages listed by the official LineageOS build-preparation documentation.

Plan for several hundred GB of free storage and substantial RAM. The first sync and compilation can take many hours. The build script warns when less than 250 GB is free, but that warning is not a guarantee that the build will fit.

## Build on Linux / WSL2

From a clone of this MerryWOS repository:

    chmod +x scripts/build-rom.sh
    ./scripts/build-rom.sh

Optional environment variables:

    AOSP_DIR="$HOME/android/merrywos-pudding" JOBS=8 ./scripts/build-rom.sh

On Windows PowerShell, run scripts/build-rom.ps1. This requires WSL2 with Ubuntu and the repository visible to WSL. The Android source tree itself is created under the WSL Linux home directory by default.

The script:
1. Initializes LineageOS 24.0 if the AOSP checkout does not exist.
2. Installs the Xiaomi 17 local manifest and synchronizes device, kernel and vendor repositories.
3. Copies the MerryWOS product definition into the source tree.
4. Selects merrywos_pudding-cp2a-userdebug and verifies that PRODUCT_NAME resolves to merrywos_pudding.
5. Runs the upstream ROM build target, m bacon.
6. Fails unless a ROM ZIP is present in out/target/product/pudding.

The package and partition images are left in:

    $AOSP_DIR/out/target/product/pudding/

## Hardware / firmware matching

The upstream Xiaomi 17 device-tree instructions currently identify HyperOS OS3.0.335.0.XPCEUXM as the firmware base for the proprietary files used by this device setup. The product fingerprint in the upstream device tree identifies the Global model, while the firmware build suffix above is EEA. Verify the exact regional phone model and current firmware against the upstream device-tree README before using any build output. Do not mix vendor blobs from different regions or firmware generations.

The selected kernel is the upstream pudding/android16-6.12 variant. The upstream project uses it for its current ROM builds; the 6.18 variant is still in testing.

## What this build does not do

- It does not create a dual-boot menu or preserve two independently bootable ROMs.
- It does not unlock the bootloader, repartition the phone or flash anything.
- It does not yet replace LineageOS SystemUI, Launcher, Settings or core services with finished MerryWOS components.
- A successful compilation does not prove that the package boots or that phone functions work.

Do not attempt installation on a daily-use phone until the exact regional firmware, boot chain, recovery procedure and build output have been independently verified.

## APK prototype

The app/ Gradle project is an earlier interface prototype only. Its APK workflow is separate from the phone ROM build and is not the MerryWOS operating system.

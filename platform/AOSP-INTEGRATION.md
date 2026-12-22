# MerryWOS Android platform integration

## Device target

MerryWOS targets the Xiaomi 17 (pudding), ARM64, Qualcomm SM8850. The first ROM baseline uses LineageOS 24.0 (Android 17) because the available community device tree and vendor integration are maintained against that branch.

## Kernel strategy

Do not invent a generic kernel for the phone. The selected upstream device configuration packages the Xiaomi 17 GKI Android 16 6.12 kernel, matching GKI modules, stock DTBs/DTBO and vendor modules. The upstream 6.18 source-built variant is still under test and documents a wake-from-sleep issue, so it is not selected for the initial build.

Kernel, DTBs, vendor modules and proprietary firmware components must remain a matched set. Never mix kernel modules built against a different KMI or vendor firmware generation.

## Device manifest

manifests/pudding.xml pins the Xiaomi 17 device tree, common SM8850 tree, kernel prebuilts, vendor files, MIUI camera package, Xiaomi hardware extensions and Dolby integration to the upstream branches used by the community's LineageOS 24.0 build.

The upstream community README currently reports that the ROM runs with SELinux enforcing, but labels the work as in testing. It lists some working features and explicitly leaves calls/mobile data, GPS, NFC and sensors untested. MerryWOS must repeat its own validation; upstream results are not MerryWOS test results.

## MerryWOS product

device/merrywos/pudding inherits the upstream lineage_pudding product and changes the visible product identity. It intentionally retains the upstream device fingerprint and vendor properties because stock vendor components may validate them.

This is only the first product layer. It does not yet contain a custom MerrySystem, SystemUI, launcher, lock screen or settings implementation.

## Platform roadmap

1. Reproduce the upstream ROM build without local changes.
2. Build the MerryWOS product layer and compare its output with the upstream baseline.
3. Boot-test on a dedicated supported test device and validate radio, cameras, fingerprint, sensors, power management, encryption and OTA behavior.
4. Integrate MerryHome, MerryUI and MerrySettings as platform components.
5. Integrate MerrySystem services using Android's supported framework and Binder interfaces.
6. Preserve SELinux enforcing, app sandboxing, Verified Boot, rollback protection and security updates.
7. Evaluate dual boot only as a separate project after a stable normal boot is established.

## Security and release policy

- No universal PIN, hidden credentials or secrets in source control.
- No disabling SELinux or Verified Boot to make a build boot.
- Keep proprietary blobs and their source firmware version documented.
- Do not publish a release as stable until the exact model/region and all critical hardware paths have been tested.
- A ROM build is not a dual-boot implementation.

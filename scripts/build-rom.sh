#!/usr/bin/env bash
set -Eeuo pipefail

ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
AOSP_DIR="${AOSP_DIR:-$HOME/android/merrywos-pudding}"
JOBS="${JOBS:-$(nproc)}"
BASE_MANIFEST="https://github.com/LineageOS/android.git"
BASE_BRANCH="lineage-24.0"
LUNCH_TARGET="merrywos_pudding-cp2a-userdebug"
PRODUCT_NAME="merrywos_pudding"

die() {
  printf 'ERROR: %s\n' "$*" >&2
  exit 1
}

for tool in git python3 repo git-lfs; do
  command -v "$tool" >/dev/null 2>&1 || die "Missing required tool: $tool. Install the Android build prerequisites first."
done

git lfs version >/dev/null 2>&1 || die "Git LFS is installed but unavailable."
[[ "$JOBS" =~ ^[1-9][0-9]*$ ]] || die "JOBS must be a positive integer."

mkdir -p "$AOSP_DIR"
AOSP_DIR="$(cd "$AOSP_DIR" && pwd)"
case "$AOSP_DIR" in
  /mnt/*) die "AOSP_DIR is on a Windows-mounted filesystem. Use the WSL Linux filesystem, e.g. ~/android/merrywos-pudding." ;;
esac

AVAILABLE_GB="$(df -BG --output=avail "$AOSP_DIR" | tail -n 1 | tr -dc '0-9')"
if [[ -n "$AVAILABLE_GB" && "$AVAILABLE_GB" -lt 250 ]]; then
  printf 'WARNING: only %s GB free. The Android source tree and build usually need several hundred GB.\n' "$AVAILABLE_GB" >&2
fi

cd "$AOSP_DIR"

if [[ ! -d .repo ]]; then
  repo init -u "$BASE_MANIFEST" -b "$BASE_BRANCH" --git-lfs
else
  printf 'Using existing repo checkout: %s\n' "$AOSP_DIR"
fi

mkdir -p .repo/local_manifests
install -m 0644 "$ROOT/manifests/pudding.xml" .repo/local_manifests/merrywos-pudding.xml

printf '\n== Syncing LineageOS 24.0 and Xiaomi 17 sources ==\n'
repo sync -c --no-tags --git-lfs -j"$JOBS"

printf '\n== Installing MerryWOS product files ==\n'
mkdir -p device/merrywos/pudding
install -m 0644 "$ROOT/device/merrywos/pudding/AndroidProducts.mk" device/merrywos/pudding/AndroidProducts.mk
install -m 0644 "$ROOT/device/merrywos/pudding/merrywos_pudding.mk" device/merrywos/pudding/merrywos_pudding.mk

printf '\n== Configuring build ==\n'
source build/envsetup.sh
lunch "$LUNCH_TARGET"

ACTUAL_PRODUCT="$(get_build_var PRODUCT_NAME)"
[[ "$ACTUAL_PRODUCT" == "$PRODUCT_NAME" ]] || die "Lunch selected PRODUCT_NAME='$ACTUAL_PRODUCT', expected '$PRODUCT_NAME'. Check AndroidProducts.mk and merrywos_pudding.mk."

printf '\n== Building MerryWOS ROM (%s) ==\n' "$ACTUAL_PRODUCT"
m -j"$JOBS" bacon

PRODUCT_OUT="$AOSP_DIR/out/target/product/pudding"
[[ -d "$PRODUCT_OUT" ]] || die "Product output directory was not created: $PRODUCT_OUT"

printf '\n== Build outputs ==\n'
find "$PRODUCT_OUT" -maxdepth 1 -type f \\( -name '*.zip' -o -name 'recovery.img' -o -name 'boot.img' -o -name 'vendor_boot.img' \\) -printf '%f  %k KB\n' | sort

ROM_ZIP="$(find "$PRODUCT_OUT" -maxdepth 1 -type f -name '*.zip' -print -quit)"
[[ -n "$ROM_ZIP" ]] || die "No ROM ZIP found. Inspect the build output; do not treat this build as successful."

printf '\nROM package: %s\n' "$ROM_ZIP"
printf 'This is a Xiaomi 17 (pudding) ROM package. It does not implement dual boot.\n'

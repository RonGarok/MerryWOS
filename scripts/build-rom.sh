#!/usr/bin/env bash
set -Eeuo pipefail

ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
AOSP_DIR="${AOSP_DIR:-$HOME/android/merrywos-pudding}"
JOBS="${JOBS:-$(nproc)}"
BASE_MANIFEST="https://github.com/LineageOS/android.git"
BASE_BRANCH="lineage-24.0"

die() {
  printf 'ERROR: %s\n' "$*" >&2
  exit 1
}

for tool in git python3 repo git-lfs; do
  command -v "$tool" >/dev/null 2>&1 || die "Missing required tool: $tool"
done

git lfs version >/dev/null 2>&1 || die "Git LFS is installed but unavailable."

mkdir -p "$AOSP_DIR"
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
lunch merrywos_pudding-cp2a-userdebug

printf '\n== Building MerryWOS ROM ==\n'
m -j"$JOBS" bacon

PRODUCT_OUT="$AOSP_DIR/out/target/product/pudding"
[[ -d "$PRODUCT_OUT" ]] || die "Product output directory was not created: $PRODUCT_OUT"

printf '\n== Build outputs ==\n'
find "$PRODUCT_OUT" -maxdepth 1 -type f \( -name '*.zip' -o -name 'recovery.img' -o -name 'boot.img' -o -name 'vendor_boot.img' \) -printf '%f  %k KB\n' | sort

if ! find "$PRODUCT_OUT" -maxdepth 1 -type f -name '*.zip' -print -quit | grep -q .; then
  die "No ROM ZIP found. Inspect the build output; do not treat this build as successful."
fi

printf '\nROM package(s) are in: %s\n' "$PRODUCT_OUT"
printf 'This build is for Xiaomi 17 (pudding). It is not a dual-boot package.\n'

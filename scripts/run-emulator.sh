#!/usr/bin/env bash
set -euo pipefail

SDK_ROOT="${ANDROID_SDK_ROOT:-${ANDROID_HOME:-$HOME/Android/Sdk}}"
export ANDROID_HOME="$SDK_ROOT"
export ANDROID_SDK_ROOT="$SDK_ROOT"
export PATH="$SDK_ROOT/platform-tools:$SDK_ROOT/emulator:$SDK_ROOT/cmdline-tools/latest/bin:$PATH"

command -v sdkmanager >/dev/null || { echo "Android command-line tools are missing from $SDK_ROOT" >&2; exit 1; }
command -v avdmanager >/dev/null || { echo "avdmanager is missing; install Android command-line tools." >&2; exit 1; }
command -v emulator >/dev/null || { echo "Android Emulator binary is missing." >&2; exit 1; }
command -v adb >/dev/null || { echo "ADB is missing." >&2; exit 1; }
command -v gradle >/dev/null || { echo "Gradle is missing. Install Gradle 8.9 or use Android Studio's bundled Gradle only if desired." >&2; exit 1; }

sdkmanager "platforms;android-35" "build-tools;35.0.0" "platform-tools" "emulator" "system-images;android-35;google_apis;x86_64"
yes | sdkmanager --licenses >/dev/null 2>&1 || true

AVD_NAME="merrywos-api35"
if ! avdmanager list avd | grep -q "Name: $AVD_NAME"; then
  echo "no" | avdmanager create avd --force -n "$AVD_NAME" -k "system-images;android-35;google_apis;x86_64" -d pixel_2
fi

gradle --no-daemon assembleDebug
emulator -avd "$AVD_NAME" -no-window -no-audio -no-boot-anim -gpu swiftshader_indirect -no-snapshot &
EMU_PID=$!
cleanup() { kill "$EMU_PID" >/dev/null 2>&1 || true; }
trap cleanup EXIT

adb wait-for-device
for attempt in $(seq 1 90); do
  BOOTED="$(adb shell getprop sys.boot_completed 2>/dev/null | tr -d '\r')"
  [ "$BOOTED" = "1" ] && break
  sleep 2
done
[ "$(adb shell getprop sys.boot_completed | tr -d '\r')" = "1" ] || { echo "Emulator did not finish booting." >&2; exit 1; }

adb install -r app/build/outputs/apk/debug/app-debug.apk
adb shell am start -n com.merrywos.shell/.MainActivity
sleep 5
adb shell pidof com.merrywos.shell >/dev/null
echo "MerryWOS launched successfully on the headless Android emulator."

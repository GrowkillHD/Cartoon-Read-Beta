#!/usr/bin/env bash
set -euo pipefail

./gradlew --no-daemon :app:assembleDebug
adb install -r app/build/outputs/apk/debug/app-x86_64-debug.apk
adb shell pm clear app.cartoonread.dev
adb logcat -c
adb shell monkey -p app.cartoonread.dev -c android.intent.category.LAUNCHER 1

started=false
for attempt in $(seq 1 45); do
  if adb shell pidof app.cartoonread.dev | tr -d '\r' | grep -q '[0-9]'; then
    started=true
    break
  fi
  sleep 1
done
if [ "$started" != true ]; then
  echo "::error::The app did not stay running after clearing its data."
  adb logcat -d -v threadtime
  exit 1
fi

sleep 15
if ! adb shell pidof app.cartoonread.dev; then
  echo "::error::The app exited after its first clean-data launch."
  adb logcat -d -v threadtime
  exit 1
fi
crash_log=$(adb logcat -d -b crash)
if echo "$crash_log" | grep -q 'FATAL EXCEPTION'; then
  echo "$crash_log"
  exit 1
fi
activity_state=$(adb shell dumpsys activity activities)
if ! echo "$activity_state" | grep -q 'app.cartoonread.dev'; then
  echo "::error::The app is not present in the foreground activity stack."
  echo "$activity_state"
  adb logcat -d -v threadtime
  exit 1
fi

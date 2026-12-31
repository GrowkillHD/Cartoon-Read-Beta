# Cartoon Read Beta

**Cartoon Read** is an Android manga and comic reader based on [Mihon](https://github.com/mihonapp/mihon). This repository contains the separately signed Beta 2 build.

[![Latest Beta](https://img.shields.io/github/v/release/GrowkillHD/Cartoon-Read-Beta?include_prereleases&label=latest%20beta)](https://github.com/GrowkillHD/Cartoon-Read-Beta/releases)
[![Build Beta APK](https://github.com/GrowkillHD/Cartoon-Read-Beta/actions/workflows/build-beta2-apk.yml/badge.svg)](https://github.com/GrowkillHD/Cartoon-Read-Beta/actions/workflows/build-beta2-apk.yml)
[![Validate](https://github.com/GrowkillHD/Cartoon-Read-Beta/actions/workflows/validate-feature-branch.yml/badge.svg)](https://github.com/GrowkillHD/Cartoon-Read-Beta/actions/workflows/validate-feature-branch.yml)

## Latest beta: v1.2.1

The v1.2.1 release focuses on consistent app identity, creator badge styling, and performance instrumentation.

- Standardizes the app identity on the loading screen, More screen, and About screen:
  - **Name:** Cartoon Read
  - **Version:** (Beta) v1.2.1
  - **Creator:** GrowkillHD
- Uses a verified-style badge for the creator, matching the existing Mihon verified badge treatment.
- Expands the Baseline Profile journey to include the Library tab.
- Adds a repeatable frame-timing benchmark for the More screen, so scrolling and navigation performance can be measured rather than guessed.
- Keeps release builds optimized with R8 and the app's existing Baseline Profile integration.

See [v1.2.1 release notes](release-notes/v1.2.1.md) and the [Releases page](https://github.com/GrowkillHD/Cartoon-Read-Beta/releases).

## Download and install

1. Open the [Beta Releases page](https://github.com/GrowkillHD/Cartoon-Read-Beta/releases).
2. Download the APK that matches your device:
   - `arm64-v8a`: most modern Android phones and tablets.
   - `armeabi-v7a`: older 32-bit ARM devices.
   - `universal`: broad compatibility; larger file.
3. Install the APK. Android may ask you to allow installation from the app or browser you used to download it.

The beta uses its own application ID and beta signing key, so it installs separately from the stable app. Beta updates must come from this beta release channel and use the matching signing key.

## Performance and validation

Performance changes are approached with repeatable measurements:

- The release build enables R8 minification and resource shrinking.
- The app already packages Baseline Profiles; the generator covers core navigation and the Library tab.
- The Macrobenchmark module includes startup measurements and a More-screen frame-timing scenario.
- Use a physical Android device for representative frame-time comparisons. Emulators are useful for functional checks but are not reliable substitutes for real-device performance measurements.

The project validation workflow runs Gradle checks and a clean-data startup smoke test. A successful APK build alone does not mean every runtime scenario has been validated; check the Actions results for the exact commit before treating a release as fully validated.

## Sources and content

The app ships without bundled sources or comic content. Add a compatible extension repository in **More → Settings → Browse → Extension stores**.

## Project and credits

- App creator: [GrowkillHD](https://github.com/GrowkillHD)
- Upstream project: [Mihon](https://github.com/mihonapp/mihon)
- License: Apache License 2.0. See [LICENSE](LICENSE) and [NOTICE](NOTICE).

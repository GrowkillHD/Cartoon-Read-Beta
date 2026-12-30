# Cartoon Read Beta

This repository is the separate beta build of Cartoon Read.

## Download a beta APK

1. Open the **Releases** page.
2. Download the `CartoonRead-Beta-...-arm64-v8a.apk` asset for most modern Android phones.
3. Install it normally. The beta package uses a separate application ID, so it can be installed alongside the stable app.

The GitHub Actions workflow runs the project checks, builds the beta APKs, and publishes them as prereleases in this repository only. It does not publish to the stable Cartoon Read repository.

## Signing

The beta build does not contain or use the production signing key. It uses Gradle's automatically generated debug signing key. Beta updates are signed with that beta key and are separate from stable-app updates.

## Sources and content

Like Mihon, the app ships with no sources or content. Add an extension repository in **More > Settings > Browse > Extension stores**.

## Credits and license

Apache License 2.0, see [LICENSE](LICENSE) and [NOTICE](NOTICE).

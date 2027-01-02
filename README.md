# AITHER Android

Native Android application foundation for AITHER.

## Project identity

- App name: AITHER
- Application ID / package: `com.aithergroup.aither`
- Language: Kotlin
- UI: Jetpack Compose + Material 3
- Architecture direction: feature-oriented MVVM / Clean Architecture
- CI build: GitHub Actions

## Current status

This is the initial native Android scaffold. It includes the Gradle project, a Compose theme, a starter home screen, and a GitHub Actions workflow that builds debug and release APK artifacts in the cloud.

The chat composer is currently a UI placeholder. Authentication, AI requests, model selection, attachments, conversation history, subscriptions, and backend integrations are not yet implemented. Do not publish this starter build as the finished AITHER app.

## Build from GitHub using a phone

1. Create a private GitHub repository named `AITHER-ANDROID`.
2. Upload the contents of this ZIP to the repository root (not the ZIP file itself).
3. Commit the files to the `main` branch.
4. Open the repository's **Actions** tab.
5. Select **AITHER Android Build** and wait for the workflow to finish.
6. Open the completed workflow run and download the `aither-android-apks` artifact.

GitHub Actions runs Gradle and the Android SDK on its hosted Linux runner; Android Studio is not required on your phone for this cloud build.

## APK signing

The workflow currently produces an unsigned release APK. A distributable release must be signed with a private release keystore. Keep the keystore and passwords out of Git and configure them as GitHub Actions secrets before preparing an APKPure or Play Store release. Never share the keystore publicly.

## Backend architecture decision

The Android client is native and does not load the AITHER website. Vercel is not required to render or run the Android UI. However, AI provider credentials and privileged operations must stay on a trusted server. AITHER will need a secured backend API; we can implement and deploy our own backend before connecting the chat features. Supabase can remain the authentication/database/storage service if retained in the final architecture.

## Package identity warning

The release application ID is `com.aithergroup.aither`. The debug build uses the suffix `.debug` so it can be installed alongside a release build.


## Alpha UI preview

The native Compose shell includes Home, Voice preview, and Profile tabs. Chat submission currently displays a local preview notice; it does not call an AI backend. Voice controls are UI-only and do not access the microphone or speech services. Guest exploration is available without sign-in.

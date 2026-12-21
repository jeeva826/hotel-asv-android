# Hotel ASV

Fresh Native Android starter project for an offline-first hotel billing application.

## Stack
- Kotlin + Jetpack Compose
- Material 3
- Room dependency included for local database implementation
- GitHub Actions debug APK workflow

## Build an APK
The workflow runs on pushes to `main` and can also be started manually:
1. Open the repository's **Actions** tab.
2. Select **Build Hotel ASV APK**.
3. Open the latest successful run.
4. Download the `hotel-asv-debug-apk` artifact.

Application ID: `com.hotelasv.app`

## Current status
This is the initial dashboard scaffold only. Billing, customer management, food catalogue, order persistence, reports and receipt sharing are not implemented yet.

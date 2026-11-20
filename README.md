<p align="center">
  <img src="docs/logo.png" alt="DatePlan logo" width="110">
</p>

<h1 align="center">DatePlan</h1>

<p align="center">
  <b>Plan, live and remember moments together.</b><br>
  A mobile app for couples, built with Kotlin Multiplatform and Compose Multiplatform.
</p>

<p align="center">
  <a href="https://github.com/DatePlanApplication/DatePlan/actions/workflows/main.yml"><img alt="Build" src="https://github.com/DatePlanApplication/DatePlan/actions/workflows/main.yml/badge.svg"></a>
  <img alt="Kotlin" src="https://img.shields.io/badge/Kotlin-2.4-7F52FF?logo=kotlin&logoColor=white">
  <img alt="Compose Multiplatform" src="https://img.shields.io/badge/Compose%20Multiplatform-1.12-4285F4?logo=jetpackcompose&logoColor=white">
  <img alt="Platforms" src="https://img.shields.io/badge/Android-stable-3DDC84?logo=android&logoColor=white">
  <img alt="iOS" src="https://img.shields.io/badge/iOS-experimental-lightgrey?logo=apple&logoColor=white">
  <a href="./LICENSE"><img alt="License" src="https://img.shields.io/badge/license-PolyForm%20Noncommercial-orange"></a>
</p>

<p align="center">
  <a href="https://play.google.com/store/apps/details?id=mayckgomes.com.dateplan">Google Play</a> ·
  <a href="https://dateplanapp.netlify.app">Website</a> ·
  <a href="./README.pt-BR.md">Português</a> ·
  <a href="https://github.com/DatePlanApplication">Organization</a>
</p>

---

DatePlan gives a couple **one private place** for their relationship: plan the next date,
keep the memories that matter and see how many days you have been together.
It works offline, speaks 7 languages and talks to its own REST backend
([`dateplan-api-v2`](https://github.com/DatePlanApplication/dateplan-api-v2)).

<!-- TODO: add screenshots in docs/screenshots and show them here, for example:
<p align="center">
  <img src="docs/screenshots/home.png" width="22%">
  <img src="docs/screenshots/relationship.png" width="22%">
</p>
-->

## Contents

[Features](#features) · [Status](#status) · [Tech stack](#tech-stack) · [Architecture](#architecture) ·
[Project structure](#project-structure) · [Getting started](#getting-started) · [Configuration](#configuration) ·
[iOS](#ios-experimental) · [Contributing](#contributing) · [License](#license)

## Features

- **Dates:** create, edit and delete dates with category icons, a warning for two dates on the same day and reminders before they happen.
- **Relationship:** link two accounts with an invite (send, accept or decline), see the start date and the **days together**, and end the relationship.
- **Memories:** record, edit and revisit important moments.
- **Home-screen widget (Android):** days together at a glance, built with Glance.
- **Offline first:** everything is cached locally; the app tells *no internet* apart from *server unavailable*.
- **Accounts:** email and password or Google sign-in, automatic login, edit name and password, delete account.
- **Personalization:** light, dark or system theme and a configurable reminder time.
- **7 languages:** English, Portuguese, Spanish, French, Italian, Japanese and Hindi.

## Status

| Platform | State |
|---|---|
| Android (min SDK 24) | Stable, live on Google Play |
| iOS | Experimental: the shared UI runs; ads, push notifications, local reminders, the widget and Google sign-in are not implemented yet |

## Tech stack

| Area | Technology |
|---|---|
| Language and UI | Kotlin 2.4 · Compose Multiplatform 1.12 · Material 3 |
| Navigation | Navigation Compose |
| Dependency injection | Koin |
| Networking | Ktor 3.6 (bearer auth with refresh-token rotation, timeouts, content negotiation) · CIO on Android, Darwin on iOS |
| Local data | SQLDelight 2.3 (offline cache) · Multiplatform Settings · KSafe (encrypted credentials) |
| Android only | Firebase (Auth, Cloud Messaging, Crashlytics, Performance) · AdMob · Glance widget · WorkManager and AlarmManager · Credential Manager (Google sign-in) · Coil (GIF) |
| Build | Gradle (Kotlin DSL) · Android Gradle Plugin 9 |
| CI | GitHub Actions (debug APK) |

## Architecture

MVVM with `StateFlow`, use cases and a *cache first, then network* data flow.

```mermaid
flowchart LR
    UI["Compose screens"] --> VM["ViewModels<br/>(StateFlow)"]
    VM --> UC["Use cases"]
    UC --> Repo["Repositories"]
    Repo --> DB[("SQLDelight<br/>local cache")]
    Repo --> API["Ktor API clients"]
    API -->|HTTPS + JWT| Backend["dateplan-api-v2"]
```

**Offline versus server down.** Network state is decided only by the outcome of requests, with no
connectivity check on the device:

| Outcome of a request | State |
|---|---|
| DNS failure or unreachable network | `Offline` |
| Connection refused, timeout, HTTP 502 / 503 / 504 | `Maintenance` (server unavailable) |
| Any other response from the server (2xx, 4xx, isolated 500) | `Online` |

**Authentication.** Access and refresh tokens are kept in encrypted storage (KSafe). The Ktor client
refreshes the access token automatically and only ends the session when the refresh token is rejected
(400, 401 or 403), never because of a network failure.

**Results as types.** API calls return sealed classes (`ApiResult`, `NetworkApiResult`, per-feature results)
so the UI handles success, failure and offline explicitly.

## Project structure

```text
.
├── androidApp/          Android app: Activity, manifest, widget, alarms, FCM, AdMob
├── iosApp/              Xcode project that hosts the shared Compose UI (experimental)
└── shared/
    └── src/
        ├── commonMain/  UI, domain, data, DI, resources (strings in 7 languages)
        │   └── kotlin/.../dateplan/
        │       ├── core/          network status, session, theme, utils, error reporting
        │       ├── data/          local (SQLDelight) and remote (Ktor) data sources
        │       ├── domain/        models, repositories, use cases
        │       ├── presentation/  screens, components, view models
        │       ├── navgation/     routes and navigation
        │       └── di/            Koin modules
        ├── androidMain/ Android implementations (expect/actual)
        └── iosMain/     iOS implementations (expect/actual)
```

## Getting started

### Prerequisites

- JDK 17 or newer
- A recent Android Studio with the Android SDK
- A [Firebase](https://console.firebase.google.com) project (Cloud Messaging, Crashlytics, Performance)
- An OAuth client ID of type **Web** in the Google Cloud Console, for Google sign-in
- A running DatePlan backend (see [Backend](#backend))

### Run on Android

1. Clone the repository.
2. Create `androidApp/google-services.json` in the Firebase console for the package
   `mayckgomes.com.dateplan` (or your own, if you change the `applicationId`).
   [`google-services.json.example`](./androidApp/google-services.json.example) is enough to **compile** only.
3. Copy `local.properties.example` to `local.properties` and fill it in (see [Configuration](#configuration)).
4. Build and install:

```bash
./gradlew :androidApp:assembleDebug
```

Or open the project in Android Studio and run the `androidApp` configuration.

> ⚠️ Never use real AdMob IDs in development builds and never click real ads: it can get the account suspended.
> Without AdMob IDs the app uses Google's test IDs.

### Backend

The app needs the DatePlan REST API (JWT authentication with refresh tokens, relationships, dates,
memories, invites and notifications): [`DatePlan-API`](https://github.com/DatePlanApplication/DatePlan=API).
Run it locally and point `API_BASE_URL` at it. The emulator reaches your computer's `localhost` as `10.0.2.2`.

## Configuration

Values are read from `local.properties` (ignored by git) at build time.

| Key | Required | Description |
|---|---|---|
| `GOOGLE_WEB_CLIENT_ID` | for Google sign-in | OAuth **Web** client ID |
| `API_BASE_URL` | yes | Backend URL. Default: `http://10.0.2.2:8080` (plain HTTP only in debug builds) |
| `ADMOB_APP_ID` | no | AdMob app ID |
| `ADMOB_BANNER_DATE`, `_MEMORIES`, `_PROFILE`, `_RELATIONSHIP`, `_HOME` | no | AdMob banner unit IDs |

**Release builds depend on these values.** Without them a release build uses test ads and points to `10.0.2.2`.

## iOS (experimental)

1. On a Mac with Xcode, set the backend in [`iosApp/Configuration/Config.xcconfig`](./iosApp/Configuration/Config.xcconfig)
   (`API_BASE_URL`, default `http://localhost:8080` for the simulator).
2. Open `iosApp/iosApp.xcodeproj` and run on a simulator or device.

Not implemented on iOS yet: ads, push notifications, local reminders, the widget and Google sign-in.

## Roadmap and known limitations

- [ ] Automated tests (there are none yet)
- [ ] iOS: local reminders, push notifications, ads, widget and Google sign-in
- [ ] Automatic recovery when the connection or the server comes back
- [ ] Screenshots and a short demo in this README

## Contributing

Contributions are welcome. Read [CONTRIBUTING.md](./CONTRIBUTING.md) (in Portuguese) and follow the
[Code of Conduct](./CODE_OF_CONDUCT.md). For vulnerabilities, do **not** open a public issue: see [SECURITY.md](./SECURITY.md).

## License

Source code is **source-available** under the [PolyForm Noncommercial License 1.0.0](./LICENSE):
you can read, study, modify and use it for **noncommercial** purposes (personal use, learning, research,
hobby projects, nonprofits). Commercial use requires written permission from the author.

The name "DatePlan", the logo and the app icons are the project's identity and are **not** covered by the
license: forks must use their own name and visual identity.

## Credits

- Logo and loading animation by the author.
- Icons from [Google Fonts (Material Symbols)](https://fonts.google.com/icons).
- Font Alexandria, distributed under the SIL Open Font License.

# kmp-repo

Kotlin Multiplatform library repository containing shared business logic split across three modules.

## Modules

| Module | Description |
|---|---|
| `:core` | Shared foundation — internal only, not published |
| `:feature-a` | Feature A library — published to mavenLocal as `com.example:feature-a` |
| `:feature-b` | Feature B library — published to mavenLocal as `com.example:feature-b` |
| `:android-app` | Sample Android app that consumes `:feature-a` and `:feature-b` locally |

### Targets

- **Android** (`androidTarget`)
- **iOS** (`iosArm64`, `iosX64`, `iosSimulatorArm64`)

## Publishing

`feature-a` and `feature-b` are published as klibs (not XCFrameworks). The iOS app side assembles the final framework via its own umbrella module.

To publish both features to mavenLocal:

```bash
./gradlew :feature-a:publishToMavenLocal :feature-b:publishToMavenLocal
```

Published coordinates:

- `com.example:feature-a:1.0.0`
- `com.example:feature-b:1.0.0`

To bump the published version, update `version` in the respective module's `build.gradle.kts`.

## Android app

The `:android-app` module is a sample Compose app that wires up `:feature-a` and `:feature-b` via local project dependencies. It is not published.

```bash
./gradlew :android-app:assembleDebug
```

## Versions

- Kotlin: `2.1.20`
- AGP: `8.7.3`
- Gradle wrapper: `8.11.1`

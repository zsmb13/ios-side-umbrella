# ios-side-umbrella

Demonstrates a Kotlin Multiplatform setup where KMP feature libraries are developed in one project and consumed by an iOS app in another, connected via an umbrella framework and `mavenLocal`.

## Structure

```
├── kmp-repo/           # KMP libraries + Android sample app
│   ├── feature-a/      # KMP library, published as com.example:feature-a
│   ├── feature-b/      # KMP library, published as com.example:feature-b
│   └── android-app/    # Sample Compose app using both features
└── ios-repo/           # iOS app + umbrella framework
    ├── umbrella/       # Gradle module that aggregates KMP libraries into one iOS framework
    └── SampleApp/      # SwiftUI app that imports the umbrella framework
```

## How it works

1. `feature-a` and `feature-b` are KMP libraries targeting Android and iOS (`iosArm64`, `iosSimulatorArm64`).
2. They are published as klibs to `mavenLocal`.
3. The `umbrella` Gradle module in `ios-repo` declares both as `api` dependencies and `export`s them in a single iOS framework.
4. Xcode runs `./gradlew :umbrella:embedAndSignAppleFrameworkForXcode` as a pre-build phase, producing the `umbrella.framework`.
5. The SwiftUI app imports `umbrella` and uses the feature APIs directly.
6. The Android app uses both features as local project dependencies — no publishing needed.

## Publishing a new feature version

Features are versioned independently. This example shows updating `feature-a`, but the same steps apply to `feature-b`.

### 1. Update the feature module in kmp-repo

Update the implementation of `feature-a` as desired. For example, change the existing version string in the `hello()` function in `FeatureA.kt`:

```kotlin
fun hello(): String = "Hello from Feature A! (v1.1.0)"
```

Then bump the `version` property in `feature-a/build.gradle.kts`:

```kotlin
version = "1.1.0"
```

### 2. Publish to mavenLocal

Publish this new version of `feature-a`:

```bash
cd kmp-repo
./gradlew :feature-a:publishToMavenLocal
```

### 3. Update the iOS version pin

In `ios-repo/gradle/libs.versions.toml`, update the version for the feature you changed:

```toml
[versions]
feature-a = "1.1.0"  # updated
feature-b = "1.0.0"  # unchanged
```

### 4. Rebuild

Build the iOS app in Xcode. The Gradle build phase picks up the new version from `mavenLocal` automatically.

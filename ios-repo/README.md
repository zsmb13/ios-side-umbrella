# ios-repo

iOS application repository. Contains the Xcode project and a companion Gradle project that acts as the **umbrella module** — the mechanism by which KMP libraries are pulled in and exposed to the iOS app.

## Structure

```
ios-repo/
├── umbrella/           # Gradle module — no source code, only version pins
└── SampleApp/          # Xcode project
    └── SampleApp.xcodeproj
```

## How it works

1. `kmp-repo` publishes `feature-a` and `feature-b` as klibs to mavenLocal.
2. The `:umbrella` Gradle module declares those klibs as `api` dependencies and has no source of its own.
3. Xcode invokes `./gradlew :umbrella:embedAndSignAppleFrameworkForXcode` as a pre-build run script phase. This task resolves the klibs, compiles them, and produces a single `umbrella.xcframework`.
4. The Xcode target's **Framework Search Paths** point to where that framework is written:
   ```
   $(SRCROOT)/../umbrella/build/xcode-frameworks/$(CONFIGURATION)/$(SDK_NAME)
   ```
5. Because `embedAndSignAppleFrameworkForXcode` is cacheable, subsequent builds skip the Gradle step unless inputs change.

## Changing library versions

Open [gradle/libs.versions.toml](gradle/libs.versions.toml) and update the version for the desired library:

```toml
[libraries]
feature-a = { module = "com.example:feature-a", version = "1.0.0" }
feature-b = { module = "com.example:feature-b", version = "1.0.0" }
```

No changes to `kmp-repo` are needed on the iOS side.

## Prerequisites

- The desired versions of `feature-a` and `feature-b` must be published to mavenLocal from `kmp-repo`:
  ```bash
  # run from kmp-repo/
  ./gradlew :feature-a:publishToMavenLocal :feature-b:publishToMavenLocal
  ```
- Xcode 15+
- JDK 17+

## Building

Open `SampleApp/SampleApp.xcodeproj` in Xcode and build normally. The Gradle run script phase runs automatically before sources are compiled.

To run the Gradle step manually (e.g. to pre-warm the cache):

```bash
./gradlew :umbrella:embedAndSignAppleFrameworkForXcode
```

## Versions

- Kotlin: `2.1.20`
- Gradle wrapper: `8.11.1`
- iOS deployment target: `16.0`

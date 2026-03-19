plugins {
    alias(libs.plugins.kotlin.multiplatform)
}

kotlin {
    listOf(
        iosArm64(),
        iosSimulatorArm64(),
    ).forEach { target ->
        target.binaries.framework {
            baseName = "umbrella"
            isStatic = true
            export(libs.example.feature.a)
            export(libs.example.feature.b)
        }
    }

    sourceSets {
        commonMain.dependencies {
            // Pull desired versions of KMP features from mavenLocal.
            // Update these version strings to control which versions the iOS app consumes.
            api(libs.example.feature.a)
            api(libs.example.feature.b)
        }
    }
}

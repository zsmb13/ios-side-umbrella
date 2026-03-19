plugins {
    alias(libs.plugins.kotlin.multiplatform)
}

kotlin {
    iosX64()
    iosArm64()
    iosSimulatorArm64()

    sourceSets {
        commonMain.dependencies {
            // Pull desired versions of KMP features from mavenLocal.
            // Update these version strings to control which versions the iOS app consumes.
            api(libs.feature.a)
            api(libs.feature.b)
        }
    }
}

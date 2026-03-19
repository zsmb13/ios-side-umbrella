plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.android.kotlin.multiplatform.library)
    `maven-publish`
}

group = "com.example"
version = "1.0.0"

kotlin {
    android {
        namespace = "com.example.feature_a"
        compileSdk = 35
        minSdk = 24
    }

    iosArm64()
    iosSimulatorArm64()

    sourceSets {
        commonMain.dependencies {
        }
    }
}

publishing {
    repositories {
        mavenLocal()
    }
}

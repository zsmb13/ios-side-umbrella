plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.android.library)
    `maven-publish`
}

group = "com.example"
version = "1.0.0"

kotlin {
    androidTarget {
        publishLibraryVariants("release")
    }

    iosX64()
    iosArm64()
    iosSimulatorArm64()

    sourceSets {
        commonMain.dependencies {
            implementation(project(":core"))
        }
    }
}

android {
    namespace = "com.example.feature_a"
    compileSdk = 35
    defaultConfig {
        minSdk = 24
    }
}

publishing {
    repositories {
        mavenLocal()
    }
}

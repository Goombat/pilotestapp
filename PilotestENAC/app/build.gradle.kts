plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "fr.pilotest.enac"
    compileSdk = 35

    defaultConfig {
        applicationId = "fr.pilotest.enac"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}

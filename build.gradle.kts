plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "com.dinora.assistant"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.dinora.assistant"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "0.1"
    }
}

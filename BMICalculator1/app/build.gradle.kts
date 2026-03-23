plugins {
    id("com.android.application")
}

android {
    namespace = "com.example.bmicalculator"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.bmicalculator"
        minSdk = 21
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }
}

dependencies {
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("androidx.cardview:cardview:1.0.0")
}
plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "org.nfqws2.helper"
    compileSdk = 37

    defaultConfig {
        applicationId = "org.nfqws2.helper"
        minSdk = 24
        targetSdk = 37
        versionCode = 101
        versionName = "1.0.1"
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.libsu.core)
}

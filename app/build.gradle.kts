plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)

    // https://developer.android.com/develop/ui/compose/compiler
    alias(libs.plugins.kotlin.compose)

    /// Dependency Injection
    /// https://developer.android.com/training/dependency-injection/hilt-android
    alias(libs.plugins.hilt.android)

    /// KSP
    /// https://developer.android.com/build/migrate-to-ksp#add-ksp
    alias(libs.plugins.ksp)
}

android {
    namespace = "com.keymatchclovis.fig"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "com.keymatchclovis.fig"
        minSdk = 25
        targetSdk = 36
        versionCode = 1
        versionName = "0.1.0-alpha"

        // https://developer.android.com/training/dependency-injection/hilt-testing#testing-dependencies
        testInstrumentationRunner = "com.keymatchclovis.fig.HiltTestRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }

    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))

    /// Dependency Injection
    /// https://developer.android.com/training/dependency-injection/hilt-android
    implementation(libs.hilt.android)
    ksp(libs.hilt.android.compiler)
    androidTestImplementation(libs.hilt.android.testing)

    /// https://developer.android.com/develop/ui/compose/setup#kotlin
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui.tooling.preview)
    // Android Studio Preview support
    debugImplementation(libs.androidx.compose.ui.tooling)
    // UI Tests
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    // Optional - integration with activities
    implementation(libs.androidx.activity.compose)

    /// Room
    /// https://developer.android.com/training/data-storage/room/
    implementation(libs.androidx.room.runtime)
    ksp(libs.androidx.room.compiler)
}
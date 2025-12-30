// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false

    // https://developer.android.com/develop/ui/compose/compiler
    alias(libs.plugins.kotlin.compose) apply false

    /// Dependency Injection
    /// https://developer.android.com/training/dependency-injection/hilt-android
    alias(libs.plugins.hilt.android) apply false

    /// KSP Plugin
    /// https://developer.android.com/build/migrate-to-ksp#add-ksp
    alias(libs.plugins.ksp) apply false
}
plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    id("kotlin-kapt")
    id("dagger.hilt.android.plugin")
    kotlin("plugin.serialization") version "2.0.21"
    id("com.google.devtools.ksp")
}

android {
    namespace = "com.habiba.moviesapp"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.habiba.moviesapp"
        minSdk = 25
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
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
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true

    }

}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)

    // Retrofit & GSON converter
    implementation("com.squareup.retrofit2:retrofit:3.0.0")
    implementation("com.squareup.retrofit2:converter-gson:3.0.0")
    // Gson annotations
    implementation("com.google.code.gson:gson:2.13.1")
    //icons
    implementation ("androidx.compose.material:material-icons-extended")
    //images
    implementation("io.coil-kt:coil-compose:2.4.0")

    //hilt
    // For hilt Implementation
    implementation ("com.google.dagger:hilt-android:2.57")
    kapt("com.google.dagger:hilt-android-compiler:2.57")
    implementation("androidx.hilt:hilt-navigation-compose:1.1.0")
    implementation("com.airbnb.android:lottie-compose:6.6.7")


    // Koin Core
    implementation("io.insert-koin:koin-core:4.1.0")
// Replace with the latest version
// Koin for Android
    implementation("io.insert-koin:koin-android:4.1.0")
// Replace with the latest version
// Koin for Jetpack Compose (if using Compose)
    implementation("io.insert-koin:koin-androidx-compose:4.1.0")

    val nav_version = "2.9.3"

    // Jetpack Compose integration
    implementation("androidx.navigation:navigation-compose:$nav_version")

    // Views/Fragments integration
    implementation("androidx.navigation:navigation-fragment:$nav_version")
    implementation("androidx.navigation:navigation-ui:$nav_version")

    // Feature module support for Fragments
    implementation("androidx.navigation:navigation-dynamic-features-fragment:$nav_version")

    // Testing Navigation
    androidTestImplementation("androidx.navigation:navigation-testing:$nav_version")

    // JSON serialization library, works with the Kotlin serialization plugin
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.7.3")

    implementation("com.google.accompanist:accompanist-navigation-animation:0.36.0")

    // Compose UI and Animation for Shared Element Transitions
    implementation("androidx.compose.ui:ui:<latest_compose_ui_version>")
    implementation("androidx.compose.animation:animation:<latest_compose_animation_version>")

    // Navigation Compose
    implementation("androidx.navigation:navigation-compose:<latest_navigation_compose_version>")

    implementation("androidx.compose.animation:animation:1.6.0")
    implementation("androidx.navigation:navigation-compose:2.7.5")
    implementation("androidx.compose.runtime:runtime:1.6.0")
    implementation("io.coil-kt:coil-compose:2.4.0") // For image loading
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.6.0")




}
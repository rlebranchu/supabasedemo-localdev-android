import com.android.build.gradle.internal.cxx.configure.gradleLocalProperties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.kotlin.serialization)
}

// Read properties from local.properties
val localProperties = gradleLocalProperties(rootDir, providers)
private val appScheme: String = "demosupabase"
private val hostAuthSupabase: String = "auth"

android {
    namespace = "com.rlebranchu.demosupabaseandroid"
    compileSdk {
        version = release(36) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        applicationId = "com.rlebranchu.demosupabaseandroid"
        minSdk = 28
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        manifestPlaceholders["appScheme"] = appScheme
        manifestPlaceholders["hostAuthSupabase"] = hostAuthSupabase

        // BuildConfig for Supabase from local.properties
        buildConfigField(
            type = "String",
            name = "SUPABASE_URL",
            value = "\"${localProperties.getProperty("supabase.url", "")}\"",
        )
        buildConfigField(
            type = "String",
            name = "SUPABASE_ANON_KEY",
            value = "\"${localProperties.getProperty("supabase.anon.key", "")}\"",
        )

        // BuildConfig for Google OAuth from local.properties
        buildConfigField(
            type = "String",
            name = "GOOGLE_OAUTH_KEY",
            value = "\"${localProperties.getProperty("google.oauth.key", "")}\"",
        )
        buildConfigField(
            type = "String",
            name = "APP_SCHEME",
            value = "\"$appScheme\"",
        )
        buildConfigField(
            type = "String",
            name = "HOST_SUPABASE_AUTH",
            value = "\"$hostAuthSupabase\"",
        )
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
    buildFeatures {
        compose = true
        buildConfig = true
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.material.icons.extended)

    // Kotlin Serialization
    implementation(libs.kotlinx.serialization.json)

    // Supabase BOM (manages versions automatically)
    implementation(platform(libs.supabase.bom))

    // Supabase modules
    implementation(libs.supabase.auth.kt)
    implementation(libs.supabase.postgrest.kt)
    implementation(libs.supabase.storage.kt)
    implementation(libs.supabase.compose.auth)
    implementation(libs.supabase.coil3.integration)

    // HTTP client for Android
    implementation(libs.ktor.client.cio)

    // Koin - Dependency Injection
    implementation(libs.koin.android)
    implementation(libs.koin.androidx.compose)

    // Navigation Compose
    implementation(libs.androidx.navigation.compose)

    // Coroutines
    implementation(libs.kotlinx.coroutines.android)
    implementation(libs.kotlinx.coroutines.core)

    // ViewModel Compose
    implementation(libs.androidx.lifecycle.viewmodel.compose)

    // Coil - Image loading
    implementation(libs.coil.compose)
    implementation(libs.coil.network.ktor3)

    // Napier - Logging
    implementation(libs.napier)

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}
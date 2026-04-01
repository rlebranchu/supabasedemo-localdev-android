# Supabase SDK Integration in Android

How to add and configure the Supabase Kotlin SDK in your Android project.

## Prerequisites

- Android Studio installed
- An Android project with Kotlin
- Local Supabase running (see `00-SUPABASE-LOCAL-SETUP.md`)

---

## 1. Add Dependencies (`gradle/libs.versions.toml`)

### Versions

```toml
[versions]
kotlin = "2.3.20"
supabase = "3.4.1"
ktor = "3.4.1"
kotlinxSerializationJson = "1.10.0"
koin = "4.2.0"
coil = "3.4.0"
napier = "2.7.1"
```

### Libraries

```toml
[libraries]
# Serialization
kotlinx-serialization-json = { group = "org.jetbrains.kotlinx", name = "kotlinx-serialization-json", version.ref = "kotlinxSerializationJson" }

# Supabase
supabase-bom = { group = "io.github.jan-tennert.supabase", name = "bom", version.ref = "supabase" }
supabase-auth-kt = { group = "io.github.jan-tennert.supabase", name = "auth-kt" }
supabase-postgrest-kt = { group = "io.github.jan-tennert.supabase", name = "postgrest-kt" }
supabase-storage-kt = { group = "io.github.jan-tennert.supabase", name = "storage-kt" }
supabase-compose-auth = { group = "io.github.jan-tennert.supabase", name = "compose-auth" }
supabase-coil3-integration = { group = "io.github.jan-tennert.supabase", name = "coil3-integration" }

# Ktor
ktor-client-cio = { group = "io.ktor", name = "ktor-client-cio", version.ref = "ktor" }

# Koin
koin-android = { group = "io.insert-koin", name = "koin-android", version.ref = "koin" }
koin-androidx-compose = { group = "io.insert-koin", name = "koin-androidx-compose", version.ref = "koin" }

# Coil
coil-compose = { group = "io.coil-kt.coil3", name = "coil-compose", version.ref = "coil" }
coil-network-ktor3 = { group = "io.coil-kt.coil3", name = "coil-network-ktor3", version.ref = "coil" }

# Napier
napier = { group = "io.github.aakira", name = "napier", version.ref = "napier" }
```

### Plugin

```toml
[plugins]
kotlin-serialization = { id = "org.jetbrains.kotlin.plugin.serialization", version.ref = "kotlin" }
```

---

## 2. Apply the Serialization Plugin

**Root `build.gradle.kts`:**

```kotlin
plugins {
    // ...existing plugins...
    alias(libs.plugins.kotlin.serialization) apply false
}
```

**`app/build.gradle.kts`:**

```kotlin
plugins {
    // ...existing plugins...
    alias(libs.plugins.kotlin.serialization)
}
```

---

## 3. Add Supabase Dependencies (`app/build.gradle.kts`)

```kotlin
dependencies {
    // Serialization
    implementation(libs.kotlinx.serialization.json)

    // Supabase
    implementation(platform(libs.supabase.bom))
    implementation(libs.supabase.auth.kt)
    implementation(libs.supabase.postgrest.kt)
    implementation(libs.supabase.storage.kt)
    implementation(libs.supabase.compose.auth)
    implementation(libs.supabase.coil3.integration)

    // Ktor
    implementation(libs.ktor.client.cio)

    // Koin
    implementation(libs.koin.android)
    implementation(libs.koin.androidx.compose)

    // Coil
    implementation(libs.coil.compose)
    implementation(libs.coil.network.ktor3)

    // Napier
    implementation(libs.napier)
}
```

---

## 4. Configure `local.properties`

```properties
supabase.url=http://10.0.2.2:54321
supabase.anon.key=your-anon-key-here
google.oauth.key=your-google-oauth-client-id
```

> - `10.0.2.2` is how the Android emulator reaches `localhost`.
> - For a physical device, use your machine's IP or ngrok.
> - Get the anon key by running `supabase status` in the `supabase/` folder.

---

## 5. Expose Keys via BuildConfig (`app/build.gradle.kts`)

At the top of the file:

```kotlin
import com.android.build.gradle.internal.cxx.configure.gradleLocalProperties

val localProperties = gradleLocalProperties(rootDir, providers)
private val appScheme: String = "demosupabase"
private val hostAuthSupabase: String = "auth"
```

Inside the `android { defaultConfig { ... } }` block:

```kotlin
// Deep-link placeholders
manifestPlaceholders["appScheme"] = appScheme
manifestPlaceholders["hostAuthSupabase"] = hostAuthSupabase

// BuildConfig fields
buildConfigField("String", "SUPABASE_URL", "\"${localProperties.getProperty("supabase.url", "")}\"")
buildConfigField(
    "String",
    "SUPABASE_ANON_KEY",
    "\"${localProperties.getProperty("supabase.anon.key", "")}\""
)
buildConfigField(
    "String",
    "GOOGLE_OAUTH_KEY",
    "\"${localProperties.getProperty("google.oauth.key", "")}\""
)
buildConfigField("String", "APP_SCHEME", "\"$appScheme\"")
buildConfigField("String", "HOST_SUPABASE_AUTH", "\"$hostAuthSupabase\"")
```

Enable BuildConfig generation:

```kotlin
buildFeatures {
    compose = true
    buildConfig = true
}
```

You can then use them in Kotlin:

```kotlin
BuildConfig.SUPABASE_URL
BuildConfig.SUPABASE_ANON_KEY
```

---

## 6. AndroidManifest.xml

Add Internet permission and enable cleartext traffic (dev only):

```xml

<manifest xmlns:android="http://schemas.android.com/apk/res/android">
    <uses-permission android:name="android.permission.INTERNET" />

    <application android:usesCleartextTraffic="true"
    ...>
```

> ⚠️ Disable `usesCleartextTraffic` in production — always use HTTPS.

### Deep Links (for OAuth / password reset)

Add an intent filter to your `MainActivity`:

```xml

<activity android:name=".MainActivity"
    android:exported="true" ...><!-- ...existing launcher intent-filter... -->

<intent-filter>
<action android:name="android.intent.action.VIEW" />
<category android:name="android.intent.category.DEFAULT" />
<category android:name="android.intent.category.BROWSABLE" />
<data android:scheme="${appScheme}" android:host="${hostAuthSupabase}" />
</intent-filter></activity>
```

The `${appScheme}` and `${hostAuthSupabase}` placeholders are replaced automatically from the
manifest placeholders defined in Step 5.

---

## Next Steps

→ `02-CLIENT-SETUP.md` — Initialize the Supabase client, set up Koin, and create your first
repository.

---

## Resources

- [Supabase Kotlin SDK](https://github.com/supabase-community/supabase-kt)

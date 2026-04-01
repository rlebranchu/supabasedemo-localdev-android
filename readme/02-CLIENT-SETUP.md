# Supabase Client Setup

How to initialize the Supabase client in your Android app using Koin for dependency injection.

## Prerequisites

- Supabase SDK integrated (see `01-ANDROID-INTEGRATION.md`)
- BuildConfig fields configured (`SUPABASE_URL`, `SUPABASE_ANON_KEY`, etc.)

---

## 1. Create the Supabase Client

**📄** `app/src/main/java/com/rlebranchu/demosupabaseandroid/core/domain/Supabase.kt`

```kotlin
@OptIn(SupabaseInternal::class)
class Supabase {
    val client: SupabaseClient = createSupabaseClient(
        supabaseUrl = BuildConfig.SUPABASE_URL,
        supabaseKey = BuildConfig.SUPABASE_ANON_KEY,
    ) {
        install(Auth) {
            host = BuildConfig.HOST_SUPABASE_AUTH
            scheme = BuildConfig.APP_SCHEME
        }
        install(ComposeAuth) {
            googleNativeLogin(serverClientId = BuildConfig.GOOGLE_OAUTH_KEY)
        }
        install(Postgrest)
        install(Storage)
        install(Coil3Integration)
    }

    init {
        // Log HTTP 400 errors for easier debugging
        client.httpClient.httpClient
            .plugin(HttpSend)
            .intercept { request ->
                val resp = execute(request)
                if (resp.response.status.value == 400) {
                    try {
                        val body = resp.response.bodyAsText()
                        val error = Json { coerceInputValues = true }
                            .decodeFromString<Map<String, String?>>(body)
                        Napier.e(tag = "SupabaseClient", message = "400 Error: $error")
                    } catch (e: Exception) {
                        Napier.e(
                            tag = "SupabaseClient",
                            message = "Failed to parse error",
                            throwable = e
                        )
                    }
                }
                resp
            }
    }
}
```

### Installed plugins

| Plugin               | Purpose                                     |
|----------------------|---------------------------------------------|
| **Auth**             | Authentication + deep-link handling         |
| **ComposeAuth**      | Google OAuth native login                   |
| **Postgrest**        | Type-safe database queries                  |
| **Storage**          | File uploads & downloads                    |
| **Coil3Integration** | Load images from Supabase Storage with Coil |

---

## 2. Register in Koin

**📄** `app/src/main/java/com/rlebranchu/demosupabaseandroid/core/di/CoreModule.kt`

```kotlin
val coreModule = module {
    single { GlobalStateManager() }
    single { Supabase().client }       // Singleton — shared across the app
    viewModel { CoreViewModel(get(), get()) }
}
```

> **Koin scopes:** `single` = one shared instance, `factory` = new instance each time, `viewModel` =
> lifecycle-aware ViewModel.

---

## 3. Start Koin in Application

**📄** `app/src/main/java/com/rlebranchu/demosupabaseandroid/DemoApp.kt`

```kotlin
class DemoApp : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger(Level.ERROR)
            androidContext(this@DemoApp)
            modules(coreModule, authenticationModule, profileModule)
        }
    }
}
```

Register it in `AndroidManifest.xml`:

```xml

<application android:name=".DemoApp" ...>
```

---

## Next Steps

→ `03-MIGRATIONS-AND-RLS.md` — Define your database schema and Row-Level Security policies.

---

## Resources

- [Koin Documentation](https://insert-koin.io/)
- [Supabase Kotlin SDK](https://github.com/supabase-community/supabase-kt)

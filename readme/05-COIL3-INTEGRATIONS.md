# Coil3 Integration with Supabase Storage

How to load images from Supabase Storage (including private buckets) using Coil3 with automatic authentication.

---

## 1. Install the Coil3 Plugin

Already done in `02-CLIENT-SETUP.md` — the `Coil3Integration` plugin is installed in the Supabase client:

```kotlin
install(Coil3Integration)
```

---

## 2. Create the Image Loader

**📄** `app/src/main/java/com/rlebranchu/demosupabaseandroid/core/presentation/image/CoilConfiguration.kt`

```kotlin
package com.rlebranchu.demosupabaseandroid.core.presentation.image

import coil3.ImageLoader
import coil3.PlatformContext
import coil3.disk.DiskCache
import coil3.memory.MemoryCache
import coil3.request.CachePolicy
import coil3.request.crossfade
import coil3.util.DebugLogger
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.annotations.SupabaseExperimental
import io.github.jan.supabase.coil.coil3
import okio.FileSystem

@OptIn(SupabaseExperimental::class)
fun getAsyncImageLoader(
    context: PlatformContext,
    supabaseClient: SupabaseClient,
): ImageLoader {
    return ImageLoader.Builder(context)
        .diskCachePolicy(CachePolicy.ENABLED)
        .networkCachePolicy(CachePolicy.ENABLED)
        .components {
            add(supabaseClient.coil3) // Adds Supabase auth headers automatically
        }
        .memoryCache {
            MemoryCache.Builder()
                .maxSizePercent(context, 0.3)
                .strongReferencesEnabled(true)
                .build()
        }
        .diskCache {
            DiskCache.Builder()
                .directory(FileSystem.SYSTEM_TEMPORARY_DIRECTORY / "demo_supabase_image_cache")
                .maxSizeBytes(512 * 1024 * 1024) // 500 MB
                .build()
        }
        .crossfade(true)
        .logger(DebugLogger())
        .build()
}
```

The key line is `add(supabaseClient.coil3)` — it intercepts image requests and injects auth headers so private buckets work transparently.

---

## 3. Register Globally

Call `setSingletonImageLoaderFactory` **once** at the app's root level, before any `AsyncImage` usage:

**📄** `app/src/main/java/com/rlebranchu/demosupabaseandroid/core/presentation/CoreRoute.kt`

```kotlin
import coil3.compose.setSingletonImageLoaderFactory
import com.rlebranchu.demosupabaseandroid.core.presentation.image.getAsyncImageLoader
import io.github.jan.supabase.SupabaseClient
import org.koin.compose.koinInject

@Composable
fun CoreRoute() {
    val supabaseClient = koinInject<SupabaseClient>()

    setSingletonImageLoaderFactory { context ->
        getAsyncImageLoader(context, supabaseClient)
    }

    // Rest of your app...
}
```

---

## 4. Usage in Compose

**Private bucket** (auth headers added automatically):

```kotlin
AsyncImage(
    model = authenticatedStorageItem(bucketId = "avatars", path = "user-123"),
    contentDescription = "User avatar",
    modifier = Modifier.size(100.dp)
)
```

**Public bucket** (no auth needed):

```kotlin
AsyncImage(
    model = publicStorageItem(bucketId = "avatars", path = "user-123"),
    contentDescription = null
)
```

---

## Resources

- [Coil Documentation](https://coil-kt.github.io/coil/)
- [Supabase Storage](https://supabase.com/docs/guides/storage)
- [Supabase Coil3 Integration](https://github.com/supabase-community/supabase-kt-plugins/tree/main/Coil3Integration)

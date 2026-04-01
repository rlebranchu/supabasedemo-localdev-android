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
            // Get Supabase auth data to access storage
            add(supabaseClient.coil3)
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

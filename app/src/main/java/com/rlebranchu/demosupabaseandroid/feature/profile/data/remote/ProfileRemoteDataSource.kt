package com.rlebranchu.demosupabaseandroid.feature.profile.data.remote

import com.rlebranchu.demosupabaseandroid.feature.profile.data.model.UserProfileDto
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.storage.storage

class ProfileRemoteDataSource(
    private val supabaseClient: SupabaseClient,
) {

    suspend fun getCurrentUserProfile(): UserProfileDto {
        // With RLS policies, the query will only return the row where id == userId
        // So, we don't need to specify the filter here
        return supabaseClient
            .from("users_profile")
            .select()
            .decodeSingle<UserProfileDto>()
    }

    suspend fun updateUsername(username: String) {
        val userId = supabaseClient.auth.currentUserOrNull()?.id
            ?: throw IllegalStateException("User not authenticated")

        supabaseClient
            .from("users_profile")
            .update(
                {
                    UserProfileDto::username setTo username
                }
            ) {
                // With RLS policies, the update will only update the row where id == userId
                // So, we don't need to specify the filter here
                // But for security, supabase-kt requires us to specify the filter to avoid accidental updates
                filter {
                    UserProfileDto::id eq userId
                }
            }
    }

    suspend fun uploadAvatar(
        image: ByteArray,
    ) {
        val userId = supabaseClient.auth.currentUserOrNull()?.id
            ?: throw IllegalStateException("User not authenticated")

        // Upload to storage bucket 'avatars'
        supabaseClient
            .storage
            .from(
                bucketId = "avatars",
            )
            .upload(
                path = userId,
                data = image,
            ) { upsert = true }
    }
}

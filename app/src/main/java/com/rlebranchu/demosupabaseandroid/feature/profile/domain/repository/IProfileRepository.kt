package com.rlebranchu.demosupabaseandroid.feature.profile.domain.repository

import com.rlebranchu.demosupabaseandroid.feature.profile.domain.model.UserProfile

interface IProfileRepository {
    suspend fun getCurrentUserProfile(): UserProfile
    suspend fun updateUsername(username: String)
    suspend fun uploadAvatar(image: ByteArray)
}

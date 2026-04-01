package com.rlebranchu.demosupabaseandroid.feature.profile.data.model

import com.rlebranchu.demosupabaseandroid.feature.profile.domain.model.UserProfile
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserProfileDto(
    @SerialName("id")
    val id: String,
    @SerialName("username")
    val username: String? = null,
    @SerialName("created_at")
    val createdAt: String,
    @SerialName("updated_at")
    val updatedAt: String,
) {
    fun toDomain(): UserProfile = UserProfile(
        id = id,
        username = username,
        createdAt = createdAt,
        updatedAt = updatedAt,
    )
}

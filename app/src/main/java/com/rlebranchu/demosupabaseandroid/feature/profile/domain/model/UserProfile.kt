package com.rlebranchu.demosupabaseandroid.feature.profile.domain.model

data class UserProfile(
    val id: String,
    val username: String?,
    val createdAt: String,
    val updatedAt: String,
)

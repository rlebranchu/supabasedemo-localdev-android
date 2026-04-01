package com.rlebranchu.demosupabaseandroid.feature.profile.presentation

import com.rlebranchu.demosupabaseandroid.feature.profile.domain.model.UserProfile
import com.rlebranchu.demosupabaseandroid.framework.presentation.model.SubmitStatus

data class ProfileState(
    val isLoading: Boolean = true,
    val userProfile: UserProfile? = null,
    val username: String = "",
    val submitStatus: SubmitStatus = SubmitStatus.Idle,
    val avatarCacheBuster: Long = System.currentTimeMillis(),
)

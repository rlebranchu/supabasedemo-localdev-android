package com.rlebranchu.demosupabaseandroid.feature.authentication.domain.repository

import io.github.jan.supabase.auth.status.SessionStatus
import kotlinx.coroutines.flow.StateFlow

/**
 * Authentication repository interface
 * Defines the contract for authentication operations
 */
interface IAuthenticationRepository {
    val sessionStatus: StateFlow<SessionStatus>

    suspend fun signUp(
        email: String,
        password: String,
    )

    suspend fun signInByEmailPassword(
        email: String,
        password: String,
    )

    suspend fun signInBySignUpTokens(
        accessToken: String,
        refreshToken: String,
    )

    suspend fun signOut()

    suspend fun askResetPasswordEmail(
        email: String,
    )

    suspend fun resetPassword(
        password: String,
    )
}

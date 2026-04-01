package com.rlebranchu.demosupabaseandroid.feature.authentication.data.remote

import com.rlebranchu.demosupabaseandroid.BuildConfig
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.providers.builtin.Email
import io.github.jan.supabase.auth.status.SessionStatus
import kotlinx.coroutines.flow.StateFlow

class AuthenticationRemoteDataSource(
    private val supabaseClient: SupabaseClient,
) {
    val sessionStatus: StateFlow<SessionStatus>
        get() = supabaseClient.auth.sessionStatus

    suspend fun signUp(
        email: String,
        password: String,
    ) {
        supabaseClient.auth
            .signUpWith(
                provider = Email,
            ) {
                this.email = email
                this.password = password
            }
    }

    suspend fun signInByEmailPassword(
        email: String,
        password: String,
    ) {
        supabaseClient.auth
            .signInWith(
                provider = Email,
            ) {
                this.email = email
                this.password = password
            }
    }

    suspend fun signInBySignUpTokens(
        accessToken: String,
        refreshToken: String,
    ) {
        supabaseClient.auth
            .importAuthToken(
                accessToken = accessToken,
                refreshToken = refreshToken,
                retrieveUser = true,
            )
    }

    suspend fun signOut() {
        supabaseClient.auth
            .signOut()
    }

    suspend fun askResetPasswordEmail(email: String) {
        supabaseClient.auth
            .resetPasswordForEmail(
                email = email,
                redirectUrl = "${BuildConfig.APP_SCHEME}://${BuildConfig.HOST_SUPABASE_AUTH}"
            )
    }

    suspend fun resetPassword(
        password: String,
    ) {
        supabaseClient.auth
            .updateUser {
                this.password = password
            }
    }
}

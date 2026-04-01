package com.rlebranchu.demosupabaseandroid.feature.authentication.data.repository

import com.rlebranchu.demosupabaseandroid.feature.authentication.data.remote.AuthenticationRemoteDataSource
import com.rlebranchu.demosupabaseandroid.feature.authentication.domain.AuthenticationException
import com.rlebranchu.demosupabaseandroid.feature.authentication.domain.repository.IAuthenticationRepository
import io.github.aakira.napier.Napier
import io.github.jan.supabase.auth.exception.AuthErrorCode
import io.github.jan.supabase.auth.exception.AuthRestException
import io.github.jan.supabase.auth.status.SessionStatus
import kotlinx.coroutines.flow.StateFlow

class AuthenticationRepositoryImpl(
    private val remoteDataSource: AuthenticationRemoteDataSource,
) : IAuthenticationRepository {

    override val sessionStatus: StateFlow<SessionStatus>
        get() = remoteDataSource.sessionStatus

    override suspend fun signUp(
        email: String,
        password: String,
    ) {
        try {
            remoteDataSource.signUp(
                email = email,
                password = password,
            )
        } catch (e: AuthRestException) {
            if (e.errorCode == AuthErrorCode.UserAlreadyExists) {
                Napier.i(
                    message = "User already exists: $email",
                    tag = TAG,
                )
                throw AuthenticationException.UserAlreadyExistingException
            } else {
                Napier.e(
                    message = "Failed to sign up: ${e.message}",
                    throwable = e,
                    tag = TAG,
                )
                throw AuthenticationException.SignUpException
            }
        } catch (e: Exception) {
            Napier.e(
                message = "Failed to sign up: ${e.message}",
                throwable = e,
                tag = TAG,
            )
            throw AuthenticationException.SignUpException
        }
    }

    override suspend fun signInByEmailPassword(
        email: String,
        password: String,
    ) {
        try {
            remoteDataSource.signInByEmailPassword(
                email = email,
                password = password,
            )
        } catch (e: Exception) {
            Napier.e(
                message = "Failed to sign in by email/password",
                throwable = e,
                tag = TAG,
            )
            throw AuthenticationException.SignInException
        }
    }

    override suspend fun signInBySignUpTokens(
        accessToken: String,
        refreshToken: String,
    ) {
        try {
            remoteDataSource.signInBySignUpTokens(
                accessToken = accessToken,
                refreshToken = refreshToken,
            )
        } catch (e: Exception) {
            Napier.e(
                message = "Failed to sign in by authentication tokens",
                throwable = e,
                tag = TAG,
            )
            throw AuthenticationException.SignInException
        }
    }

    override suspend fun signOut() {
        try {
            remoteDataSource.signOut()
        } catch (e: Exception) {
            Napier.e(
                message = "Failed to sign out: ${e.message}",
                throwable = e,
                tag = TAG,
            )
            throw AuthenticationException.SignOutException
        }
    }

    override suspend fun askResetPasswordEmail(email: String) {
        try {
            remoteDataSource.askResetPasswordEmail(
                email = email,
            )
        } catch (e: Exception) {
            Napier.e(
                message = "Failed to ask reset password email: ${e.message}",
                throwable = e,
                tag = TAG,
            )
            throw AuthenticationException.ForgotPasswordException
        }
    }

    override suspend fun resetPassword(
        password: String,
    ) {
        try {
            remoteDataSource.resetPassword(
                password = password,
            )
        } catch (e: AuthRestException) {
            if (e.errorCode == AuthErrorCode.SamePassword) {
                Napier.i(
                    message = "Failed to reset password: same password",
                    tag = TAG,
                )
                throw AuthenticationException.ResetPasswordSamePasswordException
            } else {
                Napier.e(
                    message = "Failed to reset password: ${e.message}",
                    throwable = e,
                    tag = TAG,
                )
                throw AuthenticationException.ResetPasswordException
            }
        } catch (e: Exception) {
            Napier.e(
                message = "Failed to reset password: ${e.message}",
                throwable = e,
                tag = TAG,
            )
            throw AuthenticationException.ResetPasswordException
        }
    }

    companion object {
        private const val TAG = "AuthenticationRepositoryImpl"
    }
}

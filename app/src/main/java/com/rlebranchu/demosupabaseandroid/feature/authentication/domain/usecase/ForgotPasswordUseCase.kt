package com.rlebranchu.demosupabaseandroid.feature.authentication.domain.usecase

import com.rlebranchu.demosupabaseandroid.feature.authentication.domain.repository.IAuthenticationRepository

class ForgotPasswordUseCase(
    private val authenticationRepository: IAuthenticationRepository,
) {
    suspend operator fun invoke(
        email: String,
    ): Result<Unit> {
        return runCatching {
            authenticationRepository.askResetPasswordEmail(
                email = email,
            )
        }
    }
}

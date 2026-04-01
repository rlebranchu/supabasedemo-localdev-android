package com.rlebranchu.demosupabaseandroid.feature.authentication.domain.usecase

import com.rlebranchu.demosupabaseandroid.feature.authentication.domain.repository.IAuthenticationRepository

class ResetPasswordUseCase(
    private val authenticationRepository: IAuthenticationRepository,
) {
    suspend operator fun invoke(
        password: String,
    ): Result<Unit> {
        return runCatching {
            authenticationRepository.resetPassword(
                password = password,
            )
        }
    }
}

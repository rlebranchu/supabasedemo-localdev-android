package com.rlebranchu.demosupabaseandroid.feature.authentication.domain.usecase

import com.rlebranchu.demosupabaseandroid.feature.authentication.domain.repository.IAuthenticationRepository

class SignUpUseCase(
    private val authenticationRepository: IAuthenticationRepository,
) {
    suspend operator fun invoke(
        email: String,
        password: String,
    ): Result<Unit> {
        return runCatching {
            authenticationRepository.signUp(
                email = email,
                password = password,
            )
        }
    }
}

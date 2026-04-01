package com.rlebranchu.demosupabaseandroid.feature.authentication.domain.usecase

import com.rlebranchu.demosupabaseandroid.feature.authentication.domain.repository.IAuthenticationRepository

class SignInByEmailPasswordUseCase(
    private val authenticationRepository: IAuthenticationRepository,
) {
    suspend operator fun invoke(
        email: String,
        password: String,
    ): Result<Unit> {
        return runCatching {
            authenticationRepository.signInByEmailPassword(
                email = email,
                password = password,
            )
        }
    }
}

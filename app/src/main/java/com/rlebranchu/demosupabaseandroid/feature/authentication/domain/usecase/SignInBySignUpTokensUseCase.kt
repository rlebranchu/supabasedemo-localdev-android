package com.rlebranchu.demosupabaseandroid.feature.authentication.domain.usecase

import com.rlebranchu.demosupabaseandroid.feature.authentication.domain.repository.IAuthenticationRepository

class SignInBySignUpTokensUseCase(
    private val authenticationRepository: IAuthenticationRepository,
) {
    suspend operator fun invoke(
        accessToken: String,
        refreshToken: String,
    ): Result<Unit> {
        return runCatching {
            authenticationRepository.signInBySignUpTokens(
                accessToken = accessToken,
                refreshToken = refreshToken,
            )
        }
    }
}

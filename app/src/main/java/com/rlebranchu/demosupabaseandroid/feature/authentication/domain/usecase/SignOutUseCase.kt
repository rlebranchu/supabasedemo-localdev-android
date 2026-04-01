package com.rlebranchu.demosupabaseandroid.feature.authentication.domain.usecase

import com.rlebranchu.demosupabaseandroid.feature.authentication.domain.repository.IAuthenticationRepository

class SignOutUseCase(
    private val authenticationRepository: IAuthenticationRepository,
) {
    suspend operator fun invoke(): Result<Unit> {
        return runCatching {
            authenticationRepository.signOut()
        }
    }
}

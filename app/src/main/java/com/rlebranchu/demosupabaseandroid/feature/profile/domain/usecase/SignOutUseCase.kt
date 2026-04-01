package com.rlebranchu.demosupabaseandroid.feature.profile.domain.usecase

import com.rlebranchu.demosupabaseandroid.feature.authentication.domain.repository.IAuthenticationRepository

class SignOutUseCase(
    private val authenticationRepository: IAuthenticationRepository,
) {
    suspend operator fun invoke(): Result<Unit> = runCatching {
        authenticationRepository.signOut()
    }
}

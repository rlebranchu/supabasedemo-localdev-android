package com.rlebranchu.demosupabaseandroid.feature.profile.domain.usecase

import com.rlebranchu.demosupabaseandroid.feature.profile.domain.repository.IProfileRepository

class UpdateUsernameUseCase(
    private val profileRepository: IProfileRepository,
) {
    suspend operator fun invoke(username: String): Result<Unit> {
        return runCatching {
            profileRepository.updateUsername(username)
        }
    }
}

package com.rlebranchu.demosupabaseandroid.feature.profile.domain.usecase

import com.rlebranchu.demosupabaseandroid.feature.profile.domain.model.UserProfile
import com.rlebranchu.demosupabaseandroid.feature.profile.domain.repository.IProfileRepository

class GetCurrentUserProfileUseCase(
    private val profileRepository: IProfileRepository,
) {
    suspend operator fun invoke(): Result<UserProfile> {
        return runCatching {
            profileRepository.getCurrentUserProfile()
        }
    }
}

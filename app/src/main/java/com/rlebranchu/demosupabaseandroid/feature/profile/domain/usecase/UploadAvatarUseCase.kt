package com.rlebranchu.demosupabaseandroid.feature.profile.domain.usecase

import com.rlebranchu.demosupabaseandroid.feature.profile.domain.repository.IProfileRepository

class UploadAvatarUseCase(
    private val profileRepository: IProfileRepository,
) {
    suspend operator fun invoke(image: ByteArray): Result<Unit> {
        return runCatching {
            profileRepository.uploadAvatar(
                image = image,
            )
        }
    }
}

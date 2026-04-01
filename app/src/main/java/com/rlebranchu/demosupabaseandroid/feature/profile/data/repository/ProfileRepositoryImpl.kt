package com.rlebranchu.demosupabaseandroid.feature.profile.data.repository

import com.rlebranchu.demosupabaseandroid.feature.profile.data.remote.ProfileRemoteDataSource
import com.rlebranchu.demosupabaseandroid.feature.profile.domain.ProfileException
import com.rlebranchu.demosupabaseandroid.feature.profile.domain.model.UserProfile
import com.rlebranchu.demosupabaseandroid.feature.profile.domain.repository.IProfileRepository
import io.github.aakira.napier.Napier

class ProfileRepositoryImpl(
    private val remoteDataSource: ProfileRemoteDataSource,
) : IProfileRepository {

    override suspend fun getCurrentUserProfile(): UserProfile {
        return try {
            remoteDataSource
                .getCurrentUserProfile()
                .toDomain()
        } catch (e: Exception) {
            Napier.e(
                message = "Error getting current user profile",
                throwable = e,
            )
            throw ProfileException.GetCurrentUserProfile
        }
    }

    override suspend fun updateUsername(
        username: String,
    ) {
        try {
            remoteDataSource.updateUsername(
                username = username,
            )
        } catch (e: ProfileException) {
            throw e
        } catch (e: Exception) {
            Napier.e("Error updating username", e)
            throw ProfileException.UpdateUsernameException
        }
    }

    override suspend fun uploadAvatar(
        image: ByteArray,
    ) {
        return try {
            remoteDataSource.uploadAvatar(
                image = image,
            )
        } catch (e: Exception) {
            Napier.e("Error uploading avatar", e)
            throw ProfileException.UploadAvatarException
        }
    }
}

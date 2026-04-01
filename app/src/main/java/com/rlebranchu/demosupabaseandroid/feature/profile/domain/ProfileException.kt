package com.rlebranchu.demosupabaseandroid.feature.profile.domain

sealed class ProfileException : Exception() {

    data object GetCurrentUserProfile : ProfileException()
    data object UpdateUsernameException : ProfileException()
    data object UploadAvatarException : ProfileException()
}

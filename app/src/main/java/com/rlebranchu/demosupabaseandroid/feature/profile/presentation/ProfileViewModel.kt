package com.rlebranchu.demosupabaseandroid.feature.profile.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rlebranchu.demosupabaseandroid.R
import com.rlebranchu.demosupabaseandroid.feature.profile.domain.usecase.GetCurrentUserProfileUseCase
import com.rlebranchu.demosupabaseandroid.feature.profile.domain.usecase.SignOutUseCase
import com.rlebranchu.demosupabaseandroid.feature.profile.domain.usecase.UpdateUsernameUseCase
import com.rlebranchu.demosupabaseandroid.feature.profile.domain.usecase.UploadAvatarUseCase
import com.rlebranchu.demosupabaseandroid.framework.presentation.model.SubmitStatus
import io.github.aakira.napier.Napier
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ProfileViewModel(
    private val getCurrentUserProfileUseCase: GetCurrentUserProfileUseCase,
    private val updateUsernameUseCase: UpdateUsernameUseCase,
    private val uploadAvatarUseCase: UploadAvatarUseCase,
    private val signOutUseCase: SignOutUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow(ProfileState())
    val state: StateFlow<ProfileState> = _state.asStateFlow()

    init {
        loadProfile()
    }

    fun setUsername(
        username: String,
    ) {
        _state.update {
            it.copy(
                username = username,
            )
        }
    }

    fun saveProfile() {
        viewModelScope.launch {
            _state.update {
                it.copy(
                    submitStatus = SubmitStatus.Submitting,
                )
            }

            updateUsernameUseCase(
                username = state.value.username,
            )
                .onSuccess {
                    _state.update {
                        it.copy(
                            submitStatus = SubmitStatus.Success(R.string.profile_save_success),
                        )
                    }
                }
                .onFailure { e ->
                    Napier.e(
                        message = "Error saving profile",
                        throwable = e,
                    )
                    _state.update {
                        it.copy(
                            submitStatus = SubmitStatus.Error(
                                messageRes = R.string.profile_save_error,
                            ),
                        )
                    }
                }
        }
    }

    fun uploadAvatar(
        image: ByteArray,
    ) {
        viewModelScope.launch {
            uploadAvatarUseCase(
                image = image,
            ).onSuccess {
                loadProfile()
                _state.update {
                    it.copy(
                        submitStatus = SubmitStatus.Success(
                            messageRes = R.string.profile_avatar_upload_success,
                        ),
                        avatarCacheBuster = System.currentTimeMillis(),
                    )
                }
            }.onFailure { e ->
                Napier.e(
                    message = "Error uploading avatar",
                    throwable = e,
                )
                _state.update {
                    it.copy(
                        submitStatus = SubmitStatus.Error(
                            messageRes = R.string.profile_avatar_upload_error,
                        ),
                    )
                }
            }
        }
    }

    fun signOut() {
        viewModelScope.launch {
            signOutUseCase()
                .onFailure { e ->
                    Napier.e(
                        message = "Error signing out",
                        throwable = e,
                    )
                    _state.update {
                        it.copy(
                            submitStatus = SubmitStatus.Error(
                                messageRes = R.string.auth_signout_error,
                            ),
                        )
                    }
                }
        }
    }

    private fun loadProfile() {
        viewModelScope.launch {
            _state.update {
                it.copy(
                    isLoading = true,
                )
            }

            getCurrentUserProfileUseCase()
                .onSuccess { profile ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                            userProfile = profile,
                            username = profile.username ?: "",
                        )
                    }
                }
                .onFailure { e ->
                    Napier.e(
                        message = "Error loading profile",
                        throwable = e,
                    )
                    _state.update {
                        it.copy(
                            isLoading = false,
                            submitStatus = SubmitStatus.Error(
                                messageRes = R.string.profile_load_error,
                            ),
                        )
                    }
                }
        }
    }
}

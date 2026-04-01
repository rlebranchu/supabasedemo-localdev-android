package com.rlebranchu.demosupabaseandroid.feature.authentication.presentation.resetpassword

import androidx.lifecycle.viewModelScope
import com.rlebranchu.demosupabaseandroid.R
import com.rlebranchu.demosupabaseandroid.core.state.GlobalStateManager
import com.rlebranchu.demosupabaseandroid.feature.authentication.domain.AuthenticationException
import com.rlebranchu.demosupabaseandroid.feature.authentication.domain.usecase.ResetPasswordUseCase
import com.rlebranchu.demosupabaseandroid.feature.authentication.domain.usecase.SignOutUseCase
import com.rlebranchu.demosupabaseandroid.framework.presentation.component.password.PasswordFormViewModel
import com.rlebranchu.demosupabaseandroid.framework.presentation.model.SubmitStatus
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class ResetPasswordViewModel(
    private val resetPasswordUseCase: ResetPasswordUseCase,
    private val signOutUseCase: SignOutUseCase,
    private val globalStateManager: GlobalStateManager,
) : PasswordFormViewModel() {

    fun resetAppState() {
        viewModelScope.launch(
            context = Dispatchers.IO,
        ) {
            if (globalStateManager.state.value.isResetPasswordFromDeepLink) {
                signOutUseCase()
                    .onSuccess {
                        // Nothing to do, user will be redirected to sign in screen by session status change
                    }.onFailure {
                        // Ignore error on dispose, user is leaving the screen anyway
                    }
            }
            globalStateManager.setIsResetPasswordFromDeepLink(
                value = false,
            )
        }
    }

    override suspend fun onFormSubmitted() {
        resetPasswordUseCase(
            password = _passwordState.value.password.value,
        )
            .onSuccess {
                // No additional action needed, sessionStatus will update automatically and user will be redirected to sign in screen
            }.onFailure { exception ->
                if (exception is AuthenticationException.ResetPasswordSamePasswordException) {
                    setSubmitStatus(
                        value = SubmitStatus.Error(
                            messageRes = R.string.reset_password_password_precision,
                        ),
                    )
                } else {
                    setSubmitStatus(
                        value = SubmitStatus.Error(
                            messageRes = R.string.reset_password_error_description,
                        ),
                    )
                }
            }
    }
}

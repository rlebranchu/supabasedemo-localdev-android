package com.rlebranchu.demosupabaseandroid.feature.authentication.presentation.signin

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rlebranchu.demosupabaseandroid.R
import com.rlebranchu.demosupabaseandroid.feature.authentication.domain.usecase.SignInByEmailPasswordUseCase
import com.rlebranchu.demosupabaseandroid.framework.domain.validation.EmailValidator
import com.rlebranchu.demosupabaseandroid.framework.domain.validation.NotBlankValidator
import com.rlebranchu.demosupabaseandroid.framework.presentation.model.SubmitStatus
import com.rlebranchu.demosupabaseandroid.framework.presentation.model.setValue
import com.rlebranchu.demosupabaseandroid.framework.presentation.model.touch
import com.rlebranchu.demosupabaseandroid.framework.presentation.model.validate
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SignInViewModel(
    private val signInByEmailPasswordUseCase: SignInByEmailPasswordUseCase
) : ViewModel() {

    private val emailValidator = EmailValidator()
    private val passwordValidator = NotBlankValidator()

    private val _state: MutableStateFlow<SignInState> = MutableStateFlow(
        value = SignInState(),
    )
    val state: StateFlow<SignInState> = _state.asStateFlow()

    fun setEmail(
        value: String,
    ) {
        _state.update {
            it.copy(
                email = it.email
                    .setValue(value)
                    .validate(emailValidator),
            )
        }
    }

    fun setPassword(
        value: String,
    ) {
        _state.update {
            it.copy(
                password = it.password
                    .setValue(value)
                    .validate(passwordValidator),
            )
        }
    }

    private fun setSubmitStatus(
        value: SubmitStatus,
    ) {
        _state.update {
            it.copy(
                submitStatus = value,
            )
        }
    }

    fun signIn() {
        // Mark all fields as touched to show validation errors
        _state.update {
            it.copy(
                email = it.email.touch().validate(emailValidator),
                password = it.password.touch().validate(passwordValidator),
            )
        }

        if (_state.value.isFormValid) {
            viewModelScope.launch(
                context = Dispatchers.IO,
            ) {
                setSubmitStatus(
                    value = SubmitStatus.Submitting,
                )
                signInByEmailPasswordUseCase(
                    email = state.value.email.value,
                    password = state.value.password.value,
                )
                    .onSuccess {
                        // Nothing to do, the app should react to the authentication state change
                    }
                    .onFailure {
                        setSubmitStatus(
                            value = SubmitStatus.Error(
                                messageRes = R.string.auth_signin_error,
                            ),
                        )
                    }
            }
        }
    }
}

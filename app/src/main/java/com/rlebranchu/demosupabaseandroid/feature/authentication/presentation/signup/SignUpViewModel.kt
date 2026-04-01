package com.rlebranchu.demosupabaseandroid.feature.authentication.presentation.signup

import com.rlebranchu.demosupabaseandroid.R
import com.rlebranchu.demosupabaseandroid.feature.authentication.domain.AuthenticationException
import com.rlebranchu.demosupabaseandroid.feature.authentication.domain.usecase.SignUpUseCase
import com.rlebranchu.demosupabaseandroid.framework.domain.validation.EmailValidator
import com.rlebranchu.demosupabaseandroid.framework.presentation.component.password.PasswordFormViewModel
import com.rlebranchu.demosupabaseandroid.framework.presentation.model.SubmitStatus
import com.rlebranchu.demosupabaseandroid.framework.presentation.model.setValue
import com.rlebranchu.demosupabaseandroid.framework.presentation.model.touch
import com.rlebranchu.demosupabaseandroid.framework.presentation.model.validate
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class SignUpViewModel(
    private val signUpUseCase: SignUpUseCase,
) : PasswordFormViewModel() {

    private val _state = MutableStateFlow<SignUpState>(SignUpState.EmailStep())
    val state: StateFlow<SignUpState> = _state.asStateFlow()

    private val emailValidator = EmailValidator()

    fun onEmailChanged(value: String) {
        _state.update { currentState ->
            when (currentState) {
                is SignUpState.EmailStep -> currentState.copy(
                    email = currentState.email
                        .setValue(value)
                        .validate(emailValidator),
                )

                is SignUpState.PasswordStep -> currentState.copy(
                    email = currentState.email
                        .setValue(value)
                        .validate(emailValidator),
                )
            }
        }
    }

    fun navigateToPasswordStep() {
        _state.update { currentState ->
            if (currentState is SignUpState.EmailStep) {
                val updatedEmail = currentState.email
                    .touch()
                    .validate(emailValidator)

                val updatedState = currentState.copy(email = updatedEmail)

                if (updatedState.canProceedToPassword) {
                    SignUpState.PasswordStep(email = updatedEmail)
                } else {
                    updatedState
                }
            } else {
                currentState
            }
        }
    }

    fun navigateBackToEmail() {
        _state.update { currentState ->
            if (currentState is SignUpState.PasswordStep) {
                SignUpState.EmailStep(email = currentState.email)
            } else {
                currentState
            }
        }
    }

    override suspend fun onFormSubmitted() {
        signUpUseCase(
            email = state.value.email.value,
            password = passwordState.value.password.value,
        )
            .onSuccess {
                setSubmitStatus(
                    value = SubmitStatus.Success(
                        messageRes = R.string.empty,
                    ),
                )
            }.onFailure { exception ->
                setSubmitStatus(
                    value =
                        when (exception) {
                            is AuthenticationException.UserAlreadyExistingException ->
                                SubmitStatus.Success(
                                    messageRes = R.string.empty,
                                )

                            else ->
                                SubmitStatus.Error(
                                    messageRes = R.string.auth_signup_error,
                                )
                        },
                )
            }
    }
}

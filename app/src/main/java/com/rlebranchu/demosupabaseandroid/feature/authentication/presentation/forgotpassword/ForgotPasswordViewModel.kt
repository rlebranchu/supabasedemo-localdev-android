package com.rlebranchu.demosupabaseandroid.feature.authentication.presentation.forgotpassword

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rlebranchu.demosupabaseandroid.R
import com.rlebranchu.demosupabaseandroid.feature.authentication.domain.usecase.ForgotPasswordUseCase
import com.rlebranchu.demosupabaseandroid.framework.domain.validation.EmailValidator
import com.rlebranchu.demosupabaseandroid.framework.presentation.model.SubmitStatus
import com.rlebranchu.demosupabaseandroid.framework.presentation.model.setValue
import com.rlebranchu.demosupabaseandroid.framework.presentation.model.touch
import com.rlebranchu.demosupabaseandroid.framework.presentation.model.validate
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ForgotPasswordViewModel(
    private val forgotPasswordUseCase: ForgotPasswordUseCase,
) : ViewModel() {

    private val emailValidator = EmailValidator()

    private val _state = MutableStateFlow(
        value = ForgotPasswordState(),
    )
    val state = _state.asStateFlow()

    fun setEmail(value: String) {
        _state.update {
            it.copy(
                email = it.email
                    .setValue(value)
                    .validate(emailValidator),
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

    fun askResetPasswordEmail() {
        // Mark field as touched to show validation errors
        _state.update {
            it.copy(
                email = it.email.touch().validate(emailValidator),
            )
        }

        if (_state.value.isFormValid) {
            viewModelScope.launch(
                context = Dispatchers.IO,
            ) {
                setSubmitStatus(
                    value = SubmitStatus.Submitting,
                )

                forgotPasswordUseCase(
                    email = _state.value.email.value,
                )
                    .onSuccess {
                        // Nothing to do, we treat as success even if the email doesn't exist for security reasons
                    }.onFailure { exception ->
                        // Log the error but don't show it to the user for security reasons
                    }
                // For security reasons, we always treat as success to avoid revealing if the email exists
                setSubmitStatus(
                    value = SubmitStatus.Success(
                        messageRes = R.string.empty,
                    ),
                )
            }
        }
    }
}

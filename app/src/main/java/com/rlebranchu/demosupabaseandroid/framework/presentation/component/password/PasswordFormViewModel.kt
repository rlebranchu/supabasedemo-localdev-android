package com.rlebranchu.demosupabaseandroid.framework.presentation.component.password

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rlebranchu.demosupabaseandroid.framework.domain.validation.PasswordConfirmationValidator
import com.rlebranchu.demosupabaseandroid.framework.domain.validation.PasswordValidator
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

abstract class PasswordFormViewModel : ViewModel() {

    private val passwordValidator = PasswordValidator()

    val _passwordState: MutableStateFlow<PasswordFormState> = MutableStateFlow(
        value = PasswordFormState(),
    )
    val passwordState: StateFlow<PasswordFormState> = _passwordState.asStateFlow()

    fun setPassword(
        value: String,
    ) {
        _passwordState.update { state ->
            val newPasswordField = state.password
                .setValue(value)
                .validate(passwordValidator)

            state.copy(
                password = newPasswordField,
                confirmPassword = state.confirmPassword
                    .validate(PasswordConfirmationValidator(value)),
            )
        }
    }

    fun setConfirmPassword(
        value: String,
    ) {
        _passwordState.update { state ->
            state.copy(
                confirmPassword = state.confirmPassword
                    .setValue(value)
                    .validate(PasswordConfirmationValidator(state.password.value)),
            )
        }
    }

    protected fun setSubmitStatus(
        value: SubmitStatus,
    ) {
        _passwordState.update {
            it.copy(
                submitStatus = value,
            )
        }
    }

    fun submitPassword() {
        // Mark all fields as touched to show validation errors
        _passwordState.update { state ->
            state.copy(
                password = state.password.touch().validate(passwordValidator),
                confirmPassword = state.confirmPassword.touch()
                    .validate(PasswordConfirmationValidator(state.password.value)),
            )
        }

        viewModelScope.launch(
            context = Dispatchers.IO,
        ) {
            if (_passwordState.value.passwordFormIsValid) {
                setSubmitStatus(
                    value = SubmitStatus.Submitting,
                )
                onFormSubmitted()
            }
        }
    }

    abstract suspend fun onFormSubmitted()
}

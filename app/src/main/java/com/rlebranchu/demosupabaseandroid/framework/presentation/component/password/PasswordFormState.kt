package com.rlebranchu.demosupabaseandroid.framework.presentation.component.password

import com.rlebranchu.demosupabaseandroid.framework.domain.validation.PasswordValidator
import com.rlebranchu.demosupabaseandroid.framework.presentation.model.FieldState
import com.rlebranchu.demosupabaseandroid.framework.presentation.model.SubmitStatus

data class PasswordFormState(
    val password: FieldState<String> = FieldState.initial(""),
    val confirmPassword: FieldState<String> = FieldState.initial(""),
    val submitStatus: SubmitStatus = SubmitStatus.Idle,
) {
    val passwordLengthEnough: Boolean
        get() = PasswordValidator.hasMinLength(password.value)

    val passwordHasDigit: Boolean
        get() = PasswordValidator.hasDigit(password.value)

    val passwordHasUpperCase: Boolean
        get() = PasswordValidator.hasUpperCase(password.value)

    val passwordHasLowerCase: Boolean
        get() = PasswordValidator.hasLowerCase(password.value)

    val passwordHasSpecialCharacter: Boolean
        get() = PasswordValidator.hasSpecialCharacter(password.value)

    val passwordFormIsValid: Boolean
        get() = password.isValid
                && confirmPassword.isValid
                && password.value == confirmPassword.value
}
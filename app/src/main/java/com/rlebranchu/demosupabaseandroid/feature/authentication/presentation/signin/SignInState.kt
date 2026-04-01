package com.rlebranchu.demosupabaseandroid.feature.authentication.presentation.signin

import com.rlebranchu.demosupabaseandroid.framework.presentation.model.FieldState
import com.rlebranchu.demosupabaseandroid.framework.presentation.model.SubmitStatus

data class SignInState(
    val email: FieldState<String> = FieldState.initial(""),
    val password: FieldState<String> = FieldState.initial(""),
    val submitStatus: SubmitStatus = SubmitStatus.Idle,
) {
    val isFormValid: Boolean
        get() = email.isValid && password.isValid
}
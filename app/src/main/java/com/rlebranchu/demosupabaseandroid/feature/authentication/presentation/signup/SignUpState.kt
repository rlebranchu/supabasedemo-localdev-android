package com.rlebranchu.demosupabaseandroid.feature.authentication.presentation.signup

import com.rlebranchu.demosupabaseandroid.framework.presentation.model.FieldState

sealed class SignUpState {
    abstract val email: FieldState<String>

    data class EmailStep(
        override val email: FieldState<String> = FieldState.initial(""),
    ) : SignUpState() {
        val canProceedToPassword: Boolean
            get() = email.isValid && email.isTouched
    }

    data class PasswordStep(
        override val email: FieldState<String>,
    ) : SignUpState()
}

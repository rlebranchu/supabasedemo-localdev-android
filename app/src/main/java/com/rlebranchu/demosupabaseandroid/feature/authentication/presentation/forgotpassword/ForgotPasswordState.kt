package com.rlebranchu.demosupabaseandroid.feature.authentication.presentation.forgotpassword

import com.rlebranchu.demosupabaseandroid.framework.presentation.model.FieldState
import com.rlebranchu.demosupabaseandroid.framework.presentation.model.SubmitStatus

data class ForgotPasswordState(
    val email: FieldState<String> = FieldState.initial(""),
    val submitStatus: SubmitStatus = SubmitStatus.Idle,
) {
    val isFormValid: Boolean
        get() = email.isValid
}
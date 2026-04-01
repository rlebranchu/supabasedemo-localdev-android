package com.rlebranchu.demosupabaseandroid.feature.authentication.domain

sealed class AuthenticationException : Exception() {
    data object UserAlreadyExistingException : AuthenticationException()
    data object SignInException : AuthenticationException()
    data object SignUpException : AuthenticationException()
    data object ForgotPasswordException : AuthenticationException()
    data object ResetPasswordSamePasswordException : AuthenticationException()
    data object ResetPasswordException : AuthenticationException()
    data object SignOutException : AuthenticationException()
}
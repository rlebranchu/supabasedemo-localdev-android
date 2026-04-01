package com.rlebranchu.demosupabaseandroid.feature.authentication.presentation.navigation

import kotlinx.serialization.Serializable

sealed interface AuthenticationNavigationKey {

    @Serializable
    data object Welcome : AuthenticationNavigationKey

    @Serializable
    data object SignIn : AuthenticationNavigationKey

    @Serializable
    data object SignUp : AuthenticationNavigationKey

    @Serializable
    data object ForgotPassword : AuthenticationNavigationKey
}
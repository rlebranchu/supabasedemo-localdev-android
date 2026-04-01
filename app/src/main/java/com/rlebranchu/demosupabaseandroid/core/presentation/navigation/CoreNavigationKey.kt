package com.rlebranchu.demosupabaseandroid.core.presentation.navigation

import androidx.navigation.NavController
import io.github.jan.supabase.auth.status.SessionStatus
import kotlinx.serialization.Serializable

sealed interface CoreNavigationKey {
    @Serializable
    data object Splash : CoreNavigationKey

    @Serializable
    data object Authentication : CoreNavigationKey

    @Serializable
    data object Profile : CoreNavigationKey

    @Serializable
    data object ResetPassword : CoreNavigationKey

    companion object {
        fun navigateToRoute(
            navController: NavController,
            sessionStatus: SessionStatus?,
            isResetPasswordFromDeepLink: Boolean,
        ): CoreNavigationKey =
            when (sessionStatus) {
                is SessionStatus.NotAuthenticated -> Authentication
                is SessionStatus.Authenticated ->
                    when {
                        isResetPasswordFromDeepLink -> ResetPassword
                        else -> Profile
                    }

                else -> Splash
            }
    }
}
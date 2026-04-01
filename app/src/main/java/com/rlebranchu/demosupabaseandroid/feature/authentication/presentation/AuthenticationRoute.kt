package com.rlebranchu.demosupabaseandroid.feature.authentication.presentation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navOptions
import com.rlebranchu.demosupabaseandroid.feature.authentication.presentation.forgotpassword.ForgotPasswordRoute
import com.rlebranchu.demosupabaseandroid.feature.authentication.presentation.navigation.AuthenticationNavigationKey
import com.rlebranchu.demosupabaseandroid.feature.authentication.presentation.signin.SignInRoute
import com.rlebranchu.demosupabaseandroid.feature.authentication.presentation.signup.SignUpRoute
import com.rlebranchu.demosupabaseandroid.feature.authentication.presentation.welcome.WelcomeRoute

@Composable
fun AuthenticationRoute() {
    AuthenticationScreen()
}

@Composable
fun AuthenticationScreen(
) {
    val navController = rememberNavController()

    val navigateTo: (AuthenticationNavigationKey) -> Unit = { key ->
        navController.navigate(
            route = key,
            navOptions = navOptions {
                popUpTo(
                    route = AuthenticationNavigationKey.Welcome,
                ) {
                    inclusive = false
                }
            }
        )
    }

    NavHost(
        navController = navController,
        startDestination = AuthenticationNavigationKey.Welcome,
    ) {
        composable<AuthenticationNavigationKey.Welcome> {
            WelcomeRoute(
                navigateToSignIn = {
                    navigateTo(AuthenticationNavigationKey.SignIn)
                },
                navigateToSignUp = {
                    navigateTo(AuthenticationNavigationKey.SignUp)
                },
            )
        }
        composable<AuthenticationNavigationKey.SignIn> {
            SignInRoute(
                navigateToBack = navController::popBackStack,
                navigateToSignUp = {
                    navigateTo(AuthenticationNavigationKey.SignUp)
                },
                navigateToForgotPassword = {
                    navigateTo(AuthenticationNavigationKey.ForgotPassword)
                }
            )
        }
        composable<AuthenticationNavigationKey.SignUp> {
            SignUpRoute(
                navigateToBack = navController::popBackStack,
                navigateToSignIn = {
                    navigateTo(AuthenticationNavigationKey.SignIn)
                },
            )
        }
        composable<AuthenticationNavigationKey.ForgotPassword> {
            ForgotPasswordRoute(
                navigateToBack = navController::popBackStack,
            )
        }
    }
}
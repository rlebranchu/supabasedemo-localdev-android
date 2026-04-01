package com.rlebranchu.demosupabaseandroid.core.presentation

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navOptions
import coil3.compose.setSingletonImageLoaderFactory
import com.rlebranchu.demosupabaseandroid.core.presentation.image.getAsyncImageLoader
import com.rlebranchu.demosupabaseandroid.core.presentation.navigation.CoreNavigationKey
import com.rlebranchu.demosupabaseandroid.feature.authentication.presentation.AuthenticationRoute
import com.rlebranchu.demosupabaseandroid.feature.authentication.presentation.resetpassword.ResetPasswordRoute
import com.rlebranchu.demosupabaseandroid.feature.profile.presentation.ProfileRoute
import com.rlebranchu.demosupabaseandroid.feature.splash.presentation.SplashRoute
import io.github.jan.supabase.SupabaseClient
import org.koin.compose.koinInject
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun CoreRoute() {

    // Define Coil3 image loader factory for the entire app (with Supabase configuration)
    val supabaseClient = koinInject<SupabaseClient>()
    setSingletonImageLoaderFactory { context ->
        getAsyncImageLoader(
            context = context,
            supabaseClient = supabaseClient,
        )
    }

    val navController = rememberNavController()

    val coreViewModel = koinViewModel<CoreViewModel>()
    val sessionStatus by coreViewModel.sessionStatus.collectAsStateWithLifecycle()
    val globalState by coreViewModel.globalState.collectAsStateWithLifecycle()

    val navigateTo: (CoreNavigationKey) -> Unit = { key ->
        navController.navigate(
            route = key,
            navOptions = navOptions {
                popUpTo(
                    route = CoreNavigationKey.Splash,
                ) {
                    inclusive = true
                }
            }
        )
    }

    LaunchedEffect(
        sessionStatus,
        globalState.isResetPasswordFromDeepLink,
    ) {
        navigateTo(
            CoreNavigationKey
                .navigateToRoute(
                    navController = navController,
                    sessionStatus = sessionStatus,
                    isResetPasswordFromDeepLink = globalState.isResetPasswordFromDeepLink,
                )
        )
    }

    MaterialTheme {
        NavHost(
            navController = navController,
            startDestination = CoreNavigationKey.Splash,
        ) {
            composable<CoreNavigationKey.Splash> {
                SplashRoute()
            }
            composable<CoreNavigationKey.Authentication> {
                AuthenticationRoute()
            }
            composable<CoreNavigationKey.ResetPassword> {
                ResetPasswordRoute()
            }
            composable<CoreNavigationKey.Profile> {
                ProfileRoute()
            }
        }
    }
}
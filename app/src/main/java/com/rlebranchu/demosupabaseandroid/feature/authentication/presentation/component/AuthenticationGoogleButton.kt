package com.rlebranchu.demosupabaseandroid.feature.authentication.presentation.component

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.rlebranchu.demosupabaseandroid.R
import com.rlebranchu.demosupabaseandroid.framework.presentation.component.Button
import io.github.aakira.napier.Napier
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.compose.auth.composable.NativeSignInResult
import io.github.jan.supabase.compose.auth.composable.rememberSignInWithGoogle
import io.github.jan.supabase.compose.auth.composeAuth
import org.koin.compose.koinInject

@Composable
fun AuthenticationGoogleButton() {

    val supabaseClient: SupabaseClient = koinInject()
    val googleOAuth = supabaseClient.composeAuth.rememberSignInWithGoogle(
        onResult = { result -> // Optional error handling
            when (result) {
                is NativeSignInResult.Success -> {
                    Napier.e("Signed in with Google successfully")
                }

                is NativeSignInResult.ClosedByUser -> {
                    Napier.e("Google sign in was closed by the user")
                }

                is NativeSignInResult.Error -> {
                    Napier.e("Error signing in with Google: ${result.exception}")
                }

                is NativeSignInResult.NetworkError -> {
                    Napier.e("Network error signing in with Google")
                }
            }
        },
        fallback = { // Optional: add custom error handling, not required by default
            Napier.e("Google sign in fallback")
        }
    )

    Button(
        text = R.string.auth_sign_by_google,
        onClick = googleOAuth::startFlow,
        modifier = Modifier.fillMaxWidth(),
    )
}
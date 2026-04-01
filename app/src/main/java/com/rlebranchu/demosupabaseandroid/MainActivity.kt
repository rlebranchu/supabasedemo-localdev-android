package com.rlebranchu.demosupabaseandroid

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.net.toUri
import com.rlebranchu.demosupabaseandroid.core.presentation.CoreRoute
import com.rlebranchu.demosupabaseandroid.core.state.GlobalStateManager
import io.github.aakira.napier.DebugAntilog
import io.github.aakira.napier.Napier
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.auth.OtpType
import io.github.jan.supabase.auth.handleDeeplinks
import org.koin.android.ext.android.inject

class MainActivity : ComponentActivity() {
    private val supabaseClient: SupabaseClient by inject()
    private val globalStateManager: GlobalStateManager by inject()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        Napier.base(DebugAntilog())

        // Handle deep link if the app is launched by it
        handleIntent(intent)

        enableEdgeToEdge()

        actionBar?.hide()

        setContent {
            CoreRoute()
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        handleIntent(intent)
    }

    private fun handleIntent(intent: Intent) {
        globalStateManager
            .setIsResetPasswordFromDeepLink(
                value =
                    intent.dataString
                        ?.replace("#", "?")
                        ?.toUri()
                        ?.let { uri ->
                            uri.getQueryParameter("type") == OtpType.Email.RECOVERY.type
                        } ?: false
            )
        supabaseClient
            .handleDeeplinks(
                intent = intent,
            )
    }
}
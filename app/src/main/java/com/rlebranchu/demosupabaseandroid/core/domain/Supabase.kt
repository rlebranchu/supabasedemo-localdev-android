package com.rlebranchu.demosupabaseandroid.core.domain

import com.rlebranchu.demosupabaseandroid.BuildConfig
import io.github.aakira.napier.Napier
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.annotations.SupabaseInternal
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.coil.Coil3Integration
import io.github.jan.supabase.compose.auth.ComposeAuth
import io.github.jan.supabase.compose.auth.googleNativeLogin
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.storage.Storage
import io.ktor.client.plugins.HttpSend
import io.ktor.client.plugins.plugin
import io.ktor.client.statement.bodyAsText
import kotlinx.serialization.json.Json

@OptIn(SupabaseInternal::class)
class Supabase {
    val client: SupabaseClient = createSupabaseClient(
        supabaseUrl = BuildConfig.SUPABASE_URL,
        supabaseKey = BuildConfig.SUPABASE_ANON_KEY,
    ) {
        install(
            plugin = Auth,
        ) {
            host = BuildConfig.HOST_SUPABASE_AUTH
            scheme = BuildConfig.APP_SCHEME
        }
        install(
            plugin = ComposeAuth
        ) {
            googleNativeLogin(
                serverClientId = BuildConfig.GOOGLE_OAUTH_KEY,
            )
        }
        install(
            plugin = Postgrest,
        )
        install(
            plugin = Storage,
        )
        install(
            plugin = Coil3Integration,
        )
    }


    init {
        require(
            value = client.pluginManager
                .getPluginOrNull(
                    provider = Auth,
                ) != null
        ) {
            "The Auth plugin must be installed on the Supabase client"
        }
        require(
            value = client.pluginManager
                .getPluginOrNull(
                    provider = Postgrest,
                ) != null
        ) {
            "The Postgrest plugin must be installed on the Supabase client"
        }
        require(
            value = client.pluginManager
                .getPluginOrNull(
                    provider = Storage,
                ) != null
        ) {
            "The Storage plugin must be installed on the Supabase client"
        }

        /**
         * Intercepts all HTTP requests and logs the response body if the status code is 400.
         */
        client.httpClient.httpClient
            .plugin(
                plugin = HttpSend,
            )
            .intercept { request ->
                val resp = execute(
                    requestBuilder = request,
                )
                val response = resp.response
                if (response.status.value == 400) {
                    val responseText = response.bodyAsText()
                    try {
                        val error =
                            Json {
                                coerceInputValues = true
                            }.decodeFromString<Map<String, String?>>(
                                string = responseText,
                            )
                        Napier.e(
                            message = "Error response from server :",
                            tag = "SupabaseClient",
                        )
                        Napier.e(
                            message = error.toString(),
                            tag = "SupabaseClient",
                        )
                    } catch (e: Exception) {
                        Napier.e(
                            message = "Failed to parse error response :",
                            throwable = e,
                            tag = "SupabaseClient",
                        )
                    }
                }
                resp
            }
    }
}
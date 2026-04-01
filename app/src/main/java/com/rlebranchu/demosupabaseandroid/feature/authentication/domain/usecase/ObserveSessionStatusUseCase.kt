package com.rlebranchu.demosupabaseandroid.feature.authentication.domain.usecase

import com.rlebranchu.demosupabaseandroid.feature.authentication.domain.repository.IAuthenticationRepository
import io.github.aakira.napier.Napier
import io.github.jan.supabase.auth.status.RefreshFailureCause
import io.github.jan.supabase.auth.status.SessionStatus
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class ObserveSessionStatusUseCase(
    private val authenticationRepository: IAuthenticationRepository,
) {
    operator fun invoke(): StateFlow<SessionStatus?> {
        return authenticationRepository.sessionStatus
            .map { status ->
                when (status) {
                    is SessionStatus.Initializing -> {
                        Napier.i("Initializing", tag = "Supabase Auth")
                        null
                    }

                    is SessionStatus.RefreshFailure -> {
                        when (status.cause) {
                            is RefreshFailureCause.NetworkError -> Napier.e("Network error occurred")
                            is RefreshFailureCause.InternalServerError -> Napier.e("Internal server error occurred")
                        }
                        null
                    }

                    is SessionStatus.Authenticated,
                    is SessionStatus.NotAuthenticated -> {
                        status
                    }
                }
            }
            .stateIn(
                scope = CoroutineScope(Dispatchers.Main),
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = null
            )
    }
}

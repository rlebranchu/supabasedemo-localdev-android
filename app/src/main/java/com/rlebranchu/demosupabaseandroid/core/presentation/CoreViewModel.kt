package com.rlebranchu.demosupabaseandroid.core.presentation

import androidx.lifecycle.ViewModel
import com.rlebranchu.demosupabaseandroid.core.state.GlobalStateManager
import com.rlebranchu.demosupabaseandroid.feature.authentication.domain.usecase.ObserveSessionStatusUseCase

class CoreViewModel(
    observeSessionStatusUseCase: ObserveSessionStatusUseCase,
    globalStateManager: GlobalStateManager,
) : ViewModel() {
    val sessionStatus = observeSessionStatusUseCase()
    val globalState = globalStateManager.state
}
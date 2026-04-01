package com.rlebranchu.demosupabaseandroid.core.state

import com.rlebranchu.demosupabaseandroid.core.model.GlobalState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class GlobalStateManager {
    private val _state = MutableStateFlow(GlobalState())
    val state: StateFlow<GlobalState> = _state.asStateFlow()

    fun setIsResetPasswordFromDeepLink(
        value: Boolean,
    ) {
        _state.update {
            it.copy(
                isResetPasswordFromDeepLink = value,
            )
        }
    }
}
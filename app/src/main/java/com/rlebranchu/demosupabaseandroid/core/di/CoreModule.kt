package com.rlebranchu.demosupabaseandroid.core.di

import com.rlebranchu.demosupabaseandroid.core.domain.Supabase
import com.rlebranchu.demosupabaseandroid.core.presentation.CoreViewModel
import com.rlebranchu.demosupabaseandroid.core.state.GlobalStateManager
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val coreModule = module {
    single {
        GlobalStateManager()
    }
    single {
        Supabase().client
    }
    viewModel {
        CoreViewModel(
            observeSessionStatusUseCase = get(),
            globalStateManager = get(),
        )
    }
}
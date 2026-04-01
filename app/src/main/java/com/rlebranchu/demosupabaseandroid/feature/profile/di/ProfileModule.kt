package com.rlebranchu.demosupabaseandroid.feature.profile.di

import com.rlebranchu.demosupabaseandroid.feature.profile.data.remote.ProfileRemoteDataSource
import com.rlebranchu.demosupabaseandroid.feature.profile.data.repository.ProfileRepositoryImpl
import com.rlebranchu.demosupabaseandroid.feature.profile.domain.repository.IProfileRepository
import com.rlebranchu.demosupabaseandroid.feature.profile.domain.usecase.GetCurrentUserProfileUseCase
import com.rlebranchu.demosupabaseandroid.feature.profile.domain.usecase.SignOutUseCase
import com.rlebranchu.demosupabaseandroid.feature.profile.domain.usecase.UpdateUsernameUseCase
import com.rlebranchu.demosupabaseandroid.feature.profile.domain.usecase.UploadAvatarUseCase
import com.rlebranchu.demosupabaseandroid.feature.profile.presentation.ProfileViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val profileModule = module {
    // Data Sources
    single {
        ProfileRemoteDataSource(
            supabaseClient = get(),
        )
    }

    // Repository
    single<IProfileRepository> {
        ProfileRepositoryImpl(
            remoteDataSource = get(),
        )
    }

    // Use Cases
    factory {
        GetCurrentUserProfileUseCase(
            profileRepository = get(),
        )
    }
    factory {
        UpdateUsernameUseCase(
            profileRepository = get(),
        )
    }
    factory {
        UploadAvatarUseCase(
            profileRepository = get(),
        )
    }
    factory {
        SignOutUseCase(
            authenticationRepository = get(),
        )
    }

    // ViewModels
    viewModel {
        ProfileViewModel(
            getCurrentUserProfileUseCase = get(),
            updateUsernameUseCase = get(),
            uploadAvatarUseCase = get(),
            signOutUseCase = get(),
        )
    }
}

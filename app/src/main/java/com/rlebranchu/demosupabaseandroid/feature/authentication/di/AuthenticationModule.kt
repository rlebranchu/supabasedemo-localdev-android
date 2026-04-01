package com.rlebranchu.demosupabaseandroid.feature.authentication.di

import com.rlebranchu.demosupabaseandroid.feature.authentication.data.remote.AuthenticationRemoteDataSource
import com.rlebranchu.demosupabaseandroid.feature.authentication.data.repository.AuthenticationRepositoryImpl
import com.rlebranchu.demosupabaseandroid.feature.authentication.domain.repository.IAuthenticationRepository
import com.rlebranchu.demosupabaseandroid.feature.authentication.domain.usecase.ForgotPasswordUseCase
import com.rlebranchu.demosupabaseandroid.feature.authentication.domain.usecase.ObserveSessionStatusUseCase
import com.rlebranchu.demosupabaseandroid.feature.authentication.domain.usecase.ResetPasswordUseCase
import com.rlebranchu.demosupabaseandroid.feature.authentication.domain.usecase.SignInByEmailPasswordUseCase
import com.rlebranchu.demosupabaseandroid.feature.authentication.domain.usecase.SignInBySignUpTokensUseCase
import com.rlebranchu.demosupabaseandroid.feature.authentication.domain.usecase.SignOutUseCase
import com.rlebranchu.demosupabaseandroid.feature.authentication.domain.usecase.SignUpUseCase
import com.rlebranchu.demosupabaseandroid.feature.authentication.presentation.forgotpassword.ForgotPasswordViewModel
import com.rlebranchu.demosupabaseandroid.feature.authentication.presentation.resetpassword.ResetPasswordViewModel
import com.rlebranchu.demosupabaseandroid.feature.authentication.presentation.signin.SignInViewModel
import com.rlebranchu.demosupabaseandroid.feature.authentication.presentation.signup.SignUpViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val authenticationModule = module {
    // Data Sources
    single {
        AuthenticationRemoteDataSource(
            supabaseClient = get(),
        )
    }

    // Repository
    single<IAuthenticationRepository> {
        AuthenticationRepositoryImpl(
            remoteDataSource = get(),
        )
    }

    // Use Cases
    factory {
        SignInByEmailPasswordUseCase(
            authenticationRepository = get(),
        )
    }
    factory {
        SignInBySignUpTokensUseCase(
            authenticationRepository = get(),
        )
    }
    factory {
        SignUpUseCase(
            authenticationRepository = get(),
        )
    }
    factory {
        ForgotPasswordUseCase(
            authenticationRepository = get(),
        )
    }
    factory {
        ResetPasswordUseCase(
            authenticationRepository = get(),
        )
    }
    factory {
        SignOutUseCase(
            authenticationRepository = get(),
        )
    }
    single {
        ObserveSessionStatusUseCase(
            authenticationRepository = get(),
        )
    }

    // ViewModels
    viewModel {
        SignInViewModel(
            signInByEmailPasswordUseCase = get(),
        )
    }
    viewModel {
        SignUpViewModel(
            signUpUseCase = get(),
        )
    }
    viewModel {
        ForgotPasswordViewModel(
            forgotPasswordUseCase = get(),
        )
    }
    viewModel {
        ResetPasswordViewModel(
            resetPasswordUseCase = get(),
            signOutUseCase = get(),
            globalStateManager = get(),
        )
    }
}
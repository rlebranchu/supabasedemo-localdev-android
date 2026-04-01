package com.rlebranchu.demosupabaseandroid.feature.authentication.presentation.signin

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.rlebranchu.demosupabaseandroid.R
import com.rlebranchu.demosupabaseandroid.framework.presentation.component.Button
import com.rlebranchu.demosupabaseandroid.framework.presentation.component.Text
import com.rlebranchu.demosupabaseandroid.framework.presentation.component.input.PasswordTextField
import com.rlebranchu.demosupabaseandroid.framework.presentation.component.input.TextField
import com.rlebranchu.demosupabaseandroid.framework.presentation.component.scaffold.Scaffold
import com.rlebranchu.demosupabaseandroid.framework.presentation.component.scaffold.TopAppBar
import com.rlebranchu.demosupabaseandroid.framework.presentation.component.scaffold.model.BackButton
import com.rlebranchu.demosupabaseandroid.framework.presentation.model.SubmitStatus
import com.rlebranchu.demosupabaseandroid.framework.presentation.theme.largePadding
import com.rlebranchu.demosupabaseandroid.framework.presentation.theme.scaffoldContentPadding
import com.rlebranchu.demosupabaseandroid.framework.presentation.theme.smallPadding
import com.rlebranchu.demosupabaseandroid.framework.presentation.theme.xSmallPadding
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun SignInRoute(
    navigateToBack: () -> Unit,
    navigateToSignUp: () -> Unit,
    navigateToForgotPassword: () -> Unit,
) {
    val viewModel: SignInViewModel = koinViewModel()
    val state by viewModel.state.collectAsStateWithLifecycle()

    SignInScreen(
        state = state,
        onEmailChange = viewModel::setEmail,
        onPasswordChange = viewModel::setPassword,
        onSignIn = viewModel::signIn,
        navigateToBack = navigateToBack,
        navigateToSignUp = navigateToSignUp,
        navigateToForgotPassword = navigateToForgotPassword,
    )
}

@Composable
private fun SignInScreen(
    state: SignInState,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onSignIn: () -> Unit,
    navigateToBack: () -> Unit,
    navigateToSignUp: () -> Unit,
    navigateToForgotPassword: () -> Unit,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                backButton = BackButton(
                    text = R.string.back,
                    onClick = navigateToBack,
                )
            )
        },
        snackbarData = state.submitStatus.snackbar,
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(
                    paddingValues = paddingValues,
                )
                .fillMaxSize()
                .verticalScroll(
                    state = rememberScrollState(),
                )
                .padding(
                    all = scaffoldContentPadding,
                ),
            verticalArrangement = Arrangement
                .spacedBy(
                    space = largePadding,
                ),
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement
                    .spacedBy(
                        space = smallPadding,
                    )
            ) {
                Text(
                    text = stringResource(
                        id = R.string.auth_signin_title,
                    ),
                    style = MaterialTheme.typography.headlineSmall,
                    bold = true,
                )
                Text(
                    text = stringResource(
                        id = R.string.auth_signin_description,
                    ),
                    style = MaterialTheme.typography.bodySmall,
                    textAlign = TextAlign.Center,
                )
            }
            TextField(
                value = state.email.value,
                onValueChange = onEmailChange,
                label = R.string.auth_email,
                keyboardType = KeyboardType.Email,
                keyboardOptions = KeyboardOptions(
                    imeAction = ImeAction.Next,
                ),
                isError = state.email.showError,
                errorMessage = state.email.error?.messageRes,
                modifier = Modifier.fillMaxWidth(),
            )
            Column(
                verticalArrangement = Arrangement
                    .spacedBy(
                        space = xSmallPadding,
                    ),
                horizontalAlignment = Alignment.End,
            ) {
                PasswordTextField(
                    value = state.password.value,
                    label = R.string.auth_password,
                    onValueChange = onPasswordChange,
                    modifier = Modifier.fillMaxWidth(),
                )
                Text(
                    text = stringResource(
                        id = R.string.auth_forgotten_password,
                    ),
                    style = MaterialTheme.typography.bodySmall,
                    underline = true,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .padding(
                            end = smallPadding,
                        )
                        .clickable(
                            onClick = navigateToForgotPassword,
                        )
                )
            }
            Button(
                text = R.string.sign_in,
                loading = state.submitStatus is SubmitStatus.Submitting,
                enabled = state.isFormValid,
                onClick = onSignIn,
                modifier = Modifier.fillMaxWidth(),
            )
            Text(
                text = stringResource(
                    id = R.string.auth_signup_indication,
                ),
                style = MaterialTheme.typography.bodySmall,
                underline = true,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(
                        onClick = navigateToSignUp,
                    ),
            )
        }
    }
}
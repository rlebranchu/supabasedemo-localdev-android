package com.rlebranchu.demosupabaseandroid.feature.authentication.presentation.forgotpassword

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.rlebranchu.demosupabaseandroid.R
import com.rlebranchu.demosupabaseandroid.framework.presentation.component.Button
import com.rlebranchu.demosupabaseandroid.framework.presentation.component.Text
import com.rlebranchu.demosupabaseandroid.framework.presentation.component.dialog.Dialog
import com.rlebranchu.demosupabaseandroid.framework.presentation.component.input.TextField
import com.rlebranchu.demosupabaseandroid.framework.presentation.component.scaffold.Scaffold
import com.rlebranchu.demosupabaseandroid.framework.presentation.component.scaffold.TopAppBar
import com.rlebranchu.demosupabaseandroid.framework.presentation.component.scaffold.model.BackButton
import com.rlebranchu.demosupabaseandroid.framework.presentation.model.SubmitStatus
import com.rlebranchu.demosupabaseandroid.framework.presentation.theme.largePadding
import com.rlebranchu.demosupabaseandroid.framework.presentation.theme.scaffoldContentPadding
import com.rlebranchu.demosupabaseandroid.framework.presentation.theme.smallPadding
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun ForgotPasswordRoute(
    navigateToBack: () -> Unit,
) {
    val viewModel: ForgotPasswordViewModel = koinViewModel()
    val state by viewModel.state.collectAsStateWithLifecycle()

    ForgotPasswordScreen(
        state = state,
        onEmailChange = viewModel::setEmail,
        onSubmit = viewModel::askResetPasswordEmail,
        navigateToBack = navigateToBack,
    )
}

@Composable
private fun ForgotPasswordScreen(
    state: ForgotPasswordState,
    onEmailChange: (String) -> Unit,
    onSubmit: () -> Unit,
    navigateToBack: () -> Unit,
) {
    // Show dialog on success
    Dialog(
        title = stringResource(
            id = R.string.reset_password_email_confirmation_title,
        ),
        description = stringResource(
            id = R.string.reset_password_email_confirmation_description,
        ),
        icon = Icons.Filled.Email,
        isOpened = state.submitStatus is SubmitStatus.Success,
        cancelButtonText = R.string.agree,
        onCancelButton = navigateToBack,
    )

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
                        id = R.string.reset_password_title,
                    ),
                    style = MaterialTheme.typography.headlineSmall,
                    textAlign = TextAlign.Center,
                    bold = true,
                )
                Text(
                    text = stringResource(
                        id = R.string.reset_password_email_description,
                    ),
                    style = MaterialTheme.typography.bodySmall,
                    textAlign = TextAlign.Center,
                )
            }
            TextField(
                value = state.email.value,
                label = R.string.auth_email,
                required = true,
                keyboardType = KeyboardType.Email,
                onValueChange = onEmailChange,
                isError = state.email.showError,
                errorMessage = state.email.error?.messageRes,
                modifier = Modifier.fillMaxWidth(),
            )
            Button(
                text = R.string.confirm,
                onClick = onSubmit,
                loading = state.submitStatus is SubmitStatus.Submitting,
                enabled = state.isFormValid,
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}
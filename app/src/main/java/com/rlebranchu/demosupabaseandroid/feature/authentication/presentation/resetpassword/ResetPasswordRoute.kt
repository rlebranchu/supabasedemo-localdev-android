package com.rlebranchu.demosupabaseandroid.feature.authentication.presentation.resetpassword

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.rlebranchu.demosupabaseandroid.R
import com.rlebranchu.demosupabaseandroid.framework.presentation.component.Text
import com.rlebranchu.demosupabaseandroid.framework.presentation.component.dialog.Dialog
import com.rlebranchu.demosupabaseandroid.framework.presentation.component.password.PasswordForm
import com.rlebranchu.demosupabaseandroid.framework.presentation.component.scaffold.Scaffold
import com.rlebranchu.demosupabaseandroid.framework.presentation.component.scaffold.TopAppBar
import com.rlebranchu.demosupabaseandroid.framework.presentation.component.scaffold.model.BackButton
import com.rlebranchu.demosupabaseandroid.framework.presentation.model.SubmitStatus
import com.rlebranchu.demosupabaseandroid.framework.presentation.theme.largePadding
import com.rlebranchu.demosupabaseandroid.framework.presentation.theme.scaffoldContentPadding
import com.rlebranchu.demosupabaseandroid.framework.presentation.theme.smallPadding
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun ResetPasswordRoute() {
    val viewModel: ResetPasswordViewModel = koinViewModel()

    DisposableEffect(Unit) {
        onDispose {
            viewModel.resetAppState()
        }
    }

    ResetPasswordScreen(
        viewModel = viewModel,
        navigateToBack = viewModel::resetAppState,
    )
}

@Composable
private fun ResetPasswordScreen(
    viewModel: ResetPasswordViewModel,
    navigateToBack: () -> Unit,
) {
    val state by viewModel.passwordState.collectAsStateWithLifecycle()

    Dialog(
        title = stringResource(
            id = R.string.reset_password_succeed_title,
        ),
        description = stringResource(
            id = R.string.reset_password_succeed_description,
        ),
        icon = Icons.Filled.CheckCircle,
        isOpened = state.submitStatus is SubmitStatus.Success,
        cancelButtonText = R.string.agree,
        onCancelButton = navigateToBack,
    )

    Scaffold(
        topBar = {
            TopAppBar(
                backButton = BackButton(
                    text = R.string.cancel,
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
                        id = R.string.reset_password_password_description,
                    ),
                    style = MaterialTheme.typography.bodySmall,
                    textAlign = TextAlign.Center,
                )
                Text(
                    text = stringResource(
                        id = R.string.reset_password_password_precision,
                    ),
                    style = MaterialTheme.typography.bodySmall,
                    textAlign = TextAlign.Center,
                )
            }
            PasswordForm(
                viewModel = viewModel,
                submitButtonText = R.string.reset,
            )
        }
    }
}

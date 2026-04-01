package com.rlebranchu.demosupabaseandroid.feature.authentication.presentation.signup

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.clickable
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
import com.rlebranchu.demosupabaseandroid.framework.presentation.component.password.PasswordForm
import com.rlebranchu.demosupabaseandroid.framework.presentation.component.password.PasswordFormViewModel
import com.rlebranchu.demosupabaseandroid.framework.presentation.component.scaffold.Scaffold
import com.rlebranchu.demosupabaseandroid.framework.presentation.component.scaffold.TopAppBar
import com.rlebranchu.demosupabaseandroid.framework.presentation.component.scaffold.model.BackButton
import com.rlebranchu.demosupabaseandroid.framework.presentation.model.SubmitStatus
import com.rlebranchu.demosupabaseandroid.framework.presentation.theme.largePadding
import com.rlebranchu.demosupabaseandroid.framework.presentation.theme.scaffoldContentPadding
import com.rlebranchu.demosupabaseandroid.framework.presentation.theme.smallPadding
import org.koin.compose.viewmodel.koinViewModel


@Composable
fun SignUpRoute(
    navigateToBack: () -> Unit,
    navigateToSignIn: () -> Unit,
) {
    val viewModel: SignUpViewModel = koinViewModel()

    SignUpScreen(
        viewModel = viewModel,
        navigateToBack = navigateToBack,
        navigateToSignIn = navigateToSignIn,
    )
}

@Composable
private fun SignUpScreen(
    viewModel: SignUpViewModel,
    navigateToBack: () -> Unit,
    navigateToSignIn: () -> Unit,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val passwordState by viewModel.passwordState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                backButton = BackButton(
                    text = R.string.back,
                    onClick = when (state) {
                        is SignUpState.EmailStep -> navigateToBack
                        is SignUpState.PasswordStep -> viewModel::navigateBackToEmail
                    },
                ),
            )
        },
        snackbarData = passwordState.submitStatus.snackbar,
    ) { paddingValues ->
        AnimatedContent(
            targetState = state,
            label = "SignUpStepTransition",
            transitionSpec = {
                fadeIn(animationSpec = tween(100, delayMillis = 90))
                    .togetherWith(fadeOut(animationSpec = tween(90)))
            },
            contentKey = { it::class }
        ) { currentState ->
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
                when (currentState) {
                    is SignUpState.EmailStep -> {
                        SignUpEmailScreen(
                            state = currentState,
                            onEmailChanged = viewModel::onEmailChanged,
                            onSubmitButtonClick = viewModel::navigateToPasswordStep,
                        )
                    }

                    is SignUpState.PasswordStep -> {
                        SignUpPasswordScreen(
                            viewModel = viewModel,
                            onSubmitDialog = navigateToSignIn,
                        )
                    }
                }
                Text(
                    text = stringResource(
                        id = R.string.auth_signin_indication,
                    ),
                    style = MaterialTheme.typography.bodySmall,
                    underline = true,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(
                            onClick = navigateToSignIn,
                        )
                )
            }
        }
    }
}

@Composable
private fun SignUpEmailScreen(
    state: SignUpState.EmailStep,
    onEmailChanged: (String) -> Unit,
    onSubmitButtonClick: () -> Unit,
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement
            .spacedBy(
                space = smallPadding,
            ),
    ) {
        Text(
            text = stringResource(
                id = R.string.auth_signup_title,
            ),
            style = MaterialTheme.typography.headlineSmall,
            bold = true,
        )
        Text(
            text = stringResource(
                id = R.string.auth_signup_email_description,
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
        onValueChange = onEmailChanged,
        isError = state.email.showError,
        errorMessage = state.email.error?.messageRes,
        modifier = Modifier.fillMaxWidth(),
    )
    Button(
        text = R.string.next,
        onClick = onSubmitButtonClick,
        enabled = state.email.isValid || !state.email.isTouched,
        modifier = Modifier.fillMaxWidth(),
    )
}

@Composable
private fun SignUpPasswordScreen(
    viewModel: PasswordFormViewModel,
    onSubmitDialog: () -> Unit,
) {
    val state by viewModel.passwordState.collectAsStateWithLifecycle()

    Dialog(
        title = stringResource(
            id = R.string.auth_signup_email_confirmation_title,
        ),
        description = stringResource(
            id = R.string.auth_signup_email_confirmation_description,
        ),
        icon = Icons.Filled.Email,
        isOpened = state.submitStatus is SubmitStatus.Success,
        cancelButtonText = R.string.agree,
        onCancelButton = onSubmitDialog,
    )

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement
            .spacedBy(
                space = smallPadding,
            )
    ) {
        Text(
            text = stringResource(
                id = R.string.auth_signup_title,
            ),
            style = MaterialTheme.typography.headlineSmall,
            bold = true,
        )
        Text(
            text = stringResource(
                id = R.string.auth_signup_password_description,
            ),
            style = MaterialTheme.typography.bodySmall,
            textAlign = TextAlign.Center,
        )
    }
    PasswordForm(
        viewModel = viewModel,
        submitButtonText = R.string.sign_up,
    )
}

package com.rlebranchu.demosupabaseandroid.framework.presentation.component.password

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Circle
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.rlebranchu.demosupabaseandroid.R
import com.rlebranchu.demosupabaseandroid.framework.presentation.component.Button
import com.rlebranchu.demosupabaseandroid.framework.presentation.component.Text
import com.rlebranchu.demosupabaseandroid.framework.presentation.component.input.PasswordTextField
import com.rlebranchu.demosupabaseandroid.framework.presentation.model.SubmitStatus
import com.rlebranchu.demosupabaseandroid.framework.presentation.theme.largePadding
import com.rlebranchu.demosupabaseandroid.framework.presentation.theme.mediumSize
import com.rlebranchu.demosupabaseandroid.framework.presentation.theme.smallPadding
import com.rlebranchu.demosupabaseandroid.framework.presentation.theme.xSmallPadding

@Composable
fun PasswordForm(
    viewModel: PasswordFormViewModel,
    @StringRes submitButtonText: Int,
) {
    val state by viewModel.passwordState.collectAsStateWithLifecycle()

    Column(
        verticalArrangement = Arrangement
            .spacedBy(
                space = largePadding,
            ),
    ) {
        PasswordTextField(
            value = state.password.value,
            label = R.string.password_password,
            required = true,
            onValueChange = viewModel::setPassword,
            isError = state.password.showError,
            errorMessage = state.password.error?.messageRes,
            modifier = Modifier.fillMaxWidth(),
        )
        Column(
            verticalArrangement = Arrangement
                .spacedBy(
                    smallPadding,
                ),
        ) {
            Row(
                horizontalArrangement = Arrangement
                    .spacedBy(
                        space = smallPadding,
                    ),
            ) {
                CheckPasswordRuleIndicator(
                    text = stringResource(
                        id = R.string.password_form_rule_digit,
                    ),
                    isCorrect = state.passwordHasDigit,
                )
                CheckPasswordRuleIndicator(
                    text = stringResource(
                        id = R.string.password_form_rule_specialchar,
                    ),
                    isCorrect = state.passwordHasSpecialCharacter,
                )
            }
            Row(
                horizontalArrangement = Arrangement
                    .spacedBy(
                        space = smallPadding,
                    ),
            ) {
                CheckPasswordRuleIndicator(
                    text = stringResource(
                        id = R.string.password_form_rule_lowercase,
                    ),
                    isCorrect = state.passwordHasLowerCase,
                )
                CheckPasswordRuleIndicator(
                    text = stringResource(
                        id = R.string.password_form_rule_uppercase,
                    ),
                    isCorrect = state.passwordHasUpperCase,
                )
            }
            Row(
                horizontalArrangement = Arrangement
                    .spacedBy(
                        space = smallPadding,
                    ),
            ) {
                CheckPasswordRuleIndicator(
                    text = stringResource(
                        id = R.string.password_form_rule_length,
                    ),
                    isCorrect = state.passwordLengthEnough,
                )
            }
        }
        PasswordTextField(
            value = state.confirmPassword.value,
            label = R.string.password_confirm_password,
            required = true,
            onValueChange = viewModel::setConfirmPassword,
            modifier = Modifier.fillMaxWidth(),
        )
        Column(
            verticalArrangement = Arrangement
                .spacedBy(
                    space = xSmallPadding,
                ),
        ) {
            Button(
                text = submitButtonText,
                onClick = {
                    viewModel.submitPassword()
                },
                loading = state.submitStatus == SubmitStatus.Submitting,
                enabled = state.passwordFormIsValid,
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}

@Composable
private fun CheckPasswordRuleIndicator(
    text: String,
    isCorrect: Boolean,
) {
    Row(
        horizontalArrangement = Arrangement
            .spacedBy(
                space = xSmallPadding,
            ),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            imageVector =
                if (isCorrect)
                    Icons.Outlined.CheckCircle
                else
                    Icons.Outlined.Circle,
            contentDescription = null,
            modifier = Modifier
                .size(
                    size = mediumSize,
                )
        )
        Text(
            text = text,
            style = MaterialTheme.typography.bodySmall,
        )
    }
}
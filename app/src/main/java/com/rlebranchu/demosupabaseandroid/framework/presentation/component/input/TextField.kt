package com.rlebranchu.demosupabaseandroid.framework.presentation.component.input

import androidx.annotation.StringRes
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.VisualTransformation

@Composable
fun TextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    @StringRes label: Int? = null,
    singleLine: Boolean = true,
    required: Boolean = false,
    @StringRes placeholder: Int? = null,
    trailingIcon: @Composable (() -> Unit)? = null,
    isError: Boolean = false,
    @StringRes errorMessage: Int? = null,
    keyboardType: KeyboardType = KeyboardType.Text,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    visualTransformation: VisualTransformation = VisualTransformation.None,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = label?.let {
            {
                Text(
                    text = "${stringResource(id = it)} ${if (required) "*" else ""}",
                )
            }
        },
        placeholder = placeholder?.let {
            {
                Text(
                    text = stringResource(
                        id = it,
                    )
                )
            }
        },
        trailingIcon = trailingIcon,
        isError = isError,
        supportingText = if (isError && errorMessage != null) {
            {
                Text(
                    text = stringResource(
                        id = errorMessage,
                    ),
                    color = MaterialTheme.colorScheme.error,
                )
            }
        } else null,
        singleLine = singleLine,
        visualTransformation = visualTransformation,
        keyboardOptions = keyboardOptions.copy(
            keyboardType = keyboardType,
        ),
        keyboardActions = keyboardActions,
        modifier = modifier,
    )
}

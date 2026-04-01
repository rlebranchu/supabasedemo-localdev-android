package com.rlebranchu.demosupabaseandroid.framework.presentation.component.input

import androidx.annotation.StringRes
import androidx.compose.foundation.clickable
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation

@Composable
fun PasswordTextField(
    value: String,
    @StringRes label: Int? = null,
    modifier: Modifier = Modifier,
    onValueChange: (String) -> Unit,
    singleLine: Boolean = true,
    required: Boolean = false,
    @StringRes placeholder: Int? = null,
    isError: Boolean = false,
    @StringRes errorMessage: Int? = null,
    keyboardType: KeyboardType = KeyboardType.Text,
    keyboardOptions: KeyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
    keyboardActions: KeyboardActions = KeyboardActions(
        onDone = { }
    ),
) {
    var passwordVisible by remember { mutableStateOf(false) }

    TextField(
        value = value,
        label = label,
        modifier = modifier,
        onValueChange = onValueChange,
        singleLine = singleLine,
        required = required,
        placeholder = placeholder,
        trailingIcon = {
            Icon(
                imageVector =
                    if (passwordVisible) Icons.Filled.Visibility
                    else Icons.Filled.VisibilityOff,
                contentDescription = null,
                modifier = Modifier.clickable { passwordVisible = !passwordVisible }
            )
        },
        isError = isError,
        errorMessage = errorMessage,
        keyboardType = keyboardType,
        keyboardOptions = keyboardOptions,
        keyboardActions = keyboardActions,
        visualTransformation =
            if (passwordVisible) VisualTransformation.None
            else PasswordVisualTransformation()
    )
}
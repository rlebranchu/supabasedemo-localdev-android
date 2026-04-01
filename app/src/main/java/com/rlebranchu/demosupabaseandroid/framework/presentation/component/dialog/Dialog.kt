package com.rlebranchu.demosupabaseandroid.framework.presentation.component.dialog

import androidx.annotation.StringRes
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource

@Composable
fun Dialog(
    title: String,
    description: String,
    icon: ImageVector? = null,
    isOpened: Boolean,
    @StringRes cancelButtonText: Int,
    onCancelButton: () -> Unit,
    @StringRes confirmButtonText: Int? = null,
    onConfirmButton: (() -> Unit)? = null,
) {
    if (isOpened) {
        AlertDialog(
            onDismissRequest = onCancelButton,
            title = {
                Text(
                    text = title,
                )
            },
            text = {
                Text(
                    text = description,
                )
            },
            icon = icon?.let {
                {
                    Icon(
                        imageVector = it,
                        contentDescription = null,
                    )
                }
            },
            confirmButton = {
                if (confirmButtonText != null && onConfirmButton != null) {
                    TextButton(
                        onClick = onConfirmButton,
                    ) {
                        Text(
                            text = stringResource(
                                id = confirmButtonText,
                            ),
                        )
                    }
                }
            },
            dismissButton = {
                TextButton(
                    onClick = onCancelButton,
                ) {
                    Text(
                        text = stringResource(
                            id = cancelButtonText,
                        ),
                    )
                }
            },
        )
    }
}

package com.rlebranchu.demosupabaseandroid.framework.presentation.model

import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.rlebranchu.demosupabaseandroid.framework.presentation.component.snackbar.model.SnackbarData
import com.rlebranchu.demosupabaseandroid.framework.presentation.component.snackbar.model.SnackbarType

sealed interface SubmitStatus {

    data object Idle : SubmitStatus

    data object Submitting : SubmitStatus

    data class Success(
        @StringRes val messageRes: Int,
    ) : SubmitStatus

    data class Error(
        @StringRes val messageRes: Int,
    ) : SubmitStatus

    val snackbar: SnackbarData?
        @Composable
        get() = when (this) {
            is Idle -> null
            is Submitting -> null
            is Success -> SnackbarType.Success to messageRes
            is Error -> SnackbarType.Error to messageRes
        }?.let { (type, messageRes) ->
            SnackbarData(
                message = stringResource(
                    id = messageRes,
                ),
                type = type,
            )
        }
}
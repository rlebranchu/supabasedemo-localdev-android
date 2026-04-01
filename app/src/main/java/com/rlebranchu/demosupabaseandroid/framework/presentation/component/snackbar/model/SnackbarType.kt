package com.rlebranchu.demosupabaseandroid.framework.presentation.component.snackbar.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Error
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

sealed interface SnackbarType {
    val icon: ImageVector

    @get:Composable
    val tint: Color

    object Info : SnackbarType {
        override val icon: ImageVector
            get() = Icons.Rounded.Info

        override val tint: Color
            @Composable
            get() = Color.White
    }

    object Success : SnackbarType {
        override val icon: ImageVector
            get() = Icons.Rounded.CheckCircle

        override val tint: Color
            @Composable
            get() = MaterialTheme.colorScheme.primary
    }

    object Error : SnackbarType {
        override val icon: ImageVector
            get() = Icons.Rounded.Error

        override val tint: Color
            @Composable
            get() = MaterialTheme.colorScheme.error
    }
}
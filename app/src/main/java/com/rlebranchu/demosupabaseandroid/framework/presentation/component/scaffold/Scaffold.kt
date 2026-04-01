package com.rlebranchu.demosupabaseandroid.framework.presentation.component.scaffold

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.rlebranchu.demosupabaseandroid.framework.presentation.component.snackbar.Snackbar
import com.rlebranchu.demosupabaseandroid.framework.presentation.component.snackbar.model.SnackbarData
import com.rlebranchu.demosupabaseandroid.framework.presentation.component.snackbar.model.SnackbarType
import com.rlebranchu.demosupabaseandroid.framework.utils.nullIfBlank

@Composable
fun Scaffold(
    topBar: @Composable () -> Unit = {},
    snackbarData: SnackbarData? = null,
    content: @Composable (PaddingValues) -> Unit,
) {
    val snackbarHostState = remember { SnackbarHostState() }
    var snackbarType by remember { mutableStateOf<SnackbarType>(SnackbarType.Success) }

    LaunchedEffect(snackbarData) {
        snackbarData
            ?.let { data ->
                data.message.nullIfBlank()
                    ?.let {
                        snackbarType = data.type
                        snackbarHostState.showSnackbar(
                            message = data.message,
                        )
                    }
            }
    }

    Scaffold(
        topBar = topBar,
        snackbarHost = {
            Snackbar(
                snackbarHostState = snackbarHostState,
                snackbarType = snackbarType,
            )
        },
    ) { paddingValues ->
        content(
            paddingValues,
        )
    }
}
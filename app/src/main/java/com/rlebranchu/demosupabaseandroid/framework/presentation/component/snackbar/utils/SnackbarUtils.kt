package com.rlebranchu.demosupabaseandroid.framework.presentation.component.snackbar.utils

import com.rlebranchu.demosupabaseandroid.framework.presentation.component.snackbar.model.SnackbarData

typealias ShowSnackbar = suspend (SnackbarData) -> Unit
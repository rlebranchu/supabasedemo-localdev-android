package com.rlebranchu.demosupabaseandroid.framework.presentation.component.scaffold.model

import androidx.annotation.StringRes

data class BackButton(
    @StringRes val text: Int,
    val onClick: () -> Unit,
)

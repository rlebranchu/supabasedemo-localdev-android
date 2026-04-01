package com.rlebranchu.demosupabaseandroid.framework.presentation.component.scaffold

import androidx.compose.foundation.layout.Row
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.stringResource
import com.rlebranchu.demosupabaseandroid.framework.presentation.component.scaffold.model.BackButton
import androidx.compose.material3.TopAppBar as Material3TopAppBar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopAppBar(
    title: String? = null,
    backButton: BackButton? = null,
) {
    Material3TopAppBar(
        title = {
            title?.let {
                Text(
                    text = title,
                )
            }
        },
        navigationIcon = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
            ) {
                backButton?.let {
                    IconButton(
                        onClick = backButton.onClick,
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(
                                id = backButton.text,
                            )
                        )
                    }
                    Text(
                        text = stringResource(
                            id = backButton.text,
                        ),
                    )
                }
            }
        }
    )
}

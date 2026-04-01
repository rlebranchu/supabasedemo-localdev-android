package com.rlebranchu.demosupabaseandroid.framework.presentation.component.snackbar

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.rlebranchu.demosupabaseandroid.framework.presentation.component.Text
import com.rlebranchu.demosupabaseandroid.framework.presentation.component.snackbar.model.SnackbarType
import com.rlebranchu.demosupabaseandroid.framework.presentation.theme.mediumPadding
import com.rlebranchu.demosupabaseandroid.framework.presentation.theme.standardRadius

@Composable
fun Snackbar(
    snackbarHostState: SnackbarHostState,
    snackbarType: SnackbarType,
    modifier: Modifier = Modifier,
) {
    SnackbarHost(
        hostState = snackbarHostState,
        modifier = modifier,
    ) { snackbarData ->
        Snackbar(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    all = mediumPadding,
                ),
            shape = RoundedCornerShape(
                size = standardRadius,
            ),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = snackbarData.visuals.message,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.weight(
                        weight = 1f,
                    ),
                )
                Icon(
                    imageVector = snackbarType.icon,
                    contentDescription = null,
                    tint = snackbarType.tint,
                )
            }
        }
    }
}
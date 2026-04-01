package com.rlebranchu.demosupabaseandroid.feature.authentication.presentation.welcome

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import com.rlebranchu.demosupabaseandroid.R
import com.rlebranchu.demosupabaseandroid.feature.authentication.presentation.component.AuthenticationGoogleButton
import com.rlebranchu.demosupabaseandroid.framework.presentation.component.Button
import com.rlebranchu.demosupabaseandroid.framework.presentation.component.Text
import com.rlebranchu.demosupabaseandroid.framework.presentation.component.scaffold.Scaffold
import com.rlebranchu.demosupabaseandroid.framework.presentation.theme.largePadding
import com.rlebranchu.demosupabaseandroid.framework.presentation.theme.scaffoldContentPadding
import com.rlebranchu.demosupabaseandroid.framework.presentation.theme.smallPadding
import com.rlebranchu.demosupabaseandroid.framework.presentation.theme.xxlargePadding

@Composable
fun WelcomeRoute(
    navigateToSignIn: () -> Unit,
    navigateToSignUp: () -> Unit,
) {
    WelcomeScreen(
        navigateToSignIn = navigateToSignIn,
        navigateToSignUp = navigateToSignUp,
    )
}

@Composable
private fun WelcomeScreen(
    navigateToSignIn: () -> Unit,
    navigateToSignUp: () -> Unit,
) {
    Scaffold { paddingValues ->
        Column(
            modifier = Modifier
                .padding(
                    paddingValues = paddingValues,
                )
                .fillMaxSize()
                .verticalScroll(
                    state = rememberScrollState(),
                )
                .padding(
                    all = scaffoldContentPadding,
                ),
            verticalArrangement = Arrangement
                .spacedBy(
                    space = largePadding,
                ),
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement
                    .spacedBy(
                        space = smallPadding,
                    )
            ) {
                Text(
                    text = stringResource(
                        id = R.string.appName,
                    ),
                    style = MaterialTheme.typography.headlineMedium,
                    bold = true,
                )
                Text(
                    text = stringResource(
                        id = R.string.auth_welcome_message,
                    ),
                    style = MaterialTheme.typography.bodySmall,
                    textAlign = TextAlign.Center,
                )
            }
            AuthenticationGoogleButton()
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        horizontal = xxlargePadding,
                    ),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement
                    .spacedBy(
                        space = smallPadding,
                    ),
            ) {
                HorizontalDivider(
                    modifier = Modifier
                        .weight(
                            weight = 1f,
                        ),
                )
                Text(
                    text = stringResource(
                        id = R.string.or,
                    ),
                    style = MaterialTheme.typography.bodySmall,
                    color = DividerDefaults.color
                )
                HorizontalDivider(
                    modifier = Modifier
                        .weight(
                            weight = 1f,
                        ),
                )
            }
            Button(
                text = R.string.auth_welcome_signin,
                onClick = navigateToSignIn,
                modifier = Modifier.fillMaxWidth(),
            )
            Text(
                text = stringResource(
                    id = R.string.auth_signup_indication,
                ),
                style = MaterialTheme.typography.bodySmall,
                underline = true,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(
                        onClick = navigateToSignUp,
                    )
            )
        }
    }
}
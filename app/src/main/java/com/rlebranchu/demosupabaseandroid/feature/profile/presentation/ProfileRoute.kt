package com.rlebranchu.demosupabaseandroid.feature.profile.presentation

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.rlebranchu.demosupabaseandroid.R
import com.rlebranchu.demosupabaseandroid.framework.presentation.component.Button
import com.rlebranchu.demosupabaseandroid.framework.presentation.component.input.TextField
import com.rlebranchu.demosupabaseandroid.framework.presentation.component.scaffold.Scaffold
import com.rlebranchu.demosupabaseandroid.framework.presentation.component.scaffold.TopAppBar
import com.rlebranchu.demosupabaseandroid.framework.presentation.component.scaffold.model.BackButton
import com.rlebranchu.demosupabaseandroid.framework.presentation.model.SubmitStatus
import com.rlebranchu.demosupabaseandroid.framework.presentation.theme.largePadding
import com.rlebranchu.demosupabaseandroid.framework.presentation.theme.scaffoldContentPadding
import com.rlebranchu.demosupabaseandroid.framework.presentation.theme.smallPadding
import io.github.jan.supabase.storage.authenticatedStorageItem
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun ProfileRoute() {

    val viewModel: ProfileViewModel = koinViewModel()
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current

    // Photo picker launcher
    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri: Uri? ->
        uri?.let {
            it.readByteArray(
                context = context,
            )?.let { byteArray ->
                viewModel.uploadAvatar(
                    image = byteArray,
                )
            }
        }
    }

    ProfileScreen(
        state = state,
        onUsernameChange = viewModel::setUsername,
        onSaveProfile = viewModel::saveProfile,
        onAvatarClick = {
            photoPickerLauncher.launch(
                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
            )
        },
        navigateToBack = viewModel::signOut,
    )
}

@Composable
private fun ProfileScreen(
    state: ProfileState,
    onUsernameChange: (String) -> Unit,
    onSaveProfile: () -> Unit,
    onAvatarClick: () -> Unit,
    navigateToBack: () -> Unit,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                backButton = BackButton(
                    text = R.string.sign_out,
                    onClick = navigateToBack,
                ),
            )
        },
        snackbarData = state.submitStatus.snackbar,
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(
                    paddingValues = paddingValues,
                )
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(scaffoldContentPadding),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(largePadding),
        ) {
            // Avatar section
            Box(
                modifier = Modifier
                    .size(150.dp)
                    .clickable(
                        onClick = onAvatarClick,
                    ),
                contentAlignment = Alignment.Center,
            ) {
                state.userProfile
                    ?.id
                    ?.let { userId ->
                        AsyncImage(
                            model = authenticatedStorageItem(
                                bucketId = "avatars",
                                path = "$userId?t=${state.avatarCacheBuster}",
                            ),
                            contentDescription = null,
                            modifier = Modifier
                                .fillMaxSize()
                                .clip(
                                    shape = CircleShape,
                                ),
                        )
                    } ?: Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = null,
                    modifier = Modifier.size(80.dp),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                )

                // Camera icon overlay
                Box(
                    modifier = Modifier
                        .align(
                            alignment = Alignment.BottomEnd,
                        )
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(
                            color = MaterialTheme.colorScheme.primary,
                        )
                        .padding(
                            all = 8.dp,
                        ),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = Icons.Default.CameraAlt,
                        contentDescription = stringResource(
                            id = R.string.profile_change_avatar,
                        ),
                        tint = MaterialTheme.colorScheme.onPrimary,
                    )
                }
            }

            Spacer(modifier = Modifier.height(smallPadding))

            // Username field
            TextField(
                value = state.username,
                onValueChange = onUsernameChange,
                label = R.string.profile_username_label,
                modifier = Modifier.fillMaxWidth(),
            )

            Spacer(modifier = Modifier.weight(1f))

            // Save button
            Button(
                text = R.string.profile_save,
                onClick = onSaveProfile,
                loading = state.submitStatus is SubmitStatus.Submitting,
                enabled = !state.isLoading && state.username.isNotBlank(),
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}

// Helper function to convert URI to ByteArray
private fun Uri.readByteArray(context: android.content.Context): ByteArray? {
    return try {
        context.contentResolver.openInputStream(this)?.use { inputStream ->
            inputStream.readBytes()
        }
    } catch (e: Exception) {
        null
    }
}

package mayckgomes.com.dateplan.presentation.sendInvites

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dateplan.composeapp.generated.resources.Res
import dateplan.composeapp.generated.resources.error_msg
import dateplan.composeapp.generated.resources.error_network_msg
import dateplan.composeapp.generated.resources.inputtext_id
import dateplan.composeapp.generated.resources.invite_conflict
import dateplan.composeapp.generated.resources.invite_empty
import dateplan.composeapp.generated.resources.invite_not_found
import dateplan.composeapp.generated.resources.invite_self
import dateplan.composeapp.generated.resources.invite_sucess
import dateplan.composeapp.generated.resources.send_invite
import dateplan.composeapp.generated.resources.user_id
import mayckgomes.com.dateplan.core.network.isOnline
import mayckgomes.com.dateplan.core.theme.theme.AppTheme
import mayckgomes.com.dateplan.presentation.components.styledComponents.StyledButton
import mayckgomes.com.dateplan.presentation.components.styledComponents.StyledTextfield
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun SendInvitesScreen(
    onDismiss: () -> Unit
) {

    val viewmodel: SendInvitesViewmodel = koinViewModel()

    val publicId by viewmodel.publicId.collectAsStateWithLifecycle()
    val isLoading by viewmodel.isLoading.collectAsStateWithLifecycle()
    val network by viewmodel.network.collectAsStateWithLifecycle()

    val showConflitAlert by viewmodel.showConflitAlert.collectAsStateWithLifecycle()
    val showSucessAlert by viewmodel.showSucessAlert.collectAsStateWithLifecycle()
    val showFailAlert by viewmodel.showFailAlert.collectAsStateWithLifecycle()
    val showOfflineAlert by viewmodel.showOfflineAlert.collectAsStateWithLifecycle()
    val showNameAlert by viewmodel.showNameAlert.collectAsStateWithLifecycle()
    val showEmptyNameAlert by viewmodel.showEmptyNameAlert.collectAsStateWithLifecycle()
    val showNotFoundAlert by viewmodel.showNotFoundAlert.collectAsStateWithLifecycle()


    LaunchedEffect(Unit) {

        viewmodel.clearAlerts()

    }

    AppTheme {

        if (isLoading) {

            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }

        } else {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp)
            ) {

                Text(
                    text = stringResource(Res.string.send_invite),
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(Modifier.size(25.dp))

                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Text(
                        text = stringResource(Res.string.user_id),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )

                    Spacer(Modifier.size(25.dp))

                    StyledTextfield(
                        value = publicId,
                        onValueChange = { viewmodel.publicIdUpdate(it.uppercase()) },
                        label = stringResource(Res.string.inputtext_id)
                    )


                }

                when {

                    showNotFoundAlert -> {

                        Spacer(Modifier.size(12.dp))

                        Text(
                            text = stringResource(Res.string.invite_not_found),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.align(Alignment.CenterHorizontally)
                        )

                    }

                    showSucessAlert -> {

                        Spacer(Modifier.size(12.dp))

                        Text(
                            text = stringResource(Res.string.invite_sucess),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.align(Alignment.CenterHorizontally)
                        )

                    }

                    showFailAlert -> {

                        Spacer(Modifier.size(12.dp))

                        Text(
                            text = stringResource(Res.string.error_msg),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                            modifier = Modifier.align(Alignment.CenterHorizontally)
                        )

                    }

                    showConflitAlert -> {

                        Spacer(Modifier.size(12.dp))

                        Text(
                            text = stringResource(Res.string.invite_conflict),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                            modifier = Modifier.align(Alignment.CenterHorizontally)
                        )

                    }

                    showOfflineAlert -> {

                        Spacer(Modifier.size(12.dp))

                        Text(
                            text = stringResource(Res.string.error_network_msg),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                            modifier = Modifier.align(Alignment.CenterHorizontally)
                        )

                    }

                    showNameAlert -> {

                        Spacer(Modifier.size(12.dp))

                        Text(
                            text = stringResource(Res.string.invite_self),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                            modifier = Modifier.align(Alignment.CenterHorizontally)
                        )

                    }

                    showEmptyNameAlert -> {

                        Spacer(Modifier.size(12.dp))

                        Text(
                            text = stringResource(Res.string.invite_empty),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                            modifier = Modifier.align(Alignment.CenterHorizontally)
                        )

                    }

                }

                Spacer(Modifier.size(12.dp))

                StyledButton(
                    enable = network.isOnline(),
                    onClick = {
                        viewmodel.sendInvite(
                            onDismiss = onDismiss
                        )
                    },
                    conteinerColor = MaterialTheme.colorScheme.primary
                ) {
                    Text(
                        text = stringResource(Res.string.send_invite),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.background
                    )
                }

            }

        }

    }

}
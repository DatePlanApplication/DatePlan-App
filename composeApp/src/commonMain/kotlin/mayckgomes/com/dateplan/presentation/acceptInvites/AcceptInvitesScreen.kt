package mayckgomes.com.dateplan.presentation.acceptInvites

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dateplan.composeapp.generated.resources.Res
import dateplan.composeapp.generated.resources.error_network_msg
import dateplan.composeapp.generated.resources.invite_conflict
import dateplan.composeapp.generated.resources.invites
import dateplan.composeapp.generated.resources.no_invites
import mayckgomes.com.dateplan.components.dialog.simpleDialog.SimpleDialog
import mayckgomes.com.dateplan.components.icons.Icons
import mayckgomes.com.dateplan.components.pedidoListItem.PedidoListItem
import mayckgomes.com.dateplan.domain.useCases.screens.SyncScreens
import mayckgomes.com.dateplan.theme.theme.AppTheme
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.koinInject
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun AcceptInvitesScreen(
    onDimiss: () -> Unit
) {

    val syncScreens: SyncScreens = koinInject()

    val viewmodel: AcceptInvitesViewmodel = koinViewModel()

    val user by viewmodel.user.collectAsStateWithLifecycle()

    val isLoading by viewmodel.isLoading.collectAsStateWithLifecycle()
    val showConflitDialog by viewmodel.showConflitDialog.collectAsStateWithLifecycle()
    val isConnected by viewmodel.isConnected.collectAsStateWithLifecycle()

    val list by viewmodel.list.collectAsStateWithLifecycle()

    AppTheme {

        if (isLoading){

            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ){
                CircularProgressIndicator()
            }

        } else {


            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp)
            ){

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ){
                    Text(
                        text = stringResource(Res.string.invites),
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onBackground
                    )

                    IconButton(onClick = {
                        viewmodel.pegarPedidos(
                            publicId = user.publicId,
                            token = user.token
                        )
                    }){
                        Icon(
                            imageVector = Icons.Refresh,
                            contentDescription = "Refresh",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }

                Spacer(Modifier.size(45.dp))

                when{

                    !isConnected -> {

                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {

                            Box(
                                modifier = Modifier.fillMaxWidth(),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = stringResource(Res.string.error_network_msg),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )

                                Spacer(Modifier.size(12.dp))

                            }
                        }

                    }

                    list.isEmpty()  -> {

                        Box(
                            modifier = Modifier.fillMaxWidth(),
                            contentAlignment = Alignment.Center
                        ){
                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {

                                Text(
                                    text = stringResource(Res.string.no_invites),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )

                                Spacer(Modifier.size(12.dp))
                            }
                        }

                    }

                    list.isNotEmpty() -> {

                        LazyColumn(
                            modifier = Modifier.fillMaxWidth()
                        ) {

                            items(list){

                                PedidoListItem(
                                    pedido = it,
                                    onConfirm = {
                                        viewmodel.acceptInvite(it.id){
                                            syncScreens.updateAll()
                                            onDimiss()
                                        }
                                    },
                                    onDecline = {
                                        viewmodel.denyInvite(
                                            idPedido = it.id,
                                            token = user.token,
                                            publicId = user.publicId
                                        )
                                    }
                                )

                                Spacer(Modifier.size(12.dp))
                            }
                        }

                    }

                }
            }
        }

        if (showConflitDialog){

            SimpleDialog(
                textMain = stringResource(Res.string.invite_conflict),
                onConfirmRequest = { viewmodel.setShowConflitDialog(false) }
            )

        }

    }
}
package mayckgomes.com.dateplan.presentation.profile

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import dateplan.composeapp.generated.resources.Res
import dateplan.composeapp.generated.resources.break_relationship
import dateplan.composeapp.generated.resources.break_relationship_msg
import dateplan.composeapp.generated.resources.hello
import dateplan.composeapp.generated.resources.id
import dateplan.composeapp.generated.resources.logout
import dateplan.composeapp.generated.resources.no
import dateplan.composeapp.generated.resources.profile
import dateplan.composeapp.generated.resources.profile_no_relationship_msg1
import dateplan.composeapp.generated.resources.profile_no_relationship_msg2
import dateplan.composeapp.generated.resources.relationship
import dateplan.composeapp.generated.resources.settings
import dateplan.composeapp.generated.resources.yes
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.components.ads.AdsBanner
import mayckgomes.com.dateplan.components.dialog.Dialog
import mayckgomes.com.dateplan.components.icons.Icons
import mayckgomes.com.dateplan.components.shimmerComponents.shimmerEffect
import mayckgomes.com.dateplan.components.styledComponents.StyledButton
import mayckgomes.com.dateplan.components.styledComponents.StyledOutlinedButton
import mayckgomes.com.dateplan.domain.useCases.screens.SyncScreens
import mayckgomes.com.dateplan.navgation.SettingsRoute
import mayckgomes.com.dateplan.navgation.WelcomeRoute
import mayckgomes.com.dateplan.theme.theme.AppTheme
import mayckgomes.com.dateplan.utils.CopyFun
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.koinInject
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(navController: NavController) {

    val viewModel: ProfileViewmodel = koinViewModel()
    val syncScreens: SyncScreens = koinInject()

    val user by viewModel.user.collectAsStateWithLifecycle()

    val nomeRelacionamento by viewModel.nomeRelacionamento.collectAsStateWithLifecycle()

    val showDeleteDialog by viewModel.showDeleteDialog.collectAsStateWithLifecycle()
    val showDeleteMenu by viewModel.showDeleteMenu.collectAsStateWithLifecycle()

    val isLoading by viewModel.isLoading.collectAsStateWithLifecycle()
    val isConnected by viewModel.isConnected.collectAsStateWithLifecycle()

    val loadingIndicator by viewModel.loadingIndicator.collectAsStateWithLifecycle()
    val needSync by syncScreens.updateProfile.collectAsStateWithLifecycle()
    val needCopy by viewModel.needCopy.collectAsStateWithLifecycle()

    if (needSync){

        viewModel.updateRelacionamentoName()
        syncScreens.updateProfileFalse()

    }

    AppTheme {

        PullToRefreshBox(
            isRefreshing = loadingIndicator,
            onRefresh = {viewModel.updateRelacionamentoName()}
        ){

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(start = 24.dp, end = 24.dp, top = if (user.plano == "gratis") 0.dp else 40.dp  )
                    .verticalScroll(rememberScrollState())
            ) {

                if (user.plano == "gratis" && isConnected){
                    AdsBanner(
                        idAndroid = "ca-app-pub-3940256099942544/6300978111",
                        idIos = null
                    )
                    Spacer(Modifier.height(10.dp))
                }

                Text(
                    text = stringResource(Res.string.profile),
                    style = MaterialTheme.typography.titleLarge
                )

                Spacer(Modifier.height(20.dp))

                Text(
                    text = "${stringResource(Res.string.hello)} ${user.nome!!} 👋" ,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)

                )

                Spacer(Modifier.height(25.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ){
                    Text(
                        text = "${stringResource(Res.string.id)} ${user.publicId}",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )


                    IconButton(
                        onClick = {
                            viewModel.needCopyTrue()
                        }
                    ) {

                        Icon(
                            imageVector = Icons.Copy,
                            contentDescription = "copy Id",
                            tint = MaterialTheme.colorScheme.primary
                        )

                    }

                }

                Spacer(Modifier.height(40.dp))

                Text(
                    text = stringResource(Res.string.relationship),
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(Modifier.height(25.dp))

                Surface(
                    color = MaterialTheme.colorScheme.background,
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, color = MaterialTheme.colorScheme.onBackground),
                    modifier = Modifier
                        .fillMaxWidth()
                        .fillMaxHeight(0.2f)
                ) {
                    if (user.idRelacionamento == null){

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center,
                            modifier = Modifier.padding(24.dp)
                        ){

                            Text(
                                text = "${stringResource(Res.string.profile_no_relationship_msg1)}\n" +
                                        stringResource(Res.string.profile_no_relationship_msg2),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface,
                                textAlign = TextAlign.Center,
                                modifier = Modifier
                            )

                        }

                    } else {


                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.padding(24.dp)
                        ){

                            if (isLoading){

                                Text(
                                    text = "                              ",
                                    style = MaterialTheme.typography.bodyMedium,
                                    modifier = Modifier.shimmerEffect()
                                )

                            } else {

                                Text(
                                    text = nomeRelacionamento,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.primary,
                                    textAlign = TextAlign.Center
                                )

                                if (isConnected){
                                    Text(
                                        text = "...",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.clickable {

                                            viewModel.showDeleteMenuTrue()

                                        }
                                    )
                                }

                            }

                        }

                        DropdownMenu(
                            modifier = Modifier.align(Alignment.End),
                            containerColor = MaterialTheme.colorScheme.background,
                            expanded = showDeleteMenu,
                            onDismissRequest = {viewModel.showDeleteMenuFalse()}
                        ){

                            DropdownMenuItem(
                                modifier = Modifier.align(Alignment.End),
                                text = {

                                    Text(
                                        text = stringResource(Res.string.break_relationship),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.primary
                                    )

                                },
                                onClick = {

                                    viewModel.showDeleteMenuFalse()
                                    viewModel.showDeleteDialogTrue()

                                }
                            )

                        }

                    }

                }

                Spacer(Modifier.height(25.dp))


                if(isConnected){

                    StyledButton(
                        onClick = { navController.navigate(SettingsRoute) },
                        conteinerColor = MaterialTheme.colorScheme.primary,
                        text = {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(15.dp)
                            ){

                                Icon(
                                    imageVector = Icons.Settings,
                                    contentDescription = "settings",
                                    tint = MaterialTheme.colorScheme.background
                                )

                                Text(
                                    text = stringResource(Res.string.settings),
                                    color = MaterialTheme.colorScheme.background
                                )
                            }
                        }
                    )
                }

                Spacer(Modifier.height(15.dp))

                StyledOutlinedButton(
                    onClick = {

                        navController.popBackStack(route = WelcomeRoute, inclusive = true)
                        navController.navigate(WelcomeRoute)

                        CoroutineScope(Dispatchers.IO).launch{

                            viewModel.logout()
                        }

                    },
                    conteinerColor = MaterialTheme.colorScheme.background,
                    borderColor = MaterialTheme.colorScheme.primary,
                    enable = !isLoading,
                    text = {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(15.dp)
                        ){

                            Icon(
                                imageVector = Icons.Logout,
                                contentDescription = "logout",
                                tint = MaterialTheme.colorScheme.primary
                            )

                            Text(
                                text = stringResource(Res.string.logout),
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                )

            }

        }

        if (showDeleteDialog){

            Dialog(
                textMain = stringResource(Res.string.break_relationship_msg),
                textDimiss = stringResource(Res.string.no),
                textConfirm = stringResource(Res.string.yes),
                onDimissRequest = { viewModel.showDeleteDialogFalse() },
                onConfirmRequest = {
                    viewModel.showDeleteDialogFalse()
                    viewModel.deleteRelacionamento()
                    syncScreens.updateHomeTrue()
                }
            )

        }

        if (needCopy){

            CopyFun(user.publicId!!)

            viewModel.needCopyFalse()

        }

    }

}
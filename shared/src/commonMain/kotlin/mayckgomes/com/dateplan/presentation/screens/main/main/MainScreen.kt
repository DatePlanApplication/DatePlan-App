package mayckgomes.com.dateplan.presentation.screens.main.main

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.core.network.NetworkStatus
import mayckgomes.com.dateplan.core.network.isOnline
import mayckgomes.com.dateplan.core.session.SessionManager
import mayckgomes.com.dateplan.core.theme.theme.AppTheme
import mayckgomes.com.dateplan.core.utils.BackAction
import mayckgomes.com.dateplan.domain.models.user.UserSession
import mayckgomes.com.dateplan.presentation.components.LogoImage
import mayckgomes.com.dateplan.presentation.components.dialog.contractsDialog.ContractsDialog
import mayckgomes.com.dateplan.presentation.components.dialog.contractsDialog.ContractsDialogType
import mayckgomes.com.dateplan.presentation.components.icons.Icons
import mayckgomes.com.dateplan.presentation.components.navBarList.navBarItens
import mayckgomes.com.dateplan.presentation.screens.invites.acceptInvites.AcceptInvitesScreen
import mayckgomes.com.dateplan.presentation.screens.invites.acceptInvites.AcceptInvitesViewmodel
import mayckgomes.com.dateplan.presentation.screens.invites.sendInvites.SendInvitesScreen
import mayckgomes.com.dateplan.presentation.screens.main.home.HomeScreen
import mayckgomes.com.dateplan.presentation.screens.main.profile.profile.ProfileScreen
import mayckgomes.com.dateplan.presentation.screens.main.relationship.RelationshipScreen
import org.koin.compose.koinInject
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    logout: () -> Unit,
    date: (Boolean) -> Unit,
    memory: (Boolean) -> Unit,
    aboutApp: () -> Unit

) {

    val viewmodel: MainScreenViewmodel = koinViewModel()
    val acceptInvitesViewmodel = koinInject<AcceptInvitesViewmodel>()

    val showInviteRequest by viewmodel.showInviteRequest.collectAsStateWithLifecycle()
    val showInviteList by viewmodel.showInviteList.collectAsStateWithLifecycle()
    val showUpdateAllContracts by viewmodel.showUpdateAllContracts.collectAsStateWithLifecycle()
    val showUpdatePolicyPrivacy by viewmodel.showUpdatePolicyPrivacy.collectAsStateWithLifecycle()
    val showUpdateTermsOfUse by viewmodel.showUpdateTermsOfUse.collectAsStateWithLifecycle()

    val network by viewmodel.network.collectAsStateWithLifecycle()
    val isTestingNetwork by viewmodel.isLoadingNetwork.collectAsStateWithLifecycle()

    val userClass: SessionManager = koinInject()

    val user = userClass.actualUser.collectAsStateWithLifecycle()

    val userData = user.value as UserSession.Authenticated

    val scope = rememberCoroutineScope()

    val pages = rememberPagerState(initialPage = 0, pageCount = { 3 })

    AppTheme {

        Scaffold(
            modifier = Modifier
                .fillMaxSize(),

            topBar = {

                TopAppBar(
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background),
                    title = {

                        if (network.isOnline()) {

                            LogoImage()

                        }

                        when(network){

                            NetworkStatus.Online -> {

                                LogoImage()

                            }

                            NetworkStatus.Offline -> {

                                Row(
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    LogoImage()

                                    Spacer(Modifier.width(5.dp))

                                    if (isTestingNetwork) {

                                        CircularProgressIndicator(
                                            modifier = Modifier.size(24.dp),
                                            color = Color.Yellow
                                        )

                                    } else {

                                        Icon(
                                            imageVector = Icons.Connection,
                                            contentDescription = "network status",
                                            tint = Color.Yellow,
                                            modifier = Modifier.clickable {

                                                viewmodel.updateNetworkState()

                                            }
                                        )
                                    }
                                }

                            }

                            NetworkStatus.Maintenance -> {

                                Row(
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    LogoImage()

                                    Spacer(Modifier.width(5.dp))

                                    if (isTestingNetwork) {

                                        CircularProgressIndicator(
                                            modifier = Modifier.size(24.dp),
                                            color = Color.Red
                                        )

                                    } else {

                                        Icon(
                                            imageVector = Icons.Build,
                                            contentDescription = "network status",
                                            tint = Color.Red,
                                            modifier = Modifier.clickable {

                                                viewmodel.updateNetworkState()

                                            }
                                        )
                                    }
                                }

                            }

                        }
                    },
                    actions = {

                        if (pages.currentPage >= 1 && network.isOnline() && userData.user.relationshipId == null) {

                            IconButton(
                                onClick = { viewmodel.setShowInviteRequest(true) }
                            ) {

                                Icon(
                                    imageVector = Icons.Send,
                                    contentDescription = "add request",
                                    tint = MaterialTheme.colorScheme.primary
                                )

                            }

                            IconButton(
                                onClick = {
                                    viewmodel.setShowInviteList(true)
                                }
                            ) {

                                Icon(
                                    imageVector = Icons.Menu,
                                    contentDescription = "see requests",
                                    tint = MaterialTheme.colorScheme.primary
                                )

                            }
                        }
                    }
                )

            },

            bottomBar = {

                NavigationBar(
                    containerColor = MaterialTheme.colorScheme.background,
                ) {

                    navBarItens().forEachIndexed { index, list ->

                        NavigationBarItem(

                            colors = NavigationBarItemDefaults.colors(
                                indicatorColor = MaterialTheme.colorScheme.background
                            ),
                            selected = index == pages.currentPage,
                            icon = {
                                Icon(
                                    imageVector = list.icon,
                                    contentDescription = null,
                                    tint = if (index == pages.currentPage) {
                                        MaterialTheme.colorScheme.primary
                                    } else {
                                        MaterialTheme.colorScheme.onSurface
                                    }
                                )
                            },
                            label = {
                                Text(
                                    text = list.text,
                                    color = if (index == pages.currentPage) {
                                        MaterialTheme.colorScheme.primary
                                    } else {
                                        MaterialTheme.colorScheme.onSurface
                                    }
                                )
                            },
                            onClick = {
                                scope.launch {
                                    pages.scrollToPage(index)
                                }
                            }
                        )

                    }
                }

            }

        ) { padding ->

            HorizontalPager(
                state = pages,
                modifier = Modifier.padding(padding),
                userScrollEnabled = true
            ) {page ->

                when (page) {

                    0 -> HomeScreen(
                        date = { date(it) }
                    )

                    1 -> RelationshipScreen(
                        memory = { memory(it) }
                    )


                    2 -> ProfileScreen(
                        logout = { logout() },
                        aboutApp = { aboutApp() }
                    )
                }

            }

        }


        if (showInviteRequest) {

            ModalBottomSheet(
                containerColor = MaterialTheme.colorScheme.background,
                onDismissRequest = {
                    viewmodel.setShowInviteRequest(false)
                }
            ) {
                SendInvitesScreen(
                    onDismiss = {
                        viewmodel.setShowInviteRequest(false)
                    }
                )
            }

        }

        if (showInviteList) {

            ModalBottomSheet(
                containerColor = MaterialTheme.colorScheme.background,
                onDismissRequest = { viewmodel.setShowInviteList(false) }
            ) {

                LaunchedEffect(showInviteList){

                    acceptInvitesViewmodel.getInvites()

                }

                AcceptInvitesScreen(
                    onDimiss = { viewmodel.setShowInviteList(false) }
                )

            }

        }

        if(showUpdateAllContracts){
            ContractsDialog(
                type = ContractsDialogType.All,
                onDimissRequest = {

                    viewmodel.setshowUpdateAllContracts(false)

                    viewmodel.logout(logout)

                },
                onConfirmRequest = {

                    viewmodel.setshowUpdateAllContracts(false)

                    viewmodel.updateAllContracts()

                }
            )
        }

        if(showUpdatePolicyPrivacy){
            ContractsDialog(
                type = ContractsDialogType.PolicyPrivacy,
                onDimissRequest = {

                    viewmodel.setshowUpdatePolicyPrivacy(false)

                    viewmodel.logout(logout)

                },
                onConfirmRequest = {

                    viewmodel.setshowUpdatePolicyPrivacy(false)

                    viewmodel.updatePolicyPrivacy()

                }
            )
        }

        if(showUpdateTermsOfUse){
            ContractsDialog(
                type = ContractsDialogType.TermsOfUse,
                onDimissRequest = {

                    viewmodel.setshowUpdateTermsOfUse(false)

                    viewmodel.logout(logout)

                },
                onConfirmRequest = {

                    viewmodel.setshowUpdateTermsOfUse(false)

                    viewmodel.updateTermsOfUse()

                }
            )
        }

        BackAction {}

    }

}

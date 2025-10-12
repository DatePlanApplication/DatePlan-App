package mayckgomes.com.dateplan.presentation.main

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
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
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.components.LogoImage
import mayckgomes.com.dateplan.components.icons.Icons
import mayckgomes.com.dateplan.components.navBarList.navBarItens
import mayckgomes.com.dateplan.presentation.aceitarPedidos.AceitarPedidosScreen
import mayckgomes.com.dateplan.presentation.enviarPedidos.EnviarPedidosScreen
import mayckgomes.com.dateplan.presentation.home.HomeScreen
import mayckgomes.com.dateplan.presentation.profile.ProfileScreen
import mayckgomes.com.dateplan.theme.theme.AppTheme
import mayckgomes.com.dateplan.utils.BackAction
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    navController: NavController
){

    val viewmodel: MainScreenViewmodel = koinViewModel()

    val showPedidoRequest by viewmodel.showPedidoRequest.collectAsStateWithLifecycle()
    val showPedidoList by viewmodel.showPedidoList.collectAsStateWithLifecycle()

    val isConected by viewmodel.network.collectAsStateWithLifecycle()
    val isTestingNetwork by viewmodel.isTestingNetwork.collectAsStateWithLifecycle()
    val haveRequest by viewmodel.haveRequests.collectAsStateWithLifecycle()

    val user by viewmodel.user.collectAsStateWithLifecycle()
    val pages = rememberPagerState(initialPage = 0, pageCount = {2})

    AppTheme {

        Scaffold(
            modifier = Modifier
                .fillMaxSize(),

            topBar = {

                TopAppBar(
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background),
                    title = {

                        if (isConected){

                            LogoImage()

                        } else {

                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ){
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

                                            viewmodel.networkTest()

                                        }
                                    )
                                }
                            }

                        }
                    },
                    actions = {

                        if (pages.currentPage == 1 && isConected && user.idRelacionamento == null){

                            IconButton(
                                onClick = {viewmodel.showPedidoRequestTrue()}
                            ) {

                                Icon(
                                    imageVector = Icons.Send,
                                    contentDescription = "add request",
                                    tint = MaterialTheme.colorScheme.primary
                                )

                            }

                            IconButton(
                                onClick = {
                                    viewmodel.showPedidoListTrue()
                                    viewmodel.setHaveRequest(false)
                                }
                            ) {

                                BadgedBox(
                                    badge = {
                                        if (haveRequest){

                                            Badge(
                                                containerColor = MaterialTheme.colorScheme.primary
                                            )

                                        }
                                    }
                                ){
                                    Icon(
                                        imageVector = Icons.Menu,
                                        contentDescription = "see requests",
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }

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
                                CoroutineScope(Dispatchers.Main).launch {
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
                userScrollEnabled = false
            ) {

                when (pages.currentPage) {

                    0 -> HomeScreen(
                        navController = navController
                    )

                    1 -> ProfileScreen(
                        navController = navController
                    )
                }

            }

        }


        if (showPedidoRequest){

            ModalBottomSheet(
                containerColor = MaterialTheme.colorScheme.background,
                onDismissRequest = {
                    viewmodel.showPedidoRequestFalse()
                }
            ){
                EnviarPedidosScreen()
            }

        }

        if (showPedidoList){

            ModalBottomSheet(
                containerColor = MaterialTheme.colorScheme.background,
                onDismissRequest = {viewmodel.showPedidoListFalse()}
            ){

                AceitarPedidosScreen(
                    onDimiss = { viewmodel.showPedidoListFalse() }
                )

            }

        }

        BackAction{}

    }

}

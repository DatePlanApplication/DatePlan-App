package mayckgomes.com.dateplan.presentation.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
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
import mayckgomes.com.dateplan.components.icons.Icons
import mayckgomes.com.dateplan.components.ads.AdsBanner
import mayckgomes.com.dateplan.components.homeListItem.HomeListItem
import mayckgomes.com.dateplan.components.shimmerComponents.ShimmerListItem
import mayckgomes.com.dateplan.domain.models.compromisso.CompromissoResponse
import mayckgomes.com.dateplan.domain.useCases.screens.SyncScreens
import mayckgomes.com.dateplan.domain.useCases.compromissos.SaveCompromisso
import mayckgomes.com.dateplan.navgation.EditAddRoute
import mayckgomes.com.dateplan.theme.theme.AppTheme
import mayckgomes.com.dateplan.utils.DateParse
import mayckgomes.com.dateplan.utils.TimeParse
import org.koin.compose.koinInject
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController) {

    val viewmodel: HomeViewmodel = koinViewModel()

    val saveCompromisso: SaveCompromisso = koinInject()
    val syncScreens: SyncScreens = koinInject()
    val isConnected by viewmodel.isConnected.collectAsStateWithLifecycle()

    val user by viewmodel.user.collectAsStateWithLifecycle()
    val loadingIndicator by viewmodel.loadingIndicator.collectAsStateWithLifecycle()
    val needRefresh by syncScreens.updateHome.collectAsStateWithLifecycle()
    val isLoading by viewmodel.isLoading.collectAsStateWithLifecycle()
    val loadingResult by viewmodel.loadingResult.collectAsStateWithLifecycle()
    val compromissosList by viewmodel.compromissosList.collectAsStateWithLifecycle()


    if (needRefresh){

        viewmodel.loadCompromissos()

        syncScreens.updateHomeFalse()

    }

    AppTheme {

        Scaffold(
            modifier = Modifier.fillMaxSize(),

            floatingActionButton = {

                if (user.idRelacionamento != null && isConnected){
                    FloatingActionButton(
                        onClick = {
                            navController.navigate(EditAddRoute(false))
                        },
                        containerColor = MaterialTheme.colorScheme.background,
                        modifier = Modifier
                            .padding(end = 24.dp)
                    ) {

                        Icon(
                            imageVector = Icons.Add,
                            contentDescription = "add compromisso",
                            tint = MaterialTheme.colorScheme.primary
                        )

                    }
                }

            }

        ) { paddingValues ->

            PullToRefreshBox(
                modifier = Modifier.padding(top = if (user.plano == "gratis") 0.dp else 40.dp ),
                isRefreshing = loadingIndicator,
                onRefresh = {viewmodel.loadCompromissos()},

            ){

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 24.dp)
                ){

                    if (user.plano == "gratis" && isConnected){
                        AdsBanner(
                            idAndroid = "ca-app-pub-3940256099942544/6300978111",
                            idIos = null
                        )
                        Spacer(Modifier.height(10.dp))
                    }

                    Text(
                        text = "Compromissos",
                        style = MaterialTheme.typography.titleLarge
                    )

                    Spacer(Modifier.size(20.dp))

                    if (isLoading){

                        LazyColumn(
                            Modifier.fillMaxSize()
                        ) {

                            items(6) {

                                ShimmerListItem(
                                    // modifier = Modifier.fillMaxHeight(0.20f)
                                )

                                Spacer(Modifier.size(12.dp))

                            }
                        }

                    } else {

                        when (loadingResult) {

                            HomeLoadingResult.NoRelacionamento -> {

                                Column(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .verticalScroll(rememberScrollState())
                                    ,
                                    verticalArrangement = Arrangement.Center,
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {

                                    Text(
                                        text = "Parece que você ainda não começou um relacionamento! Adicione alguem para continuar!",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        textAlign = TextAlign.Center
                                    )

                                    Spacer(Modifier.size(15.dp))

                                    Text(
                                        text = "Vá em Perfil, no icone de + para enviar um convite",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.primary,
                                        textAlign = TextAlign.Center
                                    )

                                }

                            }

                            HomeLoadingResult.NoCompromisso -> {

                                Column(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .verticalScroll(rememberScrollState())
                                    ,
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.Center
                                ) {

                                    Text(
                                        text = "Você ainda não tem compromissos.\n" +
                                                "Clique em + e crie um!",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.primary,
                                        textAlign = TextAlign.Center
                                    )

                                }


                            }

                            HomeLoadingResult.HaveCompromisso -> {

                                LazyColumn(
                                    Modifier.fillMaxSize()
                                ) {

                                    val compromissosListSorted = compromissosList.sortedWith(
                                        compareBy(
                                            {
                                                DateParse(it.data)
                                            }
                                            ,{
                                                TimeParse(it.hora)
                                            }
                                        )
                                    )

                                    items(compromissosListSorted) {

                                        HomeListItem(it,
                                            onClick = {

                                                saveCompromisso.saveCompromisso(it)

                                                navController.navigate(EditAddRoute(true))
                                            },

                                            onDeleteCompromisso = {

                                                viewmodel.deleteCompromisso(it.id)

                                            }
                                        )

                                        Spacer(Modifier.size(12.dp))

                                    }

                                }

                            }

                            else -> {}

                        }
                    }
                }

            }

        }
    }
}
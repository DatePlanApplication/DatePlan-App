package mayckgomes.com.dateplan.presentation.screens.main.home

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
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
import androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.Indicator
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dateplan.shared.generated.resources.Res
import dateplan.shared.generated.resources.dates
import dateplan.shared.generated.resources.error_network_msg
import dateplan.shared.generated.resources.home_no_date_msg1
import dateplan.shared.generated.resources.home_no_date_msg2
import dateplan.shared.generated.resources.home_no_relationship_msg1
import dateplan.shared.generated.resources.home_no_relationship_msg2
import dateplan.shared.generated.resources.warning_date_no_exists
import mayckgomes.com.dateplan.core.theme.theme.AppTheme
import mayckgomes.com.dateplan.core.utils.DateParse
import mayckgomes.com.dateplan.core.utils.TimeParse
import mayckgomes.com.dateplan.domain.useCases.dates.ActualDate
import mayckgomes.com.dateplan.domain.useCases.screens.SyncScreens
import mayckgomes.com.dateplan.presentation.components.ads.AdsBanner
import mayckgomes.com.dateplan.presentation.components.ads.AdsId
import mayckgomes.com.dateplan.presentation.components.dialog.simpleDialog.SimpleDialog
import mayckgomes.com.dateplan.presentation.components.dialog.simpleDialog.SimpleDialogTypes
import mayckgomes.com.dateplan.presentation.components.icons.Icons
import mayckgomes.com.dateplan.presentation.components.listItems.homeListItem.HomeListItem
import mayckgomes.com.dateplan.presentation.components.shimmerComponents.ShimmerListItem
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.koinInject

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    date: (Boolean) -> Unit
) {

    val viewmodel: HomeViewmodel = koinInject()

    val actualDate: ActualDate = koinInject()

    val syncScreens: SyncScreens = koinInject()

    val pullToRefreshState = rememberPullToRefreshState()

    val user by viewmodel.user.collectAsStateWithLifecycle()

    val isOnline by viewmodel.isOnline.collectAsStateWithLifecycle()

    val loadingIndicator by viewmodel.loadingIndicator.collectAsStateWithLifecycle()
    val isLoading by viewmodel.isLoading.collectAsStateWithLifecycle()
    val loadingResult by viewmodel.loadingResult.collectAsStateWithLifecycle()
    val datesList by viewmodel.datesList.collectAsStateWithLifecycle()

    val showOfflineError by viewmodel.showOfflineError.collectAsStateWithLifecycle()
    val showDatesNotExistsError by viewmodel.showDateNotExistsError.collectAsStateWithLifecycle()

    AppTheme {

        Scaffold(
            modifier = Modifier.fillMaxSize(),

            floatingActionButton = {

                AnimatedVisibility (user.relationshipId != null && isOnline) {
                    FloatingActionButton(
                        onClick = {
                            date(false)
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

        ) {

            PullToRefreshBox(
                state = pullToRefreshState,
                isRefreshing = loadingIndicator,
                onRefresh = { viewmodel.getDates() },
                indicator = {
                    Indicator(
                        modifier = Modifier.align(Alignment.TopCenter),
                        state = pullToRefreshState,
                        isRefreshing = loadingIndicator,
                        containerColor = MaterialTheme.colorScheme.surface,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

            ) {

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 24.dp)
                ) {

                    if ((user.plan == "gratis" || user.plan == "Free") && isOnline) {

                        AdsBanner(
                            idAndroid = AdsId.home,
                            idIos = null,
                            modifier = Modifier.fillMaxWidth()
                        )

                        Spacer(Modifier.height(10.dp))

                    } else {

                        Spacer(Modifier.size(40.dp))

                    }

                    Text(
                        text = stringResource(Res.string.dates),
                        style = MaterialTheme.typography.titleLarge
                    )

                    Spacer(Modifier.size(20.dp))

                    if (isLoading) {

                        LazyColumn(
                            Modifier.fillMaxSize()
                        ) {

                            items(6) {

                                ShimmerListItem()

                                Spacer(Modifier.size(12.dp))

                            }
                        }

                    } else {

                        when (loadingResult) {

                            HomeLoadingResult.DontHaveRelationship -> {

                                Column(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .verticalScroll(rememberScrollState()),
                                    verticalArrangement = Arrangement.Center,
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {

                                    Text(
                                        text = stringResource(Res.string.home_no_relationship_msg1),
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        textAlign = TextAlign.Center
                                    )

                                    Spacer(Modifier.size(15.dp))

                                    Text(
                                        text = stringResource(Res.string.home_no_relationship_msg2),
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.primary,
                                        textAlign = TextAlign.Center
                                    )

                                }

                            }

                            HomeLoadingResult.DontHaveDates -> {

                                Column(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .verticalScroll(rememberScrollState()),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.Center
                                ) {

                                    Text(
                                        text = "${stringResource(Res.string.home_no_date_msg1)}\n" +
                                                stringResource(Res.string.home_no_date_msg2),
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.primary,
                                        textAlign = TextAlign.Center
                                    )

                                }


                            }

                            HomeLoadingResult.HaveDates -> {

                                LazyColumn(
                                    Modifier.fillMaxSize()
                                ) {

                                    val datesListSorted = datesList.sortedWith(
                                        compareBy(
                                            {
                                                DateParse(it.date)
                                            }, {
                                                TimeParse(it.time)
                                            }
                                        )
                                    )

                                    items(datesListSorted) {

                                        HomeListItem(
                                            it,
                                            onClick = {

                                                actualDate.setDate(it)

                                                date(true)
                                            },

                                            onDeleteDate = {

                                                viewmodel.deleteDate(
                                                    id = it.id,
                                                    title = it.title,
                                                    onSucess = {syncScreens.updateAll()}
                                                )

                                            },
                                            onAddToMemory = {

                                                viewmodel.addToMemory(
                                                    date = it,
                                                    onSucess = {syncScreens.updateAll()}
                                                )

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

            if (showOfflineError){

                SimpleDialog(
                    textMain = stringResource(Res.string.error_network_msg),
                    onConfirmRequest = { viewmodel.setShowOfflineError(false) },
                    type = SimpleDialogTypes.Warning
                )

            }

            if (showDatesNotExistsError){

                SimpleDialog(
                    textMain = stringResource(Res.string.warning_date_no_exists),
                    onConfirmRequest = {

                        syncScreens.updateAll()

                        viewmodel.setShowDateNotExistsError(false)
                    },
                    type = SimpleDialogTypes.Warning
                )

            }

        }
    }
}
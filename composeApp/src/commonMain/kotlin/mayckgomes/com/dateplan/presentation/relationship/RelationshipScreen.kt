package mayckgomes.com.dateplan.presentation.relationship

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.Indicator
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dateplan.composeapp.generated.resources.Res
import dateplan.composeapp.generated.resources.add_memory
import dateplan.composeapp.generated.resources.break_relationship
import dateplan.composeapp.generated.resources.break_relationship_msg
import dateplan.composeapp.generated.resources.cancel
import dateplan.composeapp.generated.resources.`continue`
import dateplan.composeapp.generated.resources.days_together
import dateplan.composeapp.generated.resources.error_network_msg
import dateplan.composeapp.generated.resources.home_no_relationship_msg1
import dateplan.composeapp.generated.resources.memories
import dateplan.composeapp.generated.resources.memories_description
import dateplan.composeapp.generated.resources.no_memories
import dateplan.composeapp.generated.resources.relationship
import dateplan.composeapp.generated.resources.start_day
import dateplan.composeapp.generated.resources.warning_relationship_no_exists
import dateplan.composeapp.generated.resources.widget_description
import dateplan.composeapp.generated.resources.widget_preview
import kotlinx.datetime.LocalDate
import mayckgomes.com.dateplan.core.network.isOnline
import mayckgomes.com.dateplan.core.theme.theme.AppTheme
import mayckgomes.com.dateplan.core.utils.DateFormat
import mayckgomes.com.dateplan.core.utils.DateParse
import mayckgomes.com.dateplan.domain.useCases.memories.ActualMemory
import mayckgomes.com.dateplan.presentation.components.ads.AdsBanner
import mayckgomes.com.dateplan.presentation.components.ads.AdsId
import mayckgomes.com.dateplan.presentation.components.dialog.dialog.Dialog
import mayckgomes.com.dateplan.presentation.components.dialog.simpleDialog.SimpleDialog
import mayckgomes.com.dateplan.presentation.components.dialog.simpleDialog.SimpleDialogTypes
import mayckgomes.com.dateplan.presentation.components.dialog.simpleDialog.SimpleDialogWithImage
import mayckgomes.com.dateplan.presentation.components.icons.Icons
import mayckgomes.com.dateplan.presentation.components.listItems.memoriesListItem.MemoriesListItem
import mayckgomes.com.dateplan.presentation.components.shimmerComponents.ShimmerListItem
import mayckgomes.com.dateplan.presentation.components.shimmerComponents.shimmerEffect
import mayckgomes.com.dateplan.presentation.components.styledComponents.StyledButton
import mayckgomes.com.dateplan.presentation.components.styledComponents.StyledDatePicker
import mayckgomes.com.dateplan.presentation.components.styledComponents.StyledDatePickerTime
import network.chaintech.kmp_date_time_picker.utils.now
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.koinInject
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalTime::class, ExperimentalMaterial3Api::class)
@Composable
fun RelationshipScreen(
    memory: (Boolean) -> Unit
) {

    val viewmodel: RelationshipViewmodel = koinInject()
    val actualMemory: ActualMemory = koinInject()

    val datePickerState = rememberDatePickerState()
    val pullToRefreshState = rememberPullToRefreshState()

    val user by viewmodel.user.collectAsStateWithLifecycle()

    val network by viewmodel.network.collectAsStateWithLifecycle()
    val isLoadingRelationship by viewmodel.isLoadingRelationship.collectAsStateWithLifecycle()
    val isLoadingMemories by viewmodel.isLoadingMemories.collectAsStateWithLifecycle()
    val loadingIndicator by viewmodel.loadingIndicator.collectAsStateWithLifecycle()
    val showDatePicker by viewmodel.showDatePicker.collectAsStateWithLifecycle()

    val showBreakRelationshipMenu by viewmodel.showBreakRelationshipMenu.collectAsStateWithLifecycle()
    val showBreakRelationshipDialog by viewmodel.showBreakRelationshipDialog.collectAsStateWithLifecycle()

    val showMemoriesHelpDialog by viewmodel.showMemoriesHelpDialog.collectAsStateWithLifecycle()
    val showWidgetHelpDialog by viewmodel.showWidgetHelpDialog.collectAsStateWithLifecycle()

    val showNoRelationshipError by viewmodel.showNoRelationshipError.collectAsStateWithLifecycle()
    val showOfflineError by viewmodel.showOfflineError.collectAsStateWithLifecycle()

    val dayOne by viewmodel.dayInitial.collectAsStateWithLifecycle()
    val nomePar by viewmodel.partnerName.collectAsStateWithLifecycle()

    val memoriesList by viewmodel.memories.collectAsStateWithLifecycle()

    var daysTogether by rememberSaveable {
        mutableStateOf(LocalDate.now().toEpochDays() - dayOne.toEpochDays())
    }

    LaunchedEffect(dayOne) {

        daysTogether = LocalDate.now().toEpochDays() - dayOne.toEpochDays()

    }

    AppTheme {

        PullToRefreshBox(
            state = pullToRefreshState,
            isRefreshing = loadingIndicator,
            onRefresh = { viewmodel.updateScreen() },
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

            if (user.relationshipId == null) {

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 24.dp)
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

                }

            } else {

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 24.dp)
                        .verticalScroll(rememberScrollState())
                ) {

                    if ((user.plan == "gratis" || user.plan == "Free") && network.isOnline()) {
                        AdsBanner(
                            idAndroid = AdsId.relationship,
                            idIos = null,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(Modifier.height(10.dp))
                    } else {
                        Spacer(Modifier.size(40.dp))
                    }

                    Text(
                        text = stringResource(Res.string.relationship),
                        style = MaterialTheme.typography.titleLarge
                    )

                    Spacer(Modifier.size(20.dp))

                    val surfaceColors = arrayOf(
                        0.0f to MaterialTheme.colorScheme.primary.copy(alpha = 0.35f), // vermelho forte no início
                        0.15f to MaterialTheme.colorScheme.primary.copy(alpha = 0.18f),
                        0.65f to MaterialTheme.colorScheme.surface,
                        0.85f to MaterialTheme.colorScheme.surface,
                        1.0f to MaterialTheme.colorScheme.primary.copy(alpha = 0.18f)
                    )

                    // box com titulo
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(
                                Brush.linearGradient(
                                    colorStops = surfaceColors
                                )
                            ),
                        color = Color.Transparent
                    ) {

                        Box(
                            modifier = Modifier
                                .fillMaxSize(1f)
                                .padding(20.dp)
                        ) {

                            if (isLoadingRelationship) {

                                Column(
                                    modifier = Modifier.align(Alignment.Center),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ){
                                    Text(
                                        text = "                              ",
                                        style = MaterialTheme.typography.headlineLarge,
                                        modifier = Modifier
                                            .shimmerEffect()
                                    )
                                    Spacer(Modifier.height(10.dp))
                                    Text(
                                        text = "❤️"
                                    )
                                }

                            } else {


                                Column(
                                    modifier = Modifier.align(Alignment.Center),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(
                                        text = "${user.name}&${nomePar}",
                                        style = MaterialTheme.typography.headlineLarge
                                    )
                                    Spacer(Modifier.height(10.dp))
                                    Text(
                                        text = "❤️"
                                    )
                                }

                                Column(
                                    modifier = Modifier
                                        .align(Alignment.TopEnd),
                                ) {

                                    Text(
                                        text = "...",
                                        color = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.clickable {

                                            viewmodel.setShowBreakRelationshipMenu(true)

                                        }
                                    )

                                    DropdownMenu(
                                        expanded = showBreakRelationshipMenu,
                                        onDismissRequest = {
                                            viewmodel.setShowBreakRelationshipMenu(
                                                false
                                            )
                                        }
                                    ) {

                                        DropdownMenuItem(
                                            onClick = {
                                                viewmodel.setShowBreakRelationshipMenu(false)
                                                viewmodel.setShowBreakRelationshipDialog(true)
                                            },
                                            text = {
                                                Text(
                                                    text = stringResource(Res.string.break_relationship),
                                                    color = MaterialTheme.colorScheme.primary,
                                                )
                                            }
                                        )

                                    }

                                }
                            }

                        }
                    }

                    Spacer(Modifier.size(20.dp))

                    // row de dias juntos e value inicial

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(125.dp),
                        horizontalArrangement = Arrangement.spacedBy(1.dp)
                    ) {

                        Surface(
                            modifier = Modifier
                                .weight(1f),
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary),
                            color = MaterialTheme.colorScheme.background
                        ) {

                            Column(
                                modifier = Modifier
                                    .fillMaxSize(1f)
                                    .padding(12.dp),
                                verticalArrangement = Arrangement.SpaceBetween
                            ) {

                                Row(
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    modifier = Modifier.fillMaxWidth(1f),
                                ) {
                                    Text(
                                        text = stringResource(Res.string.days_together),
                                        style = MaterialTheme.typography.bodyMedium
                                    )

                                    Icon(
                                        imageVector = Icons.Help,
                                        contentDescription = "widget dialog",
                                        tint = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.clickable {
                                            viewmodel.setShowWidgetHelpDialog(true)
                                        }
                                    )

                                }

                                if (isLoadingRelationship) {

                                    Text(
                                        text = "                              ",
                                        style = MaterialTheme.typography.bodyLarge,
                                        modifier = Modifier.shimmerEffect()
                                    )

                                } else {

                                    Text(
                                        text = daysTogether.toString(),
                                        style = MaterialTheme.typography.bodyLarge
                                    )
                                }
                            }

                        }


                        Spacer(Modifier.size(20.dp))


                        Surface(
                            modifier = Modifier
                                .weight(1f),
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary),
                            color = MaterialTheme.colorScheme.background
                        ) {

                            Column(
                                modifier = Modifier
                                    .fillMaxSize(1f)
                                    .padding(12.dp)
                                    .clickable {

                                        if (network.isOnline()) {
                                            viewmodel.setShowDatePicker(true)
                                        }

                                    },
                                verticalArrangement = Arrangement.SpaceBetween
                            ) {

                                Row(
                                    modifier = Modifier.fillMaxWidth(1f),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = stringResource(Res.string.start_day),
                                        style = MaterialTheme.typography.bodyMedium
                                    )

                                    if (network.isOnline()) {
                                        Icon(
                                            imageVector = Icons.Edit,
                                            contentDescription = "edit date",
                                            tint = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }

                                if (isLoadingRelationship) {

                                    Text(
                                        text = "                              ",
                                        style = MaterialTheme.typography.bodyLarge,
                                        modifier = Modifier.shimmerEffect()
                                    )

                                } else {

                                    Text(
                                        text = DateFormat(dayOne),
                                        style = MaterialTheme.typography.bodyLarge
                                    )

                                }
                            }

                        }

                    }

                    Spacer(Modifier.size(20.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = stringResource(Res.string.memories),
                            style = MaterialTheme.typography.titleLarge
                        )

                        Icon(
                            imageVector = Icons.Help,
                            contentDescription = "memory help Dialog",
                            tint = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.clickable {
                                viewmodel.setShowMemoriesHelpDialog(true)
                            }
                        )

                    }

                    Spacer(Modifier.size(20.dp))

                    AnimatedVisibility (network.isOnline()) {

                        StyledButton(
                            onClick = {

                                actualMemory.setMemory(null)

                                memory(false)
                            },
                            conteinerColor = MaterialTheme.colorScheme.primary,
                            text = {
                                Text(
                                    text = stringResource(Res.string.add_memory),
                                    color = MaterialTheme.colorScheme.background
                                )
                            }
                        )

                    }

                    Spacer(Modifier.size(10.dp))

                    if (isLoadingMemories) {

                        LazyColumn(
                            modifier = Modifier
                                .size(500.dp)
                        ) {

                            items(2) {

                                ShimmerListItem()

                                Spacer(Modifier.size(12.dp))

                            }
                        }

                    } else {

                        if (memoriesList.isNotEmpty()) {

                            LazyColumn(
                                modifier = Modifier
                                    .size(500.dp)
                            ) {

                                items(memoriesList.sortedBy {
                                    DateParse(it.date)
                                }) {

                                    MemoriesListItem(
                                        memory = it,
                                        onClick = {

                                            actualMemory.setMemory(it)

                                            memory(true)

                                        }
                                    )

                                    Spacer(Modifier.size(12.dp))

                                }

                            }
                        } else {

                            Box(
                                modifier = Modifier
                                    .fillMaxSize(1f)
                                    .padding(24.dp),
                                contentAlignment = Alignment.Center

                            ) {

                                Text(
                                    text = stringResource(Res.string.no_memories),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.primary,
                                    textAlign = TextAlign.Center
                                )

                            }

                        }
                    }

                }

            }

        }

        if (showDatePicker) {

            StyledDatePicker(
                state = datePickerState,
                onDismiss = { viewmodel.setShowDatePicker(false) },
                time = StyledDatePickerTime.Past,
                onConfirm = {

                    viewmodel.setDayInitial(it)
                    viewmodel.editDayInitial(it)

                    viewmodel.setShowDatePicker(false)

                },
            )
        }

        if (showBreakRelationshipDialog) {

            Dialog(
                textTitle = stringResource(Res.string.break_relationship),
                textMain = stringResource(Res.string.break_relationship_msg),
                textDimiss = stringResource(Res.string.cancel),
                textConfirm = stringResource(Res.string.`continue`),
                onDimissRequest = { viewmodel.setShowBreakRelationshipDialog(false) },
                onConfirmRequest = {

                    viewmodel.setShowBreakRelationshipDialog(false)

                    viewmodel.breakRelationship()

                }
            )

        }

        if (showMemoriesHelpDialog) {

            SimpleDialog(
                type = SimpleDialogTypes.Help,
                textMain = stringResource(Res.string.memories_description),
                onConfirmRequest = { viewmodel.setShowMemoriesHelpDialog(false) }
            )

        }

        if (showNoRelationshipError) {

            SimpleDialog(
                type = SimpleDialogTypes.Warning,
                textMain = stringResource(Res.string.warning_relationship_no_exists),
                onConfirmRequest = { viewmodel.setshowNoRelationshipError(false) }
            )

        }

        if (showWidgetHelpDialog) {

            SimpleDialogWithImage(
                type = SimpleDialogTypes.Help,
                image = painterResource(Res.drawable.widget_preview),
                textMain = stringResource(Res.string.widget_description),
                onConfirmRequest = { viewmodel.setShowWidgetHelpDialog(false) }
            )

        }

        if (showOfflineError){

            SimpleDialog(
                textMain = stringResource(Res.string.error_network_msg),
                onConfirmRequest = { viewmodel.setshowOfflineError(false) },
                type = SimpleDialogTypes.Warning
            )

        }

    }
}
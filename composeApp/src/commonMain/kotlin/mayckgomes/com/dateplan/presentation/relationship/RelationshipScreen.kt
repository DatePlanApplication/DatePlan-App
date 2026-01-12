package mayckgomes.com.dateplan.presentation.relationship

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dateplan.composeapp.generated.resources.Res
import dateplan.composeapp.generated.resources.break_relationship
import dateplan.composeapp.generated.resources.break_relationship_msg
import dateplan.composeapp.generated.resources.cancel
import dateplan.composeapp.generated.resources.`continue`
import dateplan.composeapp.generated.resources.days_together
import dateplan.composeapp.generated.resources.home_no_relationship_msg1
import dateplan.composeapp.generated.resources.relationship
import dateplan.composeapp.generated.resources.start_day
import kotlinx.datetime.LocalDate
import mayckgomes.com.dateplan.components.ads.AdsBanner
import mayckgomes.com.dateplan.components.dialog.Dialog
import mayckgomes.com.dateplan.components.icons.Icons
import mayckgomes.com.dateplan.components.shimmerComponents.shimmerEffect
import mayckgomes.com.dateplan.components.styledComponents.StyledDatePicker
import mayckgomes.com.dateplan.components.styledComponents.StyledDatePickerTime
import mayckgomes.com.dateplan.theme.theme.AppTheme
import mayckgomes.com.dateplan.utils.DateFormat
import network.chaintech.kmp_date_time_picker.utils.now
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalTime::class)
@Preview(showBackground = true)
@Composable
fun RelationshipScreen() {

    val viewmodel: RelationshipViewmodel = koinViewModel()

    val datePickerState = rememberDatePickerState()

    val user by viewmodel.user.collectAsStateWithLifecycle()
    val isConnected by viewmodel.isConnected.collectAsStateWithLifecycle()
    val isLoading by viewmodel.isLoading.collectAsStateWithLifecycle()
    val loadingIndicator by viewmodel.loadingIndicator.collectAsStateWithLifecycle()
    val showDatePicker by viewmodel.showDatePicker.collectAsStateWithLifecycle()

    val showBreakRelationshipMenu by viewmodel.showBreakRelationshipMenu.collectAsStateWithLifecycle()
    val showBreakRelationshipAlert by viewmodel.showBreakRelationshipAlert.collectAsStateWithLifecycle()

    val dayOne by viewmodel.dayInitial.collectAsStateWithLifecycle()
    val nomePar by viewmodel.partnerName.collectAsStateWithLifecycle()

    var daysTogether by rememberSaveable{
        mutableStateOf(if(dayOne != null ) LocalDate.now().toEpochDays() - dayOne!!.toEpochDays() else 0)
    }

    LaunchedEffect(dayOne){

        daysTogether = if(dayOne != null ) LocalDate.now().toEpochDays() - dayOne!!.toEpochDays() else 0

    }

    AppTheme {

        PullToRefreshBox(
            isRefreshing = loadingIndicator,
            onRefresh = { viewmodel.updatePartnerName() }
        ) {

            if (user.idRelacionamento == null){

                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ){

                    Column(
                        Modifier.fillMaxWidth()
                    ){

                        Text(
                            text = stringResource(Res.string.home_no_relationship_msg1),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            textAlign = TextAlign.Center
                        )

                    }

                }

            } else {

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 24.dp)
                        .padding(top = if (user.plano == "gratis") 0.dp else 40.dp)
                        .verticalScroll(rememberScrollState())
                ) {

                    if (user.plano == "gratis" && isConnected) {
                        AdsBanner(
                            idAndroid = "ca-app-pub-3940256099942544/6300978111",
                            idIos = null
                        )
                        Spacer(Modifier.height(10.dp))
                    }

                    Text(
                        text = stringResource(Res.string.relationship),
                        style = MaterialTheme.typography.titleLarge
                    )

                    Spacer(Modifier.size(20.dp))

                    // box com foto e titulo
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(225.dp),
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.onBackground),
                        color = MaterialTheme.colorScheme.background
                    ) {

                        Box(
                            modifier = Modifier
                                .fillMaxSize(1f)
                                .padding(12.dp)
                        ) {

                            if (isLoading){

                                Text(
                                    text = "                              ",
                                    style = MaterialTheme.typography.bodyMedium,
                                    modifier = Modifier
                                        .align(Alignment.BottomStart)
                                        .shimmerEffect()
                                )

                            } else {

                                Text(
                                    text = "${user.nome}&${nomePar}",
                                    modifier = Modifier.align(Alignment.BottomStart)
                                )

                                Column(
                                    modifier = Modifier
                                        .align(Alignment.TopEnd),
                                    ){

                                    Row(
                                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
//                                        Icon(
//                                            imageVector = Icons.Edit,
//                                            tint = MaterialTheme.colorScheme.primary,
//                                            contentDescription = "edit",
//                                            modifier = Modifier
//                                                .clickable {
//
//                                                }
//
//                                        )

                                        Text(
                                            text = "...",
                                            color = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.clickable {

                                                viewmodel.setShowBreakRelationshipMenu(true)

                                            }
                                        )
                                    }

                                    DropdownMenu(
                                        expanded = showBreakRelationshipMenu,
                                        onDismissRequest = {viewmodel.setShowBreakRelationshipMenu(false)}
                                    ){

                                        DropdownMenuItem(
                                            onClick = {
                                                viewmodel.setShowBreakRelationshipMenu(false)
                                                viewmodel.setShowBreakRelationshipAlert(true)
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

                    // row de dias juntos e data inicial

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

                                Text(
                                    text = stringResource(Res.string.days_together),
                                    style = MaterialTheme.typography.bodyMedium
                                )

                                if (isLoading){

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

                                        if (isConnected) {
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

                                    if (isConnected) {
                                        Icon(
                                            imageVector = Icons.Edit,
                                            contentDescription = "edit date",
                                            tint = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }

                                if (isLoading){

                                    Text(
                                        text = "                              ",
                                        style = MaterialTheme.typography.bodyLarge,
                                        modifier = Modifier.shimmerEffect()
                                    )

                                } else {

                                    Text(
                                        text = DateFormat(dayOne!!),
                                        style = MaterialTheme.typography.bodyLarge
                                    )

                                }
                            }

                        }

                    }

                }

            }

        }

        if (showDatePicker){

            StyledDatePicker(
                state = datePickerState,
                onDismiss = { viewmodel.setShowDatePicker(false)},
                time = StyledDatePickerTime.Past,
                onConfirm = {

                    viewmodel.setDayInitial(it)

                    viewmodel.setShowDatePicker(false)

                },
            )
        }

        if (showBreakRelationshipAlert){

            Dialog(
                textTitle = stringResource(Res.string.break_relationship),
                textMain = stringResource(Res.string.break_relationship_msg),
                textDimiss = stringResource(Res.string.cancel),
                textConfirm = stringResource(Res.string.`continue`),
                onDimissRequest = { viewmodel.setShowBreakRelationshipAlert(false) },
                onConfirmRequest = {

                    viewmodel.setShowBreakRelationshipAlert(false)

                    viewmodel.breakRelationship()

                }
            )

        }

    }
}
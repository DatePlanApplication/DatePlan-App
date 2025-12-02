package mayckgomes.com.dateplan.presentation.relationship

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDefaults
import androidx.compose.material3.DatePickerDialog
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
import dateplan.composeapp.generated.resources.home_no_relationship_msg1
import dateplan.composeapp.generated.resources.relationship
import dateplan.composeapp.generated.resources.select
import kotlinx.datetime.LocalDate
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import mayckgomes.com.dateplan.components.ads.AdsBanner
import mayckgomes.com.dateplan.components.icons.Icons
import mayckgomes.com.dateplan.theme.theme.AppTheme
import mayckgomes.com.dateplan.utils.DateFormat
import network.chaintech.kmp_date_time_picker.utils.now
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

@OptIn(ExperimentalTime::class)
@Preview(showBackground = true)
@Composable
fun RelationshipScreen() {

    val viewmodel: RelationshipViewmodel = koinViewModel()

    val datePickerState = rememberDatePickerState()

    val user by viewmodel.user.collectAsStateWithLifecycle()
    val isConnected by viewmodel.isConnected.collectAsStateWithLifecycle()
    val isLoading by viewmodel.isLoading.collectAsStateWithLifecycle()
    val showDatePicker by viewmodel.showDatePicker.collectAsStateWithLifecycle()

    val dayOne by viewmodel.dayInitial.collectAsStateWithLifecycle()

    var daysTogether by rememberSaveable{
        mutableStateOf(LocalDate.now().toEpochDays() - dayOne.toEpochDays())
    }

    LaunchedEffect(dayOne){

        daysTogether = LocalDate.now().toEpochDays() - dayOne.toEpochDays()

    }

    AppTheme {

        if (user.idRelacionamento != null){

            PullToRefreshBox(
                isRefreshing = isLoading,
                onRefresh = { viewmodel.updateRelacionamento() }
            ) {

                if (isLoading){

                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ){
                        CircularProgressIndicator()
                    }

                } else {

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 24.dp)
                            .padding(top = if (user.plano == "gratis") 0.dp else 40.dp)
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
                                .fillMaxHeight(0.3f),
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.onBackground),
                            color = MaterialTheme.colorScheme.background
                        ) {

                            Box(
                                modifier = Modifier
                                    .fillMaxSize(1f)
                                    .padding(12.dp),
                                contentAlignment = Alignment.BottomStart,
                            ) {

                                Text(viewmodel.titulo)

                            }

                        }

                        // row de dias juntos e data inicial

                        Spacer(Modifier.size(20.dp))

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .fillMaxHeight(0.3f),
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
                                        text = "Dias Juntos",
                                        style = MaterialTheme.typography.bodyMedium
                                    )

                                    Text(
                                        text = daysTogether.toString()
                                    )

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
                                            text = "Dia inicial",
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

                                    Text(
                                        text = DateFormat(dayOne)
                                    )

                                }

                            }

                        }


                    }

                }

            }

        } else {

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

        }

        if (showDatePicker){
            DatePickerDialog(
                onDismissRequest = {viewmodel.setShowDatePicker(false)},
                confirmButton = {

                    Button(
                        enabled = datePickerState.selectedDateMillis != null,
                        onClick = {

                            val instant =
                                Instant.fromEpochMilliseconds(datePickerState.selectedDateMillis!!).toLocalDateTime(TimeZone.currentSystemDefault()).date

                            if (instant <= LocalDate.now()){

                                viewmodel.setDayInitial(instant)

                                viewmodel.setShowDatePicker(false)
                            }

                        },
                        shape = RoundedCornerShape(12.dp),
                    ){

                        Text(
                            text = stringResource(Res.string.select),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.background
                        )

                    }

                },
                colors = DatePickerDefaults.colors(
                    containerColor = MaterialTheme.colorScheme.background,
                    selectedDayContainerColor = MaterialTheme.colorScheme.primary,
                    selectedDayContentColor = MaterialTheme.colorScheme.background,
                    dayContentColor = MaterialTheme.colorScheme.onBackground,
                    dayInSelectionRangeContentColor = MaterialTheme.colorScheme.background
                )
            ){
                DatePicker(
                    state = datePickerState,
                    colors = DatePickerDefaults.colors(
                        containerColor = MaterialTheme.colorScheme.background,
                        selectedDayContainerColor = MaterialTheme.colorScheme.primary,
                        selectedDayContentColor = MaterialTheme.colorScheme.background,
                        dayContentColor = MaterialTheme.colorScheme.onBackground,
                        dayInSelectionRangeContentColor = MaterialTheme.colorScheme.background
                    )
                )
            }

        }
    }
}
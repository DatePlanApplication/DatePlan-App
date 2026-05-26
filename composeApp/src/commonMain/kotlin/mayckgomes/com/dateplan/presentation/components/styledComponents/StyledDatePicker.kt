package mayckgomes.com.dateplan.presentation.components.styledComponents

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDefaults
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DatePickerState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import dateplan.composeapp.generated.resources.Res
import dateplan.composeapp.generated.resources.select
import kotlinx.datetime.LocalDate
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import mayckgomes.com.dateplan.core.theme.theme.AppTheme
import network.chaintech.kmp_date_time_picker.utils.now
import org.jetbrains.compose.resources.stringResource
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

@OptIn(ExperimentalTime::class)
@Composable
fun StyledDatePicker(
    state: DatePickerState,
    onDismiss: () -> Unit,
    onConfirm: (LocalDate) -> Unit,
    time: mayckgomes.com.dateplan.presentation.components.styledComponents.StyledDatePickerTime = _root_ide_package_.mayckgomes.com.dateplan.presentation.components.styledComponents.StyledDatePickerTime.Both,
) {
    AppTheme{

        DatePickerDialog(
            onDismissRequest = onDismiss,
            confirmButton = {

                Button(
                    enabled = if(state.selectedDateMillis != null) {

                        val instant =
                            Instant
                                .fromEpochMilliseconds(state.selectedDateMillis!!)
                                .toLocalDateTime(TimeZone.UTC)
                                .date

                        when (time) {

                            _root_ide_package_.mayckgomes.com.dateplan.presentation.components.styledComponents.StyledDatePickerTime.Future -> {

                                instant >= LocalDate.now() && state.selectedDateMillis != null

                            }

                            _root_ide_package_.mayckgomes.com.dateplan.presentation.components.styledComponents.StyledDatePickerTime.Past -> {

                                instant <= LocalDate.now() && state.selectedDateMillis != null

                            }


                            _root_ide_package_.mayckgomes.com.dateplan.presentation.components.styledComponents.StyledDatePickerTime.Both -> {

                                state.selectedDateMillis != null

                            }

                        }
                    } else { false},
                    onClick = {

                        val instant =
                            Instant
                                .fromEpochMilliseconds(state.selectedDateMillis!!)
                                .toLocalDateTime(TimeZone.UTC)
                                .date


                        onConfirm(instant)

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
                containerColor = MaterialTheme.colorScheme.surface,
                selectedDayContainerColor = MaterialTheme.colorScheme.primary,
                selectedDayContentColor = MaterialTheme.colorScheme.background,
                dayContentColor = MaterialTheme.colorScheme.onBackground,
                dayInSelectionRangeContentColor = MaterialTheme.colorScheme.background
            )
        ){
            DatePicker(
                state = state,
                colors = DatePickerDefaults.colors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    selectedDayContainerColor = MaterialTheme.colorScheme.primary,
                    selectedDayContentColor = MaterialTheme.colorScheme.background,
                    dayContentColor = MaterialTheme.colorScheme.onBackground,
                    dayInSelectionRangeContentColor = MaterialTheme.colorScheme.background
                )
            )
        }

    }
}

enum class StyledDatePickerTime{
    Future,Past,Both
}
package mayckgomes.com.dateplan.components.styledComponents

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import dateplan.composeapp.generated.resources.Res
import dateplan.composeapp.generated.resources.april
import dateplan.composeapp.generated.resources.august
import dateplan.composeapp.generated.resources.december
import dateplan.composeapp.generated.resources.february
import dateplan.composeapp.generated.resources.january
import dateplan.composeapp.generated.resources.july
import dateplan.composeapp.generated.resources.june
import dateplan.composeapp.generated.resources.march
import dateplan.composeapp.generated.resources.may
import dateplan.composeapp.generated.resources.november
import dateplan.composeapp.generated.resources.october
import dateplan.composeapp.generated.resources.september
import kotlinx.datetime.LocalDate
import mayckgomes.com.dateplan.theme.theme.AppTheme
import network.chaintech.kmp_date_time_picker.ui.datepicker.WheelDatePickerView
import network.chaintech.kmp_date_time_picker.utils.DateTimePickerView
import network.chaintech.kmp_date_time_picker.utils.WheelPickerDefaults
import network.chaintech.kmp_date_time_picker.utils.now
import org.jetbrains.compose.resources.stringResource

@Composable
fun StyledDatePicker(
    show: Boolean,
    onDimiss: () -> Unit,
    onConfirm: (LocalDate) -> Unit,
    title: String,
    doneText: String
) {
    AppTheme{
        WheelDatePickerView(
            height = 300.dp,
            title = title,
            titleStyle = MaterialTheme.typography.bodyMedium,
            doneLabel = doneText,
            doneLabelStyle = MaterialTheme.typography.bodyMedium,
            containerColor = MaterialTheme.colorScheme.background,
            selectedDateTextStyle = MaterialTheme.typography.headlineMedium.copy(
                color = MaterialTheme.colorScheme.onBackground
            ),
            defaultDateTextStyle = MaterialTheme.typography.headlineMedium.copy(
                color = MaterialTheme.colorScheme.onBackground
            ),
            selectorProperties = WheelPickerDefaults.selectorProperties(enabled = true, borderColor = MaterialTheme.colorScheme.primary),
            customMonthNames = listOf(
                stringResource(Res.string.january),
                stringResource(Res.string.february),
                stringResource(Res.string.march),
                stringResource(Res.string.april),
                stringResource(Res.string.may),
                stringResource(Res.string.june),
                stringResource(Res.string.august),
                stringResource(Res.string.july),
                stringResource(Res.string.september),
                stringResource(Res.string.october),
                stringResource(Res.string.november),
                stringResource(Res.string.december),
            ),
            dateTimePickerView = DateTimePickerView.DIALOG_VIEW,
            minDate = LocalDate.now(),
            showDatePicker = show,
            onDismiss = onDimiss,
            onDoneClick = { onConfirm(it) }
        )
    }
}
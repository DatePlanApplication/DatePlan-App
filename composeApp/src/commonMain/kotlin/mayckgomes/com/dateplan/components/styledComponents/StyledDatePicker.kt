package mayckgomes.com.dateplan.components.styledComponents

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import kotlinx.datetime.LocalDate
import mayckgomes.com.dateplan.theme.theme.AppTheme
import network.chaintech.kmp_date_time_picker.ui.datepicker.WheelDatePickerView
import network.chaintech.kmp_date_time_picker.utils.DateTimePickerView
import network.chaintech.kmp_date_time_picker.utils.WheelPickerDefaults
import network.chaintech.kmp_date_time_picker.utils.now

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
                "Janeiro",
                "Fevereiro",
                "Março",
                "Abril",
                "Maio",
                "Junho",
                "Julho",
                "Agosto",
                "Setembro",
                "Outubro",
                "Novembro",
                "Dezembro"
            ),
            dateTimePickerView = DateTimePickerView.DIALOG_VIEW,
            minDate = LocalDate.now(),
            showDatePicker = show,
            onDismiss = onDimiss,
            onDoneClick = { onConfirm(it) }
        )
    }
}
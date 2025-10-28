package mayckgomes.com.dateplan.components.styledComponents

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import kotlinx.datetime.LocalTime
import mayckgomes.com.dateplan.theme.theme.AppTheme
import mayckgomes.com.dateplan.utils.is24HourFormat
import network.chaintech.kmp_date_time_picker.ui.timepicker.WheelTimePickerView
import network.chaintech.kmp_date_time_picker.utils.DateTimePickerView
import network.chaintech.kmp_date_time_picker.utils.TimeFormat
import network.chaintech.kmp_date_time_picker.utils.WheelPickerDefaults

@Composable
fun StyledTimePicker(
    show: Boolean,
    onDimiss: () -> Unit,
    onConfirm: (LocalTime) -> Unit,
    title: String,
    doneText: String
) {

    AppTheme {

        WheelTimePickerView(
            height = 300.dp,
            title = title,
            showTimePicker = show,
            titleStyle = MaterialTheme.typography.bodyMedium,
            doneLabel = doneText,
            doneLabelStyle = MaterialTheme.typography.bodyMedium,
            containerColor = MaterialTheme.colorScheme.background,
            selectorProperties = WheelPickerDefaults.selectorProperties(enabled = true, borderColor = MaterialTheme.colorScheme.primary),
            onDismiss = onDimiss,
            onDoneClick = { onConfirm(it) },
            selectedTextStyle = MaterialTheme.typography.headlineMedium.copy(
                color = MaterialTheme.colorScheme.onBackground
            ),
            defaultTextStyle = MaterialTheme.typography.headlineMedium.copy(
                color = MaterialTheme.colorScheme.onBackground
            ),
            dateTimePickerView = DateTimePickerView.DIALOG_VIEW,
            timeFormat = if (is24HourFormat()) TimeFormat.HOUR_24 else TimeFormat.AM_PM
        )

    }

}
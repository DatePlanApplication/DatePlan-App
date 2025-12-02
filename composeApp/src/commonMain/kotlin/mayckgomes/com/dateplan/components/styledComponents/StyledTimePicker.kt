package mayckgomes.com.dateplan.components.styledComponents

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TimePicker
import androidx.compose.material3.TimePickerDefaults
import androidx.compose.material3.TimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import dateplan.composeapp.generated.resources.Res
import dateplan.composeapp.generated.resources.cancel
import dateplan.composeapp.generated.resources.done
import dateplan.composeapp.generated.resources.select_hour
import kotlinx.datetime.LocalTime
import mayckgomes.com.dateplan.theme.theme.AppTheme
import org.jetbrains.compose.resources.stringResource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StyledTimePicker(
    state: TimePickerState,
    onDismiss: () -> Unit,
    onConfirm: (LocalTime) -> Unit
) {

    AppTheme {

        Dialog(onDismissRequest = onDismiss) {

            Surface(
                color = MaterialTheme.colorScheme.background,
                shape = RoundedCornerShape(16.dp),
                tonalElevation = 0.dp
            ) {
                Column(
                    modifier = Modifier.padding(20.dp)
                ) {

                    Text(
                        text = stringResource(Res.string.select_hour),
                        color = MaterialTheme.colorScheme.onBackground,
                        style = MaterialTheme.typography.titleMedium
                    )

                    Spacer(Modifier.height(12.dp))

                    TimePicker(
                        state = state,
                        colors = TimePickerDefaults.colors(
                            containerColor = MaterialTheme.colorScheme.background,
                            clockDialColor = MaterialTheme.colorScheme.surface,
                            selectorColor = MaterialTheme.colorScheme.primary,
                            clockDialSelectedContentColor = MaterialTheme.colorScheme.background,
                            clockDialUnselectedContentColor = MaterialTheme.colorScheme.onBackground,
                            timeSelectorSelectedContainerColor = MaterialTheme.colorScheme.primary,
                            timeSelectorSelectedContentColor = MaterialTheme.colorScheme.surface,
                            periodSelectorBorderColor = MaterialTheme.colorScheme.onBackground,
                            periodSelectorSelectedContainerColor = MaterialTheme.colorScheme.primary,
                            periodSelectorSelectedContentColor = MaterialTheme.colorScheme.onBackground
                        )
                    )

                    Spacer(Modifier.height(16.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        Button(
                            onClick = onDismiss,
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(stringResource(Res.string.cancel), color = MaterialTheme.colorScheme.background)
                        }

                        Button(
                            onClick = { onConfirm(LocalTime(state.hour, state.minute)) },
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(stringResource(Res.string.done), color = MaterialTheme.colorScheme.background)
                        }
                    }


                }

            }
        }
    }
}
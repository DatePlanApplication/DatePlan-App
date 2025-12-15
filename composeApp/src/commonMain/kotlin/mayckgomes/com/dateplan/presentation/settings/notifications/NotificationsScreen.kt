package mayckgomes.com.dateplan.presentation.settings.notifications

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dateplan.composeapp.generated.resources.Res
import dateplan.composeapp.generated.resources._1_hour_before
import dateplan.composeapp.generated.resources._2_hour_before
import dateplan.composeapp.generated.resources._30_minutes_before
import dateplan.composeapp.generated.resources.show_notifications_text
import mayckgomes.com.dateplan.theme.theme.AppTheme
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

@Preview
@Composable
fun NotificationsScreen() {

    val viewmodel: NotificationsViewmodel = koinViewModel()

    val actualTime = viewmodel.actualTime.collectAsStateWithLifecycle()

    AppTheme {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.background)
                .padding(horizontal = 24.dp)
        ) {

            Text(
                text = stringResource(Res.string.show_notifications_text),
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(Modifier.size(25.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                               .fillMaxWidth()
                               .clickable{ viewmodel.setTime(0) }
            ) {

                RadioButton(
                    onClick = {
                        viewmodel.setTime(0)
                    },
                    selected = actualTime.value == 0
                )

                Spacer(Modifier.width(5.dp))

                Text(
                    text = stringResource(Res.string._2_hour_before),
                    style = MaterialTheme.typography.bodyMedium
                )

            }

            Spacer(Modifier.width(15.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                               .fillMaxWidth()
                               .clickable{ viewmodel.setTime(1) }
            ) {

                RadioButton(
                    onClick = {
                        viewmodel.setTime(1)
                    },
                    selected = actualTime.value == 1
                )

                Spacer(Modifier.width(5.dp))

                Text(
                    text = stringResource(Res.string._1_hour_before),
                    style = MaterialTheme.typography.bodyMedium
                )

            }

            Spacer(Modifier.width(15.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                               .fillMaxWidth()
                               .clickable{ viewmodel.setTime(2) }
            ) {

                RadioButton(
                    onClick = {viewmodel.setTime(2)},
                    selected = actualTime.value == 2
                )

                Spacer(Modifier.width(5.dp))

                Text(
                    text = stringResource(Res.string._30_minutes_before),
                    style = MaterialTheme.typography.bodyMedium
                )

            }

        }

    }

}
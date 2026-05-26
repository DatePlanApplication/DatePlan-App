package mayckgomes.com.dateplan.presentation.settings.theme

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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dateplan.composeapp.generated.resources.Res
import dateplan.composeapp.generated.resources.dark
import dateplan.composeapp.generated.resources.light
import dateplan.composeapp.generated.resources.system
import dateplan.composeapp.generated.resources.theme
import mayckgomes.com.dateplan.core.theme.theme.AppTheme
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@Preview
@Composable
fun ThemeScreen() {

    val viewmodel: ThemeViewmodel = koinViewModel()

    val actualTheme = viewmodel.actualTheme.collectAsStateWithLifecycle()

    AppTheme {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.background)
                .padding(horizontal = 24.dp)
        ) {

            Text(
                text = stringResource(Res.string.theme),
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(Modifier.size(25.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { viewmodel.setTheme(ThemeType.Light) }
            ) {

                RadioButton(
                    onClick = {
                        viewmodel.setTheme(ThemeType.Light)
                    },
                    selected = actualTheme.value == ThemeType.Light
                )

                Spacer(Modifier.width(5.dp))

                Text(
                    text = stringResource(Res.string.light),
                    style = MaterialTheme.typography.bodyMedium
                )

            }

            Spacer(Modifier.width(15.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { viewmodel.setTheme(ThemeType.Dark) }
            ) {

                RadioButton(
                    onClick = {
                        viewmodel.setTheme(ThemeType.Dark)
                    },
                    selected = actualTheme.value == ThemeType.Dark
                )

                Spacer(Modifier.width(5.dp))

                Text(
                    text = stringResource(Res.string.dark),
                    style = MaterialTheme.typography.bodyMedium
                )

            }

            Spacer(Modifier.width(15.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { viewmodel.setTheme(ThemeType.System) }
            ) {

                RadioButton(
                    onClick = { viewmodel.setTheme(ThemeType.System) },
                    selected = actualTheme.value == ThemeType.System
                )

                Spacer(Modifier.width(5.dp))

                Text(
                    text = stringResource(Res.string.system),
                    style = MaterialTheme.typography.bodyMedium
                )

            }

        }

    }

}
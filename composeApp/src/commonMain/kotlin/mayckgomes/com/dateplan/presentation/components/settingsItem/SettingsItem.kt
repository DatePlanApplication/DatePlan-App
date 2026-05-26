package mayckgomes.com.dateplan.presentation.components.settingsItem

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import mayckgomes.com.dateplan.presentation.components.icons.Icons
import mayckgomes.com.dateplan.core.theme.theme.AppTheme

@Composable
fun SettingsItem(
    onClick: () -> Unit,
    enabled: Boolean = true,
    icon: @Composable () -> Unit,
    title: @Composable () -> Unit,
    optionText: @Composable () -> Unit = {}
) {

    AppTheme {

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .clip(RoundedCornerShape(12.dp))
                .alpha(if (enabled) 1f else 0.38f)
                .background(MaterialTheme.colorScheme.surface)
                .clickable{

                    if (enabled){

                        onClick()

                    }
                }
                .padding(12.dp)

        ) {

            icon()

            Spacer(Modifier.width(12.dp))

            title()

            Spacer(Modifier.weight(1f))

            optionText()

            Spacer(Modifier.width(10.dp))

            Icon(
                imageVector = _root_ide_package_.mayckgomes.com.dateplan.presentation.components.icons.Icons.FowardArrow,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )

        }

    }

}
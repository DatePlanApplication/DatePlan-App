package mayckgomes.com.dateplan.presentation.components.listItems.memoriesListItem

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import mayckgomes.com.dateplan.presentation.components.icons.getListIcons
import mayckgomes.com.dateplan.domain.models.memories.MemoryRequest
import mayckgomes.com.dateplan.core.theme.theme.AppTheme
import mayckgomes.com.dateplan.core.utils.DateFormat
import mayckgomes.com.dateplan.core.utils.DateParse

@Composable
fun MemoriesListItem(
    memory: MemoryRequest,
    onClick: () -> Unit
){

    val iconsList =
        _root_ide_package_.mayckgomes.com.dateplan.presentation.components.icons.getListIcons()

    AppTheme{

        Surface(
            color = MaterialTheme.colorScheme.surface,
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .clickable{
                    onClick()
                }
                .fillMaxWidth()
        ) {

            val date = DateParse(memory.date)

            Column(
                modifier = Modifier.padding(24.dp)
            ) {

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Icon(
                        imageVector = iconsList[memory.iconId.toInt()],
                        modifier = Modifier.size(46.dp),
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )

                    Spacer(Modifier.size(24.dp))

                    Column {

                        Text(
                            text = DateFormat(date),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onBackground
                        )

                        Spacer(Modifier.size(9.dp))

                        Text(
                            text = memory.title,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary
                        )

                        Spacer(Modifier.size(9.dp))

                        Text(
                            text = memory.local,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }
                }

            }

        }
    }

}
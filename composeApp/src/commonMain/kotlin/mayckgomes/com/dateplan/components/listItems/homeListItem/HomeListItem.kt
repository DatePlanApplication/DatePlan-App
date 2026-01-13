package mayckgomes.com.dateplan.components.listItems.homeListItem

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import dateplan.composeapp.generated.resources.Res
import dateplan.composeapp.generated.resources.delete_date_msg1
import dateplan.composeapp.generated.resources.delete_date_msg2
import kotlinx.datetime.LocalDateTime
import mayckgomes.com.dateplan.components.icons.getCompromissosListIcons
import mayckgomes.com.dateplan.domain.models.date.CompromissoResponse
import mayckgomes.com.dateplan.domain.useCases.screens.NetworkScreens
import mayckgomes.com.dateplan.theme.theme.AppTheme
import mayckgomes.com.dateplan.utils.DateFormat
import mayckgomes.com.dateplan.utils.DateParse
import mayckgomes.com.dateplan.utils.TimeFormat
import mayckgomes.com.dateplan.utils.TimeParse
import network.chaintech.kmp_date_time_picker.utils.now
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.koinInject

@Composable
fun HomeListItem(
    compromisso: CompromissoResponse,
    onClick: () -> Unit,
    onDeleteCompromisso: () -> Unit
){

    val iconsList = getCompromissosListIcons()
    val network: NetworkScreens = koinInject()
    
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

            val date = DateParse(compromisso.data)

            val time = TimeParse(compromisso.hora)

            val dateTime = LocalDateTime(date,time)

            Column(
                modifier = Modifier.padding(24.dp)
            ) {

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Icon(
                        imageVector = iconsList[compromisso.idIcone],
                        modifier = Modifier.size(46.dp),
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )

                    Spacer(Modifier.size(24.dp))

                    Column {

                        Text(
                            text = "${DateFormat(date)} - ${TimeFormat(time)}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onBackground
                        )

                        Spacer(Modifier.size(9.dp))

                        Text(
                            text = compromisso.titulo,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary
                        )

                        Spacer(Modifier.size(9.dp))

                        Text(
                            text = compromisso.lugar,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }
                }

                if (dateTime <= LocalDateTime.now() && network.isConected.value){

                    Spacer(Modifier.size(15.dp))

                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {

                        Text(
                            text = stringResource(Res.string.delete_date_msg1),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        Text(
                            text = stringResource(Res.string.delete_date_msg2),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.clickable {

                                onDeleteCompromisso()

                            }
                        )

                    }

                }

            }

        }
    }

}
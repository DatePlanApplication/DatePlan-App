package mayckgomes.com.dateplan.components.homeListItem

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
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalTime
import kotlinx.datetime.format.char
import mayckgomes.com.dateplan.components.icons.getCompromissosListIcons
import mayckgomes.com.dateplan.domain.models.compromisso.CompromissoResponse
import mayckgomes.com.dateplan.theme.theme.AppTheme
import mayckgomes.com.dateplan.utils.DateParse
import mayckgomes.com.dateplan.utils.TimeParse
import network.chaintech.kmp_date_time_picker.utils.now

@Composable
fun HomeListItem(
    compromisso: CompromissoResponse,
    onClick: () -> Unit,
    onDeleteCompromisso: () -> Unit
){

    val iconsList = getCompromissosListIcons()
    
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
                            text = "${compromisso.data} - ${compromisso.hora}",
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

                if (LocalDate.now() >= date && LocalTime.now() >= time){

                    Spacer(Modifier.size(15.dp))

                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {

                        Text(
                            text = "Finalizar compromisso?",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        Text(
                            text = "Finalizar",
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
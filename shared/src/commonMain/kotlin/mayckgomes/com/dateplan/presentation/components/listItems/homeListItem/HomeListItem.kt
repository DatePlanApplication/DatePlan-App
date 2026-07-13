package mayckgomes.com.dateplan.presentation.components.listItems.homeListItem

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dateplan.shared.generated.resources.Res
import dateplan.shared.generated.resources.add_to_memory
import dateplan.shared.generated.resources.delete_date_msg1
import dateplan.shared.generated.resources.delete_date_msg2
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.datetime.LocalDateTime
import mayckgomes.com.dateplan.core.network.NetworkStatus
import mayckgomes.com.dateplan.core.network.NetworkStatusUseCase
import mayckgomes.com.dateplan.core.network.isOnline
import mayckgomes.com.dateplan.core.theme.theme.AppTheme
import mayckgomes.com.dateplan.core.utils.DateFormat
import mayckgomes.com.dateplan.core.utils.DateParse
import mayckgomes.com.dateplan.core.utils.TimeFormat
import mayckgomes.com.dateplan.core.utils.TimeParse
import mayckgomes.com.dateplan.domain.models.date.DateResponse
import mayckgomes.com.dateplan.presentation.components.icons.getListIcons
import network.chaintech.kmp_date_time_picker.utils.now
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.koinInject

@Composable
fun HomeListItem(
    dateResponse: DateResponse,
    onClick: () -> Unit,
    onDeleteDate: () -> Unit,
    onAddToMemory: () -> Unit
) {

    val iconsList = getListIcons()
    val networkUseCase: NetworkStatusUseCase = koinInject()

    val isOnline by networkUseCase.asStateFlow()
        .map { it == NetworkStatus.Online }
        .stateIn(
            scope = CoroutineScope(Dispatchers.IO),
            started = SharingStarted.Eagerly,
            initialValue = networkUseCase.asStateFlow().value.isOnline()
        ).collectAsStateWithLifecycle()

    AppTheme {

        Surface(
            color = MaterialTheme.colorScheme.surface,
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .clickable {
                    onClick()
                }
                .fillMaxWidth()
        ) {

            val date = DateParse(dateResponse.date)

            val time = TimeParse(dateResponse.time)

            val dateTime = LocalDateTime(date, time)

            Column(
                modifier = Modifier.padding(24.dp)
            ) {

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Icon(
                        imageVector = iconsList[dateResponse.iconId.toInt()],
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
                            text = dateResponse.title,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary
                        )

                        Spacer(Modifier.size(9.dp))

                        Text(
                            text = dateResponse.local,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }
                }

                AnimatedVisibility (dateTime <= LocalDateTime.now() && isOnline) {

                    Column{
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

                                    onDeleteDate()

                                }
                            )

                        }

                        Spacer(Modifier.size(15.dp))

                        Text(
                            text = stringResource(Res.string.add_to_memory),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier
                                .align(Alignment.End)
                                .clickable {

                                    onAddToMemory()

                                }
                        )
                    }
                }

            }

        }
    }

}
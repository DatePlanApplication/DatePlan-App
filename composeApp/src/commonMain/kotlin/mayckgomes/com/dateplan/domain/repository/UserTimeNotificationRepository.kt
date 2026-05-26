package mayckgomes.com.dateplan.domain.repository

import com.russhwolf.settings.Settings
import dateplan.composeapp.generated.resources.Res
import dateplan.composeapp.generated.resources._1_hour
import dateplan.composeapp.generated.resources._2_hour
import dateplan.composeapp.generated.resources._30_minutes
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.jetbrains.compose.resources.getString

class UserTimeNotificationRepository() {

    val repository = Settings()

    private val timeNotificationOption = repository.getInt("timeNotificationOption", 0)

    private val _timeNotificationOptionFlow = MutableStateFlow(timeNotificationOption)
    val timeNotificationOptionFlow = _timeNotificationOptionFlow.asStateFlow()

    /*
    * - opção 0 = 2 horas
    * - opção 1 = 1 hora
    * - opção 2 = 30 minutos
    */

    fun setTimeNotification(option: Int) {

        when (option) {

            0 -> {
                repository.putInt("timeNotificationOption", option)
                _timeNotificationOptionFlow.value = option
            }

            1 -> {
                repository.putInt("timeNotificationOption", option)
                _timeNotificationOptionFlow.value = option
            }

            2 -> {
                repository.putInt("timeNotificationOption", option)
                _timeNotificationOptionFlow.value = option
            }
        }
    }

    fun getTimeNotificationInMiliseconds(): Long {
        val twoHours = 2 * 60 * 60 * 1000L
        val oneHour = 1 * 60 * 60 * 1000L
        val halfHour = 30 * 60 * 1000L

        return when (timeNotificationOptionFlow.value) {
            0 -> twoHours
            1 -> oneHour
            2 -> halfHour
            else -> twoHours
        }
    }

    suspend fun getTimeNotificationInString(): String {

        return when (timeNotificationOptionFlow.value) {
            0 -> getString(Res.string._2_hour)
            1 -> getString(Res.string._1_hour)
            2 -> getString(Res.string._30_minutes)
            else -> getString(Res.string._2_hour)
        }

    }
}

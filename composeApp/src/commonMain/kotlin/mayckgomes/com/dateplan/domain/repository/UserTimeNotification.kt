package mayckgomes.com.dateplan.domain.repository

import dateplan.composeapp.generated.resources.Res
import dateplan.composeapp.generated.resources._1_hour
import dateplan.composeapp.generated.resources._2_hour
import dateplan.composeapp.generated.resources._30_minutes
import eu.anifantakis.lib.ksafe.KSafe
import eu.anifantakis.lib.ksafe.invoke
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.jetbrains.compose.resources.getString


class UserTimeNotification(
    private val repository: KSafe

){

    private val timeNotificationOption by repository(0,"timeNotificationOption",false)

    private val _timeNotificationOptionFlow = MutableStateFlow(timeNotificationOption)
    val timeNotificationOptionFlow = _timeNotificationOptionFlow.asStateFlow()


    suspend fun setTimeNotification(option: Int) {

        when(option){

            0 -> {
                repository.put("timeNotificationOption", option, encrypted = false)
                _timeNotificationOptionFlow.value = option
            }
            1 -> {
                repository.put("timeNotificationOption", option, encrypted = false)
                _timeNotificationOptionFlow.value = option
            }
            2 -> {
                repository.put("timeNotificationOption", option, encrypted = false)
                _timeNotificationOptionFlow.value = option
            }
        }
    }

    fun getTimeNotificationInMiliseconds(): Long {
        val twoHours = 2 * 60 * 60 * 1000L
        val oneHour = 1 * 60 * 60 * 1000L
        val halfHour = 30 * 60 * 1000L

        return when(timeNotificationOption){
            0 -> twoHours
            1 -> oneHour
            2 -> halfHour
            else -> twoHours
        }
    }

    suspend fun getTimeNotificationInString(): String {

        return when(timeNotificationOption){
            0 -> getString(Res.string._2_hour)
            1 -> getString(Res.string._1_hour)
            2 -> getString(Res.string._30_minutes)
            else -> getString(Res.string._2_hour)
        }

    }
}

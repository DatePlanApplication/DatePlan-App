package mayckgomes.com.dateplan.domain.repository

import eu.anifantakis.lib.ksafe.KSafe
import eu.anifantakis.lib.ksafe.invoke
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow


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

    fun getTimeNotificationInString(): String {

        return when(timeNotificationOption){
            0 -> "Duas horas"
            1 -> "Uma hora"
            2 -> "Meia hora"
            else -> "Duas horas"
        }

    }
}

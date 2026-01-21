package mayckgomes.com.dateplan.presentation.settings.notifications

import androidx.lifecycle.ViewModel
import mayckgomes.com.dateplan.domain.repository.UserTimeNotification
import mayckgomes.com.dateplan.domain.useCases.compromissos.GetCompromissos
import mayckgomes.com.dateplan.domain.useCases.notifications.NotificationsManager

class NotificationsViewmodel(
    private val notificationsRepository: UserTimeNotification,
    private val notificationsManager: NotificationsManager,
    private val datesRepository: GetCompromissos

): ViewModel() {

    val actualTime = notificationsRepository.timeNotificationOptionFlow

    fun setTime(option: Int){

        notificationsRepository.setTimeNotification(option)

        val list = datesRepository.getCompromissosOffline()

        if (list.isNotEmpty()){

            notificationsManager.scheduleNotification(list)

        }

    }

}
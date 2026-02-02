package mayckgomes.com.dateplan.presentation.settings.notifications

import androidx.lifecycle.ViewModel
import mayckgomes.com.dateplan.domain.repository.UserTimeNotificationRepository
import mayckgomes.com.dateplan.domain.useCases.dates.GetDates
import mayckgomes.com.dateplan.domain.useCases.notifications.NotificationsManager

class NotificationsViewmodel(
    private val notificationsRepository: UserTimeNotificationRepository,
    private val notificationsManager: NotificationsManager,
    private val getDates: GetDates

): ViewModel() {

    val actualTime = notificationsRepository.timeNotificationOptionFlow

    fun setTime(option: Int){

        notificationsRepository.setTimeNotification(option)

        val list = getDates.getDatesOffline()

        notificationsManager.scheduleNotifications(list)

        //syncScreens.updateHome()

    }

}
package mayckgomes.com.dateplan.presentation.screens.main.profile.settings.notifications

import androidx.lifecycle.ViewModel
import mayckgomes.com.dateplan.domain.repository.UserTimeNotificationRepository
import mayckgomes.com.dateplan.domain.useCases.dates.GetDates
import mayckgomes.com.dateplan.domain.useCases.notifications.NotificationsManager

class NotificationsViewmodel(
    private val notificationsRepository: UserTimeNotificationRepository,
    private val datesRepository: GetDates,
    private val notificationsManager: NotificationsManager

) : ViewModel() {

    val actualTime = notificationsRepository.timeNotificationOptionFlow

    fun setTime(option: Int) {

        notificationsRepository.setTimeNotification(option)

        val dates = datesRepository.getDatesOffline()

        notificationsManager.scheduleNotifications(dates)

    }

}
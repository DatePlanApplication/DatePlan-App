package mayckgomes.com.dateplan.presentation.settings.notifications

import androidx.lifecycle.ViewModel
import mayckgomes.com.dateplan.domain.repository.UserTimeNotification

class NotificationsViewmodel(
    private val notificationsRepository: UserTimeNotification
): ViewModel() {

    val actualTime = notificationsRepository.timeNotificationOptionFlow

    fun setTime(option: Int){

        notificationsRepository.setTimeNotification(option)

    }

}
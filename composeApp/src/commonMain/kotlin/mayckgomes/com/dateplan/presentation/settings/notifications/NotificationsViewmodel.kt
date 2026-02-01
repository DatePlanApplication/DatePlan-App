package mayckgomes.com.dateplan.presentation.settings.notifications

import androidx.lifecycle.ViewModel
import mayckgomes.com.dateplan.domain.repository.UserTimeNotificationRepository
import mayckgomes.com.dateplan.domain.useCases.screens.SyncScreens

class NotificationsViewmodel(
    private val notificationsRepository: UserTimeNotificationRepository,
    private val syncScreens: SyncScreens

): ViewModel() {

    val actualTime = notificationsRepository.timeNotificationOptionFlow

    fun setTime(option: Int){

        notificationsRepository.setTimeNotification(option)

        syncScreens.updateHome()

    }

}
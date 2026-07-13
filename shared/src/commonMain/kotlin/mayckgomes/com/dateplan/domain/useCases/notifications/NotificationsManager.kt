package mayckgomes.com.dateplan.domain.useCases.notifications

import mayckgomes.com.dateplan.domain.models.date.DateResponse
import mayckgomes.com.dateplan.domain.useCases.dates.ScheduleDatesInterface

class NotificationsManager(
    private val notificationsInterface: ScheduleDatesInterface
) {

    fun scheduleNotifications(dateList: List<DateResponse>) {

        notificationsInterface.setDateAlarm(dateList)

    }

    fun clearNotifications(){
        notificationsInterface.deleteAllDateAlarm()
    }

}
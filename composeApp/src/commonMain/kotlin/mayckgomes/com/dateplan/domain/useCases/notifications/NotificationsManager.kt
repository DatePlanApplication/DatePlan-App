package mayckgomes.com.dateplan.domain.useCases.notifications

import mayckgomes.com.dateplan.domain.models.date.CompromissoResponse
import mayckgomes.com.dateplan.domain.useCases.compromissos.ScheduleCompromissosInterface

class NotificationsManager(
    val notificationsInterface: ScheduleCompromissosInterface
) {

    fun scheduleNotification(dateList: List<CompromissoResponse>){

        notificationsInterface.deleteAllCompromissoAlarm()

        notificationsInterface.setCompromissoAlarm(dateList)

    }

}
package mayckgomes.com.dateplan.domain.useCases.dates

class DeleteAlarmDate(
    private val alarmManager: ScheduleDatesInterface
) {

    fun delete(
        id: Long,
        titulo: String
    ) {

        alarmManager.deleteSingleDateAlarm(
            idDate = id,
            titulo = titulo
        )

    }

}
package mayckgomes.com.dateplan.domain.useCases.dates

class DeleteAlarmDate(
    private val alarmManager: ScheduleDatesInterface
){

    fun delete(
        id: Int,
        titulo: String
    ){

        alarmManager.deleteSingleCompromissoAlarm(
            id = id,
            titulo = titulo
        )

    }

}
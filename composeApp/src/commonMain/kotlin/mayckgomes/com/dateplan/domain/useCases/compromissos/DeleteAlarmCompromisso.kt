package mayckgomes.com.dateplan.domain.useCases.compromissos

class DeleteAlarmCompromisso(
    private val alarmManager: ScheduleCompromissosInterface
){

    fun delete(
        id: Int,
        titulo: String
    ){

        alarmManager.deleteCompromissoAlarm(
            id = id,
            titulo = titulo
        )

    }

}
package mayckgomes.com.dateplan.domain.useCases.compromissos

import mayckgomes.com.dateplan.domain.models.compromisso.CompromissoResponse

interface ScheduleCompromissosInterface {

    fun setCompromissoAlarm(compromissos: List<CompromissoResponse>)

    fun setSingleCompromissoAlarm(compromisso: CompromissoResponse)

    fun deleteSingleCompromissoAlarm(id: Int, titulo: String)

    fun deleteAllCompromissoAlarm()
}
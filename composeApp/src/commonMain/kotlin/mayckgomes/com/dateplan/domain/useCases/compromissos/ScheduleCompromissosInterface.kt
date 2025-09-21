package mayckgomes.com.dateplan.domain.useCases.compromissos

import mayckgomes.com.dateplan.domain.models.compromisso.CompromissoResponse

interface ScheduleCompromissosInterface {

    fun setCompromissoAlarm(compromissos: List<CompromissoResponse>)

    fun deleteCompromissoAlarm(id: Int, titulo: String)

    fun setSingleCompromissoAlarm(compromisso: CompromissoResponse)

}
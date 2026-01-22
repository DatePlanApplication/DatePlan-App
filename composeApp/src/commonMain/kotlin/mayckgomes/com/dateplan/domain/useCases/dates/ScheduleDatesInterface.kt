package mayckgomes.com.dateplan.domain.useCases.dates

import mayckgomes.com.dateplan.domain.models.date.CompromissoResponse

interface ScheduleDatesInterface {

    fun setCompromissoAlarm(compromissos: List<CompromissoResponse>)

    fun setSingleCompromissoAlarm(compromisso: CompromissoResponse)

    fun deleteSingleCompromissoAlarm(id: Int, titulo: String)

    fun deleteAllCompromissoAlarm()
}
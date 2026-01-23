package mayckgomes.com.dateplan.domain.useCases.dates

import mayckgomes.com.dateplan.domain.models.date.CompromissoResponse

interface ScheduleDatesInterface {

    fun setDateAlarm(compromissos: List<CompromissoResponse>)

    fun setSingleDateAlarm(compromisso: CompromissoResponse)

    fun deleteSingleDateAlarm(id: Int, titulo: String)

    fun deleteAllDateAlarm()
}
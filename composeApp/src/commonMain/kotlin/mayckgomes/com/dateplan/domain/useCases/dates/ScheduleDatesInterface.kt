package mayckgomes.com.dateplan.domain.useCases.dates

import mayckgomes.com.dateplan.domain.models.date.CompromissoResponse

interface ScheduleDatesInterface {

    fun setDateAlarm(compromissos: List<CompromissoResponse>)

    suspend fun setSingleDateAlarm(compromisso: CompromissoResponse)

    fun deleteSingleDateAlarm(idDate: Int, titulo: String)

    fun deleteSingleAlarm(idAlarm: Int, titulo: String)

    fun deleteAllDateAlarm()
}
package mayckgomes.com.dateplan.domain.useCases.dates

import mayckgomes.com.dateplan.domain.models.date.DateResponse

interface ScheduleDatesInterface {

    fun setDateAlarm(compromissos: List<DateResponse>)

    suspend fun setSingleDateAlarm(compromisso: DateResponse)

    fun deleteSingleDateAlarm(idDate: Long, titulo: String)

    fun deleteSingleAlarm(idAlarm: Int, titulo: String)

    fun deleteAllDateAlarm()
}
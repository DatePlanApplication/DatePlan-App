package mayckgomes.com.dateplan.domain.useCases.dates

import mayckgomes.com.dateplan.domain.models.date.DateResponse

/**
 * Implementação mínima: o ScheduleDatesInterface precisa existir no Koin (DeleteDate,
 * DeleteRelationship, NotificationsManager...), senão o app quebra ao resolvê-lo.
 * Lembretes locais no iOS (UNUserNotificationCenter) ainda não foram implementados.
 */
class ScheduleDatesIOS : ScheduleDatesInterface {

    override fun setDateAlarm(compromissos: List<DateResponse>) {}

    override suspend fun setSingleDateAlarm(compromisso: DateResponse) {}

    override fun deleteSingleDateAlarm(idDate: Long, titulo: String) {}

    override fun deleteSingleAlarm(idAlarm: Int, titulo: String) {}

    override fun deleteAllDateAlarm() {}
}

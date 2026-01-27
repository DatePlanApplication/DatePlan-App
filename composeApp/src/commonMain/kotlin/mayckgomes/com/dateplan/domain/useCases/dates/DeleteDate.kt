package mayckgomes.com.dateplan.domain.useCases.dates

import mayckgomes.com.dateplan.data.api.dates.ApiDeleteDate
import mayckgomes.com.dateplan.data.api.dates.resultsTypes.DateApiResults
import mayckgomes.com.dateplan.data.api.dates.resultsTypes.DateResults
import mayckgomes.com.dateplan.domain.models.date.compromissoDeleteRequest

class DeleteDate(
    private val api: ApiDeleteDate,
    private val alarmManager: ScheduleDatesInterface
) {

    suspend fun deleteDate(
        idCompromisso: Int,
        tituloCompromisso: String,
        token: String,
        idRelationship: Int,
        userId: Int

    ): DateResults<Unit> {


        val result = api.deleteDate(compromissoDeleteRequest(
            id = idCompromisso,
            token = token,
            idRelacionamento = idRelationship,
            idAutor = userId
        ))

        if (result is DateApiResults.Success){

            alarmManager.deleteSingleDateAlarm(idCompromisso,tituloCompromisso)

        }

        return when(result){

            is DateApiResults.Success -> {

                DateResults.Success(result.data)

            }

            else -> {

                DateResults.Offline

            }

        }

    }

}
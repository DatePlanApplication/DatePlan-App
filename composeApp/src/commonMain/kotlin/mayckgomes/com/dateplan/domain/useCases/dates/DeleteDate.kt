package mayckgomes.com.dateplan.domain.useCases.dates

import mayckgomes.com.dateplan.data.api.dates.ApiDeleteDate
import mayckgomes.com.dateplan.data.api.dates.resultsTypes.DateApiResults
import mayckgomes.com.dateplan.data.api.dates.resultsTypes.DateResults
import mayckgomes.com.dateplan.domain.models.date.compromissoDeleteRequest
import mayckgomes.com.dateplan.domain.models.user.UserSession
import mayckgomes.com.dateplan.user.SessionManager

class DeleteDate(
    private val api: ApiDeleteDate,
    private val userUseCase: SessionManager,
    private val alarmManager: ScheduleDatesInterface
) {

    suspend fun deleteCompromisso(idCompromisso: Int, tituloCompromisso: String): DateResults<Unit> {

        val userInfo = userUseCase.actualUser.value as UserSession.Authenticated

        val result = api.deleteDate(compromissoDeleteRequest(
            id = idCompromisso,
            token = userInfo.user.token,
            idRelacionamento = userInfo.user.idRelacionamento!!,
            idAutor = userInfo.user.id
        ))

        if (result is DateApiResults.Success){

            alarmManager.deleteSingleCompromissoAlarm(idCompromisso,tituloCompromisso)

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
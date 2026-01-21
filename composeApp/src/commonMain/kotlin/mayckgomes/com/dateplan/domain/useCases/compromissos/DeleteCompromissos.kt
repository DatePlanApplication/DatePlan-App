package mayckgomes.com.dateplan.domain.useCases.compromissos

import mayckgomes.com.dateplan.data.api.compromisso.ApiCompromissos
import mayckgomes.com.dateplan.data.api.compromisso.DateApiResults
import mayckgomes.com.dateplan.data.api.compromisso.DateResults
import mayckgomes.com.dateplan.domain.models.date.compromissoDeleteRequest
import mayckgomes.com.dateplan.domain.models.user.UserSession
import mayckgomes.com.dateplan.user.SessionManager

class DeleteCompromissos(
    private val api: ApiCompromissos,
    private val userUseCase: SessionManager,
    private val alarmManager: ScheduleCompromissosInterface
) {

    suspend fun deleteCompromisso(idCompromisso: Int, tituloCompromisso: String): DateResults<Unit> {

        val userInfo = userUseCase.actualUser.value as UserSession.Authenticated

        val result = api.deleteCompromisso(compromissoDeleteRequest(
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
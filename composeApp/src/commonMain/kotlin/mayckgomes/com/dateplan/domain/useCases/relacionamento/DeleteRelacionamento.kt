package mayckgomes.com.dateplan.domain.useCases.relacionamento

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.data.api.relacionamento.ApiRelacionamento
import mayckgomes.com.dateplan.data.api.relacionamento.RelationshipApiResult
import mayckgomes.com.dateplan.domain.models.user.UserSession
import mayckgomes.com.dateplan.domain.useCases.compromissos.ScheduleCompromissosInterface
import mayckgomes.com.dateplan.user.SessionManager

class DeleteRelacionamento(
    private val user: SessionManager,
    private val api: ApiRelacionamento,
    private val alarmManager: ScheduleCompromissosInterface
) {

    suspend fun deleteRelacionamento(){

        val user = user.actualUser.value as UserSession.Authenticated

        val request = api.deleteRelacionamento(
            idRelacionamento = user.user.idRelacionamento!!,
            token = user.user.token
        )

        if (request == RelationshipApiResult.Success(Unit)){

            CoroutineScope(Dispatchers.Main).launch {
                alarmManager.deleteAllCompromissoAlarm()
            }

        }

    }

}
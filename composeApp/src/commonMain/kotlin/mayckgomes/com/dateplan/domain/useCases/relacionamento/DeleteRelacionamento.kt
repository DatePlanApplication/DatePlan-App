package mayckgomes.com.dateplan.domain.useCases.relacionamento

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.data.api.relacionamento.ApiRelacionamento
import mayckgomes.com.dateplan.data.api.relacionamento.isSucess
import mayckgomes.com.dateplan.domain.useCases.compromissos.ScheduleCompromissosInterface
import mayckgomes.com.dateplan.user.UserClass

class DeleteRelacionamento(
    private val user: UserClass,
    private val api: ApiRelacionamento,
    private val alarmManager: ScheduleCompromissosInterface
) {

    val result = api.result

    suspend fun deleteRelacionamento(){

        api.deleteRelacionamento(
            idRelacionamento = user.actualUser.value.idRelacionamento!!,
            token = user.actualUser.value.token!!
        )

        if (result.value.isSucess()){
            CoroutineScope(Dispatchers.Main).launch {
                alarmManager.deleteAllCompromissoAlarm()
            }
        }

    }

}
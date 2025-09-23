package mayckgomes.com.dateplan.domain.useCases.compromissos

import mayckgomes.com.dateplan.data.api.compromisso.ApiCompromissos
import mayckgomes.com.dateplan.domain.models.compromisso.compromissoDeleteRequest
import mayckgomes.com.dateplan.domain.models.compromisso.isSucess
import mayckgomes.com.dateplan.user.UserClass

class DeleteCompromissos(
    private val api: ApiCompromissos,
    private val userUseCase: UserClass,
    private val alarmManager: ScheduleCompromissosInterface
) {

    val result = api.resultado

    suspend fun deleteCompromisso(idCompromisso: Int, tituloCompromisso: String){

        api.deleteCompromisso(compromissoDeleteRequest(
            id = idCompromisso,
            token = userUseCase.actualUser.value.token!!,
            idRelacionamento = userUseCase.actualUser.value.idRelacionamento!!,
            idAutor = userUseCase.actualUser.value.id!!
        ))

        if (result.value.isSucess()){

            alarmManager.deleteSingleCompromissoAlarm(idCompromisso,tituloCompromisso)

        }

    }

}
package mayckgomes.com.dateplan.domain.useCases.relacionamento

import mayckgomes.com.dateplan.data.api.relacionamento.ApiRelacionamento
import mayckgomes.com.dateplan.user.UserClass

class DeleteRelacionamento(
    private val user: UserClass,
    private val api: ApiRelacionamento
) {

    suspend fun deleteRelacionamento(){

        api.deleteRelacionamento(
            idRelacionamento = user.actualUser.value.idRelacionamento!!,
            token = user.actualUser.value.token!!
        )

    }

}
package mayckgomes.com.dateplan.domain.useCases.relacionamento

import mayckgomes.com.dateplan.data.api.relacionamento.ApiRelacionamento
import mayckgomes.com.dateplan.domain.models.relacionamento.RelacionamentoResponse
import mayckgomes.com.dateplan.user.UserClass

class GetRelacionamento(
    private val userClass: UserClass,
    private val apiRelacionamento: ApiRelacionamento
) {

    suspend fun getRelacionamento(): RelacionamentoResponse {
        return apiRelacionamento.getRelacionamento(
            idRelacionamento = userClass.actualUser.value.idRelacionamento!!,
            token = userClass.actualUser.value.token!!
        )

    }

}
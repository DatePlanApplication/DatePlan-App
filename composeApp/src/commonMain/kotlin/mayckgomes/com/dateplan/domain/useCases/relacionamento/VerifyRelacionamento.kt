package mayckgomes.com.dateplan.domain.useCases.relacionamento

import DatePlan.Relacionamento
import mayckgomes.com.dateplan.data.api.relacionamento.ApiRelacionamento
import mayckgomes.com.dateplan.data.api.relacionamento.isSucess
import mayckgomes.com.dateplan.data.repository.sqldelight.RelacionamentoDataBase

class VerifyRelacionamento(
    private val api: ApiRelacionamento,
    private val repository: RelacionamentoDataBase
) {

    val requestResult = api.result

    suspend fun verifyRelacionamento(idUser: Int, token: String): Int? {

        val resultado = api.verifyRelacionamento(idUser,token)

        val requestResult = api.result

        if (requestResult.value.isSucess()){

            if (resultado == "null") {
                return null

            } else {

                return resultado.toInt()

            }
        } else {

            return null

        }

    }

}
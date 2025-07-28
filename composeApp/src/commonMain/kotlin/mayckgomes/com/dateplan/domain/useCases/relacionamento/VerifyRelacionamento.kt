package mayckgomes.com.dateplan.domain.useCases.relacionamento

import mayckgomes.com.dateplan.data.api.relacionamento.ApiRelacionamento

class VerifyRelacionamento(
    private val api: ApiRelacionamento
) {

    suspend fun verifyRelacionamento(idUser: Int, token: String): Int? {

        val resultado = api.verifyRelacionamento(idUser,token)

        return if (resultado == "null"){
            null

        } else {
            resultado.toInt()

        }

    }

}
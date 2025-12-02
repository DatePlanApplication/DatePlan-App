package mayckgomes.com.dateplan.domain.useCases.relacionamento

import mayckgomes.com.dateplan.data.api.relacionamento.ApiRelacionamento
import mayckgomes.com.dateplan.data.api.relacionamento.RelationshipApiResult.Success
import mayckgomes.com.dateplan.data.api.relacionamento.RelationshipResult

class VerifyRelacionamento(
    private val api: ApiRelacionamento
) {

    suspend fun verifyRelacionamento(idUser: Int, token: String): RelationshipResult<Int> {

        val request = api.verifyRelacionamento(idUser, token)

        return when(request){

            is Success -> {

                if (request.data == "null"){

                    RelationshipResult.DontHave

                } else {

                    RelationshipResult.Have(request.data.toInt())

                }

            }

            else -> RelationshipResult.Offline

        }

    }

}
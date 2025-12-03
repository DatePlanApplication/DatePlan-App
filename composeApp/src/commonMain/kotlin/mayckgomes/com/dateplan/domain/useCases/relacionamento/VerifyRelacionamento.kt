package mayckgomes.com.dateplan.domain.useCases.relacionamento

import mayckgomes.com.dateplan.data.api.relacionamento.ApiRelacionamento
import mayckgomes.com.dateplan.data.api.relacionamento.RelationshipApiResult.Success
import mayckgomes.com.dateplan.data.api.relacionamento.RelationshipResult
import mayckgomes.com.dateplan.user.UserRelacionamento

class VerifyRelacionamento(
    private val api: ApiRelacionamento,
    private val userClass: UserRelacionamento
) {

    suspend fun verifyRelacionamento(idUser: Int, token: String): RelationshipResult<Int> {

        val request = api.verifyRelacionamento(idUser, token)

        return when(request){

            is Success -> {

                if (request.data == "null"){

                    RelationshipResult.DontHave

                } else {

                    userClass.changeRelacionamentoState(request.data.toInt())

                    RelationshipResult.Have(request.data.toInt())

                }

            }

            else -> RelationshipResult.Offline

        }

    }

}
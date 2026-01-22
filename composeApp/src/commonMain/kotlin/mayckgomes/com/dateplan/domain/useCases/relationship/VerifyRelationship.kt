package mayckgomes.com.dateplan.domain.useCases.relationship

import mayckgomes.com.dateplan.data.api.relationship.ApiVerifyRelationship
import mayckgomes.com.dateplan.data.api.relationship.resultsTypes.RelationshipApiResult.Success
import mayckgomes.com.dateplan.data.api.relationship.resultsTypes.RelationshipResult
import mayckgomes.com.dateplan.user.UserRelacionamento

class VerifyRelationship(
    private val api: ApiVerifyRelationship,
    private val userClass: UserRelacionamento
) {

    suspend fun verifyRelacionamento(idUser: Int, token: String): RelationshipResult<Int> {

        val request = api.verifyRelationship(idUser, token)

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
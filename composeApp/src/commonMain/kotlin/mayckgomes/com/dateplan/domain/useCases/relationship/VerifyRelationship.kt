package mayckgomes.com.dateplan.domain.useCases.relationship

import mayckgomes.com.dateplan.data.api.relationship.ApiVerifyRelationship
import mayckgomes.com.dateplan.data.api.relationship.resultsTypes.RelationshipApiResult.Success
import mayckgomes.com.dateplan.data.api.relationship.resultsTypes.RelationshipResult
import mayckgomes.com.dateplan.user.SessionManager

class VerifyRelationship(
    private val api: ApiVerifyRelationship,
    private val userClass: SessionManager
) {

    suspend fun verifyRelacionamento(): RelationshipResult<Long> {

        val request = api.verifyRelationship()

        return when(request){

            is Success -> {

                if (request.data.relationshipId == "null"){

                    RelationshipResult.DontHave

                } else {

                    userClass.changeRelationshipState(request.data.relationshipId.toLong())

                    RelationshipResult.Have(request.data.relationshipId.toLong())

                }

            }

            else -> RelationshipResult.Offline

        }

    }

}
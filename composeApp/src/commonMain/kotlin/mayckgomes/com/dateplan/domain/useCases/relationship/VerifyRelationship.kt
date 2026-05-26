package mayckgomes.com.dateplan.domain.useCases.relationship

import mayckgomes.com.dateplan.core.session.SessionManager
import mayckgomes.com.dateplan.data.remote.api.relationship.ApiVerifyRelationship
import mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipApiResult
import mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipResult

class VerifyRelationship(
    private val api: ApiVerifyRelationship,
    private val userClass: SessionManager
) {

    suspend fun verifyRelacionamento(): RelationshipResult<Long> {

        return when (val request = api.verifyRelationship()) {

            is RelationshipApiResult.Success -> {

                if (request.data.relationshipId == "null") {

                    RelationshipResult.DontHave

                } else {

                    userClass.changeRelationshipState(request.data.relationshipId.toLong())

                    RelationshipResult.Have(
                        request.data.relationshipId.toLong()
                    )

                }

            }

            else -> RelationshipResult.Offline

        }

    }

}
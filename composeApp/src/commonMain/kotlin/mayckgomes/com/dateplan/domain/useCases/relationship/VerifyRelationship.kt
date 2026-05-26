package mayckgomes.com.dateplan.domain.useCases.relationship

import mayckgomes.com.dateplan.core.session.SessionManager
import mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipApiResult.Success

class VerifyRelationship(
    private val api: mayckgomes.com.dateplan.data.remote.api.relationship.ApiVerifyRelationship,
    private val userClass: SessionManager
) {

    suspend fun verifyRelacionamento(): mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipResult<Long> {

        val request = api.verifyRelationship()

        return when(request){

            is Success -> {

                if (request.data.relationshipId == "null"){

                    _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipResult.DontHave

                } else {

                    userClass.changeRelationshipState(request.data.relationshipId.toLong())

                    _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipResult.Have(request.data.relationshipId.toLong())

                }

            }

            else -> _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipResult.Offline

        }

    }

}
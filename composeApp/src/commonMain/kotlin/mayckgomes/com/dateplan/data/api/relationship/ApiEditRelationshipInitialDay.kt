package mayckgomes.com.dateplan.data.api.relationship

import io.ktor.client.request.patch
import io.ktor.client.request.setBody
import mayckgomes.com.dateplan.data.api.Api
import mayckgomes.com.dateplan.data.api.relationship.resultsTypes.RelationshipApiResult
import mayckgomes.com.dateplan.domain.models.relationship.RelationshipEditInitialDay

class ApiEditRelationshipInitialDay: Api() {

    suspend fun editRelationshipInitialDay(initialDay: RelationshipEditInitialDay): RelationshipApiResult<Unit> {

        try{

            authClient.patch("/relationship/initialDay") {
                setBody(initialDay)

            }

            return RelationshipApiResult.Success(Unit)

        } catch (_: Exception){

            return RelationshipApiResult.Offline

        }

    }
}
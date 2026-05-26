package mayckgomes.com.dateplan.data.remote.api.relationship

import io.ktor.client.request.patch
import io.ktor.client.request.setBody
import mayckgomes.com.dateplan.domain.models.relationship.RelationshipEditInitialDay

class ApiEditRelationshipInitialDay : mayckgomes.com.dateplan.data.remote.api.Api() {

    suspend fun editRelationshipInitialDay(initialDay: RelationshipEditInitialDay): mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipApiResult<Unit> {

        try {

            authClient.patch("/relationship/initialDay") {
                setBody(initialDay)

            }

            return mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipApiResult.Success(
                Unit
            )

        } catch (_: Exception) {

            return mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipApiResult.Offline

        }

    }
}
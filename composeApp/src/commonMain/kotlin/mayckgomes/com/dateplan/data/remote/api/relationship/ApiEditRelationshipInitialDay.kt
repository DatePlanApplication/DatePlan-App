package mayckgomes.com.dateplan.data.remote.api.relationship

import io.ktor.client.request.patch
import io.ktor.client.request.setBody
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.domain.models.relationship.RelationshipEditInitialDay

class ApiEditRelationshipInitialDay : Api() {

    suspend fun editRelationshipInitialDay(initialDay: RelationshipEditInitialDay): ApiResult<Unit> {

        return safeRequest {

            authClient.patch("/relationship/initialDay") {
                setBody(initialDay)
            }
        }
    }
}
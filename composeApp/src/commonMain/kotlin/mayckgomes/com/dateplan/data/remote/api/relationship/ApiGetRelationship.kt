package mayckgomes.com.dateplan.data.remote.api.relationship

import io.ktor.client.call.body
import io.ktor.client.request.get
import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.domain.models.relationship.RelationshipResponse

class ApiGetRelationship : mayckgomes.com.dateplan.data.remote.api.Api() {

    suspend fun getRelationship(): ApiResult<RelationshipResponse> {

        return safeRequest {
            authClient.get("/relationship/").body<RelationshipResponse>()
        }

    }

}
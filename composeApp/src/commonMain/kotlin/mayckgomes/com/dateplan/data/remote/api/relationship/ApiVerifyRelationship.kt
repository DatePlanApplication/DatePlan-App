package mayckgomes.com.dateplan.data.remote.api.relationship

import io.ktor.client.call.body
import io.ktor.client.request.get
import mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipApiResult
import mayckgomes.com.dateplan.domain.models.relationship.VerifyRelationshipResponse

class ApiVerifyRelationship : mayckgomes.com.dateplan.data.remote.api.Api() {

    suspend fun verifyRelationship(): RelationshipApiResult<VerifyRelationshipResponse> {

        try {

            val request = authClient.get("/users/relationship")

            return RelationshipApiResult.Success(request.body<VerifyRelationshipResponse>())


        } catch (_: Exception) {

            return RelationshipApiResult.Offline

        }

    }

}
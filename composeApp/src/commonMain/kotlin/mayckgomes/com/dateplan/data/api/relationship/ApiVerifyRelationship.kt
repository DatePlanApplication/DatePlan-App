package mayckgomes.com.dateplan.data.api.relationship

import io.ktor.client.call.body
import io.ktor.client.request.get
import mayckgomes.com.dateplan.data.api.Api
import mayckgomes.com.dateplan.data.api.relationship.resultsTypes.RelationshipApiResult
import mayckgomes.com.dateplan.domain.models.relationship.VerifyRelationshipResponse

class ApiVerifyRelationship: Api() {

    suspend fun verifyRelationship(): RelationshipApiResult<VerifyRelationshipResponse> {

        try{

            val request = authClient.get("/users/relationship")

            return RelationshipApiResult.Success(request.body<VerifyRelationshipResponse>())


        } catch (_: Exception){

            return RelationshipApiResult.Offline

        }

    }

}
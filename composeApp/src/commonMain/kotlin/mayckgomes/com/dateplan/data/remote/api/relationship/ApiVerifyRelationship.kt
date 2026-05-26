package mayckgomes.com.dateplan.data.remote.api.relationship

import io.ktor.client.call.body
import io.ktor.client.request.get
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipApiResult
import mayckgomes.com.dateplan.domain.models.relationship.VerifyRelationshipResponse

class ApiVerifyRelationship: mayckgomes.com.dateplan.data.remote.api.Api() {

    suspend fun verifyRelationship(): mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipApiResult<VerifyRelationshipResponse> {

        try{

            val request = _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.Api.authClient.get("/users/relationship")

            return _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipApiResult.Success(request.body<VerifyRelationshipResponse>())


        } catch (_: Exception){

            return _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipApiResult.Offline

        }

    }

}
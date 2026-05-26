package mayckgomes.com.dateplan.data.api.relationship

import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.http.HttpStatusCode
import mayckgomes.com.dateplan.data.api.Api
import mayckgomes.com.dateplan.data.api.relationship.resultsTypes.RelationshipApiResult
import mayckgomes.com.dateplan.domain.models.relationship.RelationshipResponse

class ApiGetRelationship: Api() {

    suspend fun getRelationship(): RelationshipApiResult<RelationshipResponse> {

        try {

            val request = authClient.get("/relationship/")

            return when{

                request.status == HttpStatusCode.OK -> {

                    RelationshipApiResult.Success(request.body<RelationshipResponse>())

                }

                request.status == HttpStatusCode.NotFound -> {

                    RelationshipApiResult.NotFound

                }

                else -> {

                    RelationshipApiResult.Error

                }
            }

        } catch (_: Exception){

            return RelationshipApiResult.Offline

        }

    }

}
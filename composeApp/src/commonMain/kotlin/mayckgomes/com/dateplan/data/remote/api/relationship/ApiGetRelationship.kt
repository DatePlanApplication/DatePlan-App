package mayckgomes.com.dateplan.data.remote.api.relationship

import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.http.HttpStatusCode
import mayckgomes.com.dateplan.domain.models.relationship.RelationshipResponse

class ApiGetRelationship : mayckgomes.com.dateplan.data.remote.api.Api() {

    suspend fun getRelationship(): mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipApiResult<RelationshipResponse> {

        try {

            val request = authClient.get("/relationship/")

            return when {

                request.status == HttpStatusCode.OK -> {

                    mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipApiResult.Success(
                        request.body<RelationshipResponse>()
                    )

                }

                request.status == HttpStatusCode.NotFound -> {

                    mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipApiResult.NotFound

                }

                else -> {

                    mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipApiResult.Error

                }
            }

        } catch (_: Exception) {

            return mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipApiResult.Offline

        }

    }

}
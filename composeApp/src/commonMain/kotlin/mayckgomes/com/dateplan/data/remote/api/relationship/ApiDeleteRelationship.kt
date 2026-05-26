package mayckgomes.com.dateplan.data.remote.api.relationship

import io.ktor.client.call.body
import io.ktor.client.request.delete
import io.ktor.http.HttpStatusCode
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipApiResult
import mayckgomes.com.dateplan.domain.models.relationship.DeleteRelationshipResponse

class ApiDeleteRelationship : Api() {

    suspend fun deleteRelationship(): RelationshipApiResult<Unit> {

        try {

            val request = authClient.delete("/relationship/")

            return when (request.status) {

                HttpStatusCode.OK -> {

                    val token = request.body<DeleteRelationshipResponse>().accessToken

                    loginRepository.setAccessToken(token)

                    RelationshipApiResult.Success(Unit)

                }

                else -> RelationshipApiResult.Offline

            }

        } catch (_: Exception) {

            return RelationshipApiResult.Offline

        }

    }

}
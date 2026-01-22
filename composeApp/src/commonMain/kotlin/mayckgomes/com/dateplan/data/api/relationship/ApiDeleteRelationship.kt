package mayckgomes.com.dateplan.data.api.relationship

import io.ktor.client.request.delete
import io.ktor.client.request.headers
import io.ktor.http.HttpHeaders
import mayckgomes.com.dateplan.data.api.Api
import mayckgomes.com.dateplan.data.api.relationship.resultsTypes.RelationshipApiResult

class ApiDeleteRelationship: Api() {

    suspend fun deleteRelationship(idRelationship: Int, token: String): RelationshipApiResult<Unit> {

        try {

            client.delete(url + "/relacionamento") {
                headers {

                    append(HttpHeaders.Authorization, "Bearer $token")

                }

                url {
                    parameters.append("id", idRelationship.toString())
                }

            }

            return RelationshipApiResult.Success(Unit)

        } catch (_: io.ktor.client.network.sockets.ConnectTimeoutException){

            return RelationshipApiResult.Offline

        }

    }

}
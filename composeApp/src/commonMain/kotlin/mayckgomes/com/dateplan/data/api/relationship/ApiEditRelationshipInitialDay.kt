package mayckgomes.com.dateplan.data.api.relationship

import io.ktor.client.request.headers
import io.ktor.client.request.patch
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.contentType
import mayckgomes.com.dateplan.data.api.Api
import mayckgomes.com.dateplan.data.api.relationship.resultsTypes.RelationshipApiResult
import mayckgomes.com.dateplan.domain.models.relationship.RelacionamentoEditInitialDay

class ApiEditRelationshipInitialDay: Api() {

    suspend fun editRelationshipInitialDay(token: String,relacionamentoEditInitialDay: RelacionamentoEditInitialDay): RelationshipApiResult<Unit> {

        try{

            client.patch(url + "/relacionamento") {
                headers {

                    append(HttpHeaders.Authorization, "Bearer $token")

                }
                contentType(ContentType.Application.Json)
                setBody(relacionamentoEditInitialDay)

            }

            return RelationshipApiResult.Success(Unit)

        } catch (_: Exception){

            return RelationshipApiResult.Offline

        }

    }
}
package mayckgomes.com.dateplan.data.api.relationship

import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.headers
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import mayckgomes.com.dateplan.data.api.Api
import mayckgomes.com.dateplan.data.api.relationship.resultsTypes.RelationshipApiResult
import mayckgomes.com.dateplan.domain.models.relationship.RelacionamentoResponse

class ApiGetRelationship: Api() {

    suspend fun getRelationship(idRelationship:Int, token:String): RelationshipApiResult<RelacionamentoResponse> {

        try {

            val request = client.get(url + "/relacionamento") {

                headers {

                    append(HttpHeaders.Authorization, "Bearer $token")

                }

                url {
                    parameters.append("idRelacionamento", idRelationship.toString())
                }

            }

            return when{

                request.status == HttpStatusCode.OK -> {

                    RelationshipApiResult.Success(request.body<RelacionamentoResponse>())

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
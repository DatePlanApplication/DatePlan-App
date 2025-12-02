package mayckgomes.com.dateplan.data.api.relacionamento

import io.ktor.client.call.body
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.headers
import io.ktor.client.request.patch
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.http.contentType
import mayckgomes.com.dateplan.data.api.Api
import mayckgomes.com.dateplan.domain.models.relationship.RelacionamentoEditInitialDay
import mayckgomes.com.dateplan.domain.models.relationship.RelacionamentoResponse

class ApiRelacionamento: Api() {

    suspend fun getRelacionamento(idRelacionamento:Int, token:String): RelationshipApiResult<RelacionamentoResponse> {

        try {

            val request = client.get(url + "/relacionamento") {

                headers {

                    append(HttpHeaders.Authorization, "Bearer $token")

                }

                url {
                    parameters.append("idRelacionamento", idRelacionamento.toString())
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

    suspend fun deleteRelacionamento(idRelacionamento: Int, token: String): RelationshipApiResult<Unit> {

        try {

            client.delete(url + "/relacionamento") {
                headers {

                    append(HttpHeaders.Authorization, "Bearer $token")

                }

                url {
                    parameters.append("id", idRelacionamento.toString())
                }

            }

            return RelationshipApiResult.Success(Unit)

        } catch (_: io.ktor.client.network.sockets.ConnectTimeoutException){

            return RelationshipApiResult.Offline

        }

    }

    suspend fun verifyRelacionamento(idUser: Int, token: String): RelationshipApiResult<String> {

        try{

            val request = client.get(url + "/userRelacionamento") {
                headers {

                    append(HttpHeaders.Authorization, "Bearer $token")

                }

                url {
                    parameters.append("idUser", idUser.toString())
                }

            }

            return RelationshipApiResult.Success(request.body<String>())


        } catch (_: Exception){

            return RelationshipApiResult.Offline

        }

    }

    suspend fun editInitialDayRelacionamento(token: String,relacionamentoEditInitialDay: RelacionamentoEditInitialDay): RelationshipApiResult<Unit> {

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
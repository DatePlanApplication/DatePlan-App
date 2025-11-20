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
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import mayckgomes.com.dateplan.data.api.Api
import mayckgomes.com.dateplan.domain.models.relationship.RelacionamentoEditInitialDay
import mayckgomes.com.dateplan.domain.models.relationship.RelacionamentoResponse

class ApiRelacionamento: Api() {

    private val _result = MutableStateFlow(RelacionamentoResult.None)
    val result = _result.asStateFlow()

    private fun resultadoNone(){ _result.value = RelacionamentoResult.None }
    private fun resultadoSucess(){ _result.value = RelacionamentoResult.Sucess }
    private fun resultadoOffline(){ _result.value = RelacionamentoResult.Offline }
    private fun resultadoFail(){ _result.value = RelacionamentoResult.Fail }


    suspend fun getRelacionamento(idRelacionamento:Int, token:String): RelacionamentoResponse? {

        resultadoNone()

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

                    resultadoSucess()

                    request.body<RelacionamentoResponse>()

                }

                request.status == HttpStatusCode.NotFound -> {

                    resultadoFail()

                    null

                }

                else -> {

                    resultadoFail()

                    null

                }
            }

        } catch (_: Exception){

            resultadoOffline()

            return null

        }

    }

    suspend fun deleteRelacionamento(idRelacionamento: Int, token: String){

        try {

            resultadoNone()

            client.delete(url + "/relacionamento") {
                headers {

                    append(HttpHeaders.Authorization, "Bearer $token")

                }

                url {
                    parameters.append("id", idRelacionamento.toString())
                }

            }

            resultadoSucess()

        } catch (_: io.ktor.client.network.sockets.ConnectTimeoutException){

            resultadoOffline()

        }

    }

    suspend fun verifyRelacionamento(idUser: Int, token: String): String {

        resultadoNone()

        try{

            val request = client.get(url + "/userRelacionamento") {
                headers {

                    append(HttpHeaders.Authorization, "Bearer $token")

                }

                url {
                    parameters.append("idUser", idUser.toString())
                }

            }

            resultadoSucess()

            return request.body<String>()


        } catch (_: Exception){

            resultadoOffline()

            return "null"

        }

    }

    suspend fun editInitialDayRelacionamento(token: String,relacionamentoEditInitialDay: RelacionamentoEditInitialDay){

        resultadoNone()

        try{

            client.patch(url + "/relacionamento") {
                headers {

                    append(HttpHeaders.Authorization, "Bearer $token")

                }
                contentType(ContentType.Application.Json)
                setBody(relacionamentoEditInitialDay)

            }

            resultadoSucess()


        } catch (_: Exception){

            resultadoOffline()

        }

    }
}
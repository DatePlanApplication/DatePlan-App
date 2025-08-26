package mayckgomes.com.dateplan.data.api.relacionamento

import io.ktor.client.call.body
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.headers
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import mayckgomes.com.dateplan.data.api.Api
import mayckgomes.com.dateplan.domain.models.compromisso.CompromissoResult
import mayckgomes.com.dateplan.domain.models.relacionamento.RelacionamentoResponse

class ApiRelacionamento: Api() {

    private val _result = MutableStateFlow(RelacionamentoResult.None)
    val result = _result.asStateFlow()

    private fun resultadoNone(){ _result.value = RelacionamentoResult.None }
    private fun resultadoSucess(){ _result.value = RelacionamentoResult.Sucess }
    private fun resultadoOffline(){ _result.value = RelacionamentoResult.Offline }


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

            }.body<RelacionamentoResponse>()

            resultadoSucess()

            return request

        } catch (e: io.ktor.client.network.sockets.ConnectTimeoutException){

            resultadoOffline()

            return null

        }

    }

    suspend fun deleteRelacionamento(idRelacionamento: Int, token: String){

        try {

            client.delete(url + "/relacionamento") {
                headers {

                    append(HttpHeaders.Authorization, "Bearer $token")

                }

                url {
                    parameters.append("id", idRelacionamento.toString())
                }

            }

            resultadoSucess()

        } catch (e: io.ktor.client.network.sockets.ConnectTimeoutException){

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

        } catch (e: io.ktor.client.network.sockets.ConnectTimeoutException){

            resultadoOffline()

            return "null"

        }

    }
}
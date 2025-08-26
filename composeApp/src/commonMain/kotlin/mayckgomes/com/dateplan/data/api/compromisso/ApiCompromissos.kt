package mayckgomes.com.dateplan.data.api.compromisso

import io.ktor.client.call.body
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.headers
import io.ktor.client.request.patch
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.http.contentType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import mayckgomes.com.dateplan.data.api.Api
import mayckgomes.com.dateplan.domain.models.compromisso.CompromissoEditRequest
import mayckgomes.com.dateplan.domain.models.compromisso.CompromissoResponse
import mayckgomes.com.dateplan.domain.models.compromisso.CompromissoResult
import mayckgomes.com.dateplan.domain.models.compromisso.comprimissosCreateRequest

class ApiCompromissos: Api() {

    private val _resultado = MutableStateFlow(CompromissoResult.None)
    val resultado = _resultado.asStateFlow()

    private fun resultadoNone(){ _resultado.value = CompromissoResult.None }
    private fun resultadoFail(){ _resultado.value = CompromissoResult.Fail }
    private fun resultadoSucess(){ _resultado.value = CompromissoResult.Sucess }
    private fun resultadoNotFound(){ _resultado.value = CompromissoResult.NotFound }
    private fun resultadoConflict(){ _resultado.value = CompromissoResult.Conflict }
    private fun resultadoOffline(){ _resultado.value = CompromissoResult.Offline }


    suspend fun getCompromissos(idRelacionamento: Int,token: String): List<CompromissoResponse> {

        resultadoNone()

        try {

            val request = client.get(url + "/compromissos") {

                headers {
                    append(HttpHeaders.Authorization, "Bearer $token")
                }

                url {
                    parameters.append("idRelacionamento", idRelacionamento.toString())
                }

            }


            return when {

                request.status == HttpStatusCode.OK -> {

                    resultadoSucess()

                    request.body<List<CompromissoResponse>>()
                }

                request.status == HttpStatusCode.NotFound -> {

                    resultadoNotFound()

                    emptyList()

                }


                else -> {

                    resultadoFail()

                    emptyList()
                }
            }


        } catch (e: io.ktor.client.network.sockets.ConnectTimeoutException){

            resultadoOffline()

            return emptyList()

        } catch (e: Exception){

            resultadoFail()

            return emptyList()
        }

    }



    suspend fun createCompromisso(compromissos: comprimissosCreateRequest): String? {

        try {
            resultadoNone()

            val request = client.post(url + "/compromissos") {
                contentType(ContentType.Application.Json)
                setBody(compromissos)

            }


            return when {

                request.status == HttpStatusCode.Created -> {

                    resultadoSucess()

                    request.body<String>()
                }

                request.status == HttpStatusCode.NotFound -> {

                    resultadoNotFound()

                    null

                }

                request.status == HttpStatusCode.Conflict -> {

                    resultadoConflict()

                    null

                }

                else -> {

                    resultadoFail()

                    null
                }
            }
        } catch (e: io.ktor.client.network.sockets.ConnectTimeoutException) {

            resultadoOffline()

            return null

        }
    }



    suspend fun editCompromisso(compromisso: CompromissoEditRequest) {

        try {
            resultadoNone()

            val request = client.patch(url + "/compromissos") {
                contentType(ContentType.Application.Json)
                setBody(compromisso)

            }


            when {

                request.status == HttpStatusCode.OK -> {

                    resultadoSucess()

                }

                request.status == HttpStatusCode.NotFound -> {

                    resultadoNotFound()

                }

                else -> {

                    resultadoFail()

                }
            }
        } catch (e: io.ktor.client.network.sockets.ConnectTimeoutException){

            resultadoOffline()

        }

    }



    suspend fun deleteCompromisso(idCompromisso: Int, token: String) {

        resultadoNone()

        try {

            val request = client.delete(url + "/compromissos") {
                headers {
                    append(HttpHeaders.Authorization, token)
                }
                url {
                    parameters.append("id", idCompromisso.toString())
                }
            }

            when{

                request.status == HttpStatusCode.OK -> {

                    resultadoSucess()

                }

                request.status == HttpStatusCode.Unauthorized -> {

                    resultadoFail()

                }

                request.status == HttpStatusCode.BadRequest -> {

                    resultadoFail()

                }

            }

        } catch (e: io.ktor.client.network.sockets.ConnectTimeoutException){

            resultadoOffline()

        }


    }
}
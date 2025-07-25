package mayckgomes.com.dateplan.data.api.compromisso

import io.ktor.client.call.body
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.headers
import io.ktor.client.request.patch
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.HttpResponse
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

    fun resultadoNone(){ _resultado.value = CompromissoResult.None }
    fun resultadoFail(){ _resultado.value = CompromissoResult.Fail }
    fun resultadoSucess(){ _resultado.value = CompromissoResult.Sucess }
    fun resultadoNotFound(){ _resultado.value = CompromissoResult.NotFound }
    fun resultadoConflict(){ _resultado.value = CompromissoResult.Conflict }


    suspend fun getCompromissos(idRelacionamento: Int,token: String): List<CompromissoResponse>? {

        resultadoNone()

        val request = client.get(url+"/compromissos"){

            headers {
                append(HttpHeaders.Authorization,"Bearer $token")
            }

            url {
                parameters.append("idRelacionamento",idRelacionamento.toString())
            }

        }


        return when{

            request.status == HttpStatusCode.OK -> {

                resultadoSucess()

                request.body<List<CompromissoResponse>>()
            }

            request.status == HttpStatusCode.NotFound -> {

                resultadoNotFound()

                null

            }


            else -> {

                resultadoFail()

                null
            }
        }

    }



    suspend fun createCompromisso(compromissos: comprimissosCreateRequest): String? {

        resultadoNone()

        val request = client.post(url+"/compromissos"){
            contentType(ContentType.Application.Json)
            setBody(compromissos)

        }


        return when{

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
    }



    suspend fun editCompromisso(compromisso: CompromissoEditRequest): String? {

        resultadoNone()

        val request = client.patch(url+"/compromissos"){
            contentType(ContentType.Application.Json)
            setBody(compromisso)

        }


        return when{

            request.status == HttpStatusCode.OK -> {

                resultadoSucess()

                request.body<String>()
            }

            request.status == HttpStatusCode.NotFound -> {

                resultadoNotFound()

                null

            }

            else -> {

                resultadoFail()

                null
            }
        }

    }



    suspend fun deleteCompromisso(idCompromisso: Int, token: String): HttpResponse {


        return client.delete(url+"/compromissos") {
            headers{
                append(HttpHeaders.Authorization, token)
            }
            url {
                parameters.append("id",idCompromisso.toString())
            }
        }


    }
}
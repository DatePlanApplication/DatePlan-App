package mayckgomes.com.dateplan.data.api.pedidos

import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.headers
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.http.contentType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import mayckgomes.com.dateplan.data.api.Api
import mayckgomes.com.dateplan.domain.models.pedidos.PedidoListResponse
import mayckgomes.com.dateplan.domain.models.pedidos.PedidoRequest
import mayckgomes.com.dateplan.domain.models.pedidos.PedidoRequestResult

class ApiPedidos: Api() {

    private val _resultado = MutableStateFlow(PedidoRequestResult.None)
    val resultado = _resultado.asStateFlow()

    fun resultNone(){ _resultado.value = PedidoRequestResult.None }
    fun resultFail(){ _resultado.value = PedidoRequestResult.Fail }
    fun resultSucess(){ _resultado.value = PedidoRequestResult.Sucess }
    fun resultConflict(){ _resultado.value = PedidoRequestResult.Conflict }
    fun resultOffline(){ _resultado.value = PedidoRequestResult.Offline }

    suspend fun enviarPedido(pedido: PedidoRequest): String? {

        resultNone()


        val request = client.post(url+"/pedidos") {
            setBody(pedido)
            contentType(ContentType.Application.Json)
        }

        return try {

            when {

                request.status == HttpStatusCode.Created -> {

                    resultSucess()

                    request.body<String>()

                }

                request.status == HttpStatusCode.Conflict -> {

                    resultConflict()

                    null

                }

                else -> {

                    resultFail()

                    null
                }
            }
        } catch (e: io.ktor.client.network.sockets.ConnectTimeoutException){

            resultOffline()

            null

        }
    }



    suspend fun aceitarPedido(id: Int, token: String): Int? {

        resultNone()

        try {
            val request = client.get(url + "/aceitarPedidos") {

                headers {
                    append(HttpHeaders.Authorization, token)
                }

                url {

                    parameters.append("idPedido", id.toString())

                }

            }

             return when {

                request.status == HttpStatusCode.Accepted -> {

                    resultSucess()

                    request.body<Int>()

                }

                request.status == HttpStatusCode.Conflict -> {

                    resultConflict()

                    null

                }

                else -> {

                    resultFail()

                    null

                }

            }

        } catch (e: io.ktor.client.network.sockets.ConnectTimeoutException){

            resultOffline()

            return null

        }
    }



    suspend fun negarPedido(id: Int, token: String){

        resultNone()

        try {

            val request = client.get(url + "/recusarPedidos") {

                headers {
                    append(HttpHeaders.Authorization, token)
                }

                url {

                    parameters.append("idPedido", id.toString())

                }

            }

            when {

                request.status == HttpStatusCode.OK -> {

                    resultSucess()

                }
            }

        } catch (e: io.ktor.client.network.sockets.ConnectTimeoutException){

            resultOffline()

        }

    }



    suspend fun pegarPedidos(publicId: String, token: String): List<PedidoListResponse>? {

        resultNone()

        try {
            val request = client.get(url + "/pedidos") {

                headers {

                    append(HttpHeaders.Authorization, "Bearer $token")

                }

                url {
                    parameters.append("idDestinatario", publicId)
                }


            }

            return when {

                request.status == HttpStatusCode.OK -> {

                    resultSucess()

                    request.body<List<PedidoListResponse>>()

                }

                else -> {

                    resultFail()

                    null

                }

            }

        } catch (e: io.ktor.client.network.sockets.ConnectTimeoutException) {

            resultOffline()

            return null

        }

    }
}
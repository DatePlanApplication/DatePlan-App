package mayckgomes.com.dateplan.data.api.pedidos

import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.HttpStatusCode
import io.ktor.http.contentType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import mayckgomes.com.dateplan.data.api.Api
import mayckgomes.com.dateplan.domain.models.pedidos.PedidoRequest
import mayckgomes.com.dateplan.domain.models.pedidos.PedidoRequestResult

class ApiPedidos: Api() {

    private val _resultado = MutableStateFlow(PedidoRequestResult.None)
    val resultado = _resultado.asStateFlow()

    fun resultNone(){ _resultado.value = PedidoRequestResult.None }
    fun resultFail(){ _resultado.value = PedidoRequestResult.Fail }
    fun resultSucess(){ _resultado.value = PedidoRequestResult.Sucess }
    fun resultConflict(){ _resultado.value = PedidoRequestResult.Conflict }

    suspend fun enviarPedido(pedido: PedidoRequest): String? {

        resultNone()


        val request = client.post(url+"/pedidos") {
            setBody(pedido)
            contentType(ContentType.Application.Json)
        }

        return when{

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
    }

}
package mayckgomes.com.dateplan.domain.useCases.pedidos

import mayckgomes.com.dateplan.data.api.pedidos.ApiPedidos
import mayckgomes.com.dateplan.domain.models.pedidos.PedidoRequest
import mayckgomes.com.dateplan.user.UserClass

class RequestPedido(
    private val api: ApiPedidos,
    private val userClass: UserClass
) {

    val resultado = api.resultado

    suspend fun enviarPedido(
        idDestino: String
    ): String? {

        return api.enviarPedido(
            pedido = PedidoRequest(
                idRemetente = userClass.actualUser.value.publicId!!,
                nomeRemetente = userClass.actualUser.value.nome!!,
                idDestino = idDestino
            ))

    }

    fun clearResults(){

        api.resultNone()

    }

}
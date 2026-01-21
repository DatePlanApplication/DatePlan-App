package mayckgomes.com.dateplan.domain.useCases.pedidos

import mayckgomes.com.dateplan.data.api.pedidos.ApiPedidos
import mayckgomes.com.dateplan.domain.models.invite.PedidoRequest
import mayckgomes.com.dateplan.domain.models.user.UserSession
import mayckgomes.com.dateplan.user.SessionManager

class RequestPedido(
    private val api: ApiPedidos,
    private val userClass: SessionManager
) {

    val resultado = api.resultado

    suspend fun enviarPedido(
        idDestino: String
    ): String? {

        val user = userClass.actualUser.value as UserSession.Authenticated

        return api.enviarPedido(
            pedido = PedidoRequest(
                idRemetente = user.user.publicId,
                nomeRemetente = user.user.nome,
                idDestino = idDestino
            ))

    }

}
package mayckgomes.com.dateplan.domain.useCases.pedidos

import mayckgomes.com.dateplan.data.api.pedidos.ApiPedidos
import mayckgomes.com.dateplan.domain.models.invite.PedidoListResponse
import mayckgomes.com.dateplan.domain.models.user.UserSession
import mayckgomes.com.dateplan.user.SessionManager

class GetPedidos(
    private val api: ApiPedidos,
    private val userClass: SessionManager
) {

    suspend fun pegarPedidos(): List<PedidoListResponse>? {

        val user = userClass.actualUser.value as UserSession.Authenticated

        return api.pegarPedidos(
            publicId = user.user.publicId,
            token = user.user.token
        )

    }

}
package mayckgomes.com.dateplan.domain.useCases.pedidos

import mayckgomes.com.dateplan.data.api.pedidos.ApiPedidos
import mayckgomes.com.dateplan.domain.models.user.UserSession
import mayckgomes.com.dateplan.user.SessionManager

class DeclinePedido(
    private val api: ApiPedidos,
    private val userClass: SessionManager
) {

    suspend fun rejeitarPedido(id: Int){

        val user = userClass.actualUser.value as UserSession.Authenticated

        api.negarPedido(id, user.user.token)

    }

}
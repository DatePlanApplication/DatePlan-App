package mayckgomes.com.dateplan.domain.useCases.pedidos

import mayckgomes.com.dateplan.data.api.pedidos.ApiPedidos
import mayckgomes.com.dateplan.user.UserClass

class DeclinePedido(
    private val api: ApiPedidos,
    private val userClass: UserClass
) {

    suspend fun rejeitarPedido(id: Int){

        api.negarPedido(id, userClass.actualUser.value.token!!)

    }

}
package mayckgomes.com.dateplan.domain.useCases.pedidos

import mayckgomes.com.dateplan.data.api.pedidos.ApiPedidos
import mayckgomes.com.dateplan.user.UserClass

class AcceptPedido(
    private val api: ApiPedidos,
    private val userClass: UserClass
) {

    suspend fun aceitarPedido(id: Int){

        val idRelacionamento = api.aceitarPedido(id,userClass.actualUser.value.token!!)

        userClass.changeRelacionamentoState(idRelacionamento)

    }
}
package mayckgomes.com.dateplan.domain.useCases.pedidos

import mayckgomes.com.dateplan.data.api.pedidos.ApiPedidos
import mayckgomes.com.dateplan.domain.useCases.screens.SyncScreens
import mayckgomes.com.dateplan.user.UserClass
import mayckgomes.com.dateplan.user.UserRelacionamento

class AcceptPedido(
    private val api: ApiPedidos,
    private val userClass: UserClass,
    private val userRelacionamento: UserRelacionamento,
    private val syncScreens: SyncScreens
) {

    suspend fun aceitarPedido(id: Int){

        val idRelacionamento = api.aceitarPedido(id,userClass.actualUser.value.token!!)

        userRelacionamento.changeRelacionamentoState(idRelacionamento)

        syncScreens.updateProfileTrue()

    }
}
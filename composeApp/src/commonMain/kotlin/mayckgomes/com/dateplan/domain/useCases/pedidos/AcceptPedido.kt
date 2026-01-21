package mayckgomes.com.dateplan.domain.useCases.pedidos

import mayckgomes.com.dateplan.data.api.pedidos.ApiPedidos
import mayckgomes.com.dateplan.domain.models.user.UserSession
import mayckgomes.com.dateplan.domain.useCases.screens.SyncScreens
import mayckgomes.com.dateplan.user.SessionManager
import mayckgomes.com.dateplan.user.UserRelacionamento

class AcceptPedido(
    private val api: ApiPedidos,
    private val userClass: SessionManager,
    private val userRelacionamento: UserRelacionamento,
    private val syncScreens: SyncScreens
) {

    suspend fun aceitarPedido(id: Int){

        val user = userClass.actualUser.value as UserSession.Authenticated

        val idRelacionamento = api.aceitarPedido(id,user.user.token)

        userRelacionamento.changeRelacionamentoState(idRelacionamento)

        syncScreens.updateProfile()

    }
}
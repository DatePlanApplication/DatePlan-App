package mayckgomes.com.dateplan.domain.useCases.invites

import mayckgomes.com.dateplan.data.api.invites.ApiSendInvite
import mayckgomes.com.dateplan.data.api.invites.resultsTypes.InvitesApiResults
import mayckgomes.com.dateplan.data.api.invites.resultsTypes.InvitesResults
import mayckgomes.com.dateplan.domain.models.invite.PedidoRequest
import mayckgomes.com.dateplan.domain.models.user.UserSession
import mayckgomes.com.dateplan.user.SessionManager

class SendInvite(
    private val api: ApiSendInvite,
    private val userClass: SessionManager
) {

    suspend fun enviarPedido(
        idDestino: String
    ): InvitesResults<Unit> {

        val user = userClass.actualUser.value as UserSession.Authenticated

        val request = api.sendInvite(
            PedidoRequest(
                idDestino = idDestino,
                idRemetente = user.user.id.toString(),
                nomeRemetente = user.user.nome
            )
        )

        return when(request){
            is InvitesApiResults.Success -> {
                InvitesResults.Success(Unit)

            }

            is InvitesApiResults.Conflict -> {
                InvitesResults.Conflict
            }

            else -> {
                InvitesResults.Offline
            }
        }

    }

}
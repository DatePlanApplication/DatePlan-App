package mayckgomes.com.dateplan.domain.useCases.invites

import mayckgomes.com.dateplan.data.api.invites.ApiSendInvite
import mayckgomes.com.dateplan.data.api.invites.resultsTypes.InvitesApiResults
import mayckgomes.com.dateplan.data.api.invites.resultsTypes.InvitesResults
import mayckgomes.com.dateplan.domain.models.invite.PedidoRequest

class SendInvite(
    private val api: ApiSendInvite
) {

    suspend fun sendInvite(
        idDestiny: String,
        userPublicId: String,
        userName: String

    ): InvitesResults<Unit> {

        val request = api.sendInvite(
            PedidoRequest(
                idDestino = idDestiny,
                idRemetente = userPublicId,
                nomeRemetente = userName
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
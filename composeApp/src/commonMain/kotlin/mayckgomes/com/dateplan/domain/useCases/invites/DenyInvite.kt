package mayckgomes.com.dateplan.domain.useCases.invites

import mayckgomes.com.dateplan.data.api.invites.ApiDenyInvite
import mayckgomes.com.dateplan.data.api.invites.resultsTypes.InvitesApiResults
import mayckgomes.com.dateplan.data.api.invites.resultsTypes.InvitesResults
import mayckgomes.com.dateplan.domain.models.user.UserSession
import mayckgomes.com.dateplan.user.SessionManager

class DenyInvite(
    private val api: ApiDenyInvite,
    private val userClass: SessionManager
) {

    suspend fun rejeitarPedido(id: Int): InvitesResults<Unit> {

        val user = userClass.actualUser.value as UserSession.Authenticated

        val request = api.denyInvite(id, user.user.token)

        return when(request){

            is InvitesApiResults.Success -> {

                InvitesResults.Success(Unit)

            }

            else -> {

                InvitesResults.Offline

            }

        }

    }

}
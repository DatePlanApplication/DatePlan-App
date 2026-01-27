package mayckgomes.com.dateplan.domain.useCases.invites

import mayckgomes.com.dateplan.data.api.invites.ApiAcceptInvite
import mayckgomes.com.dateplan.data.api.invites.resultsTypes.InvitesApiResults
import mayckgomes.com.dateplan.data.api.invites.resultsTypes.InvitesResults
import mayckgomes.com.dateplan.domain.useCases.screens.NetworkStatusState
import mayckgomes.com.dateplan.domain.useCases.screens.SyncScreens
import mayckgomes.com.dateplan.user.SessionManager

class AcceptInvite(
    private val api: ApiAcceptInvite,
    private val networkStatusState: NetworkStatusState,
    private val userClass: SessionManager,
    private val syncScreens: SyncScreens
) {

    suspend fun acceptInvite(id: Int, token: String): InvitesResults<Int> {

        val request = api.acceptInvite(id, token)

        return when(request){

            is InvitesApiResults.Success -> {

                val idRelacionamento = request.value

                userClass.changeRelationshipState(idRelacionamento)

                syncScreens.updateProfile()

                InvitesResults.Success(idRelacionamento)

            }

            is InvitesApiResults.Conflict -> {

                InvitesResults.Conflict

            }

            else -> {

                networkStatusState.setIsConected(false)

                InvitesResults.Offline

            }

        }

    }
}
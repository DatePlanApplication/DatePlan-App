package mayckgomes.com.dateplan.domain.useCases.invites

import mayckgomes.com.dateplan.data.api.invites.ApiAcceptInvite
import mayckgomes.com.dateplan.data.api.invites.resultsTypes.InvitesApiResults
import mayckgomes.com.dateplan.data.api.invites.resultsTypes.InvitesResults
import mayckgomes.com.dateplan.domain.models.user.UserSession
import mayckgomes.com.dateplan.domain.useCases.screens.NetworkStatusState
import mayckgomes.com.dateplan.domain.useCases.screens.SyncScreens
import mayckgomes.com.dateplan.user.SessionManager
import mayckgomes.com.dateplan.user.UserRelacionamento

class AcceptInvite(
    private val api: ApiAcceptInvite,
    private val networkStatusState: NetworkStatusState,
    private val userClass: SessionManager,
    private val userRelacionamento: UserRelacionamento,
    private val syncScreens: SyncScreens
) {

    suspend fun acceptInvite(id: Int): InvitesResults<Int> {

        val user = userClass.actualUser.value as UserSession.Authenticated

        val request = api.acceptInvite(id,user.user.token)

        return when(request){

            is InvitesApiResults.Success -> {

                val idRelacionamento = request.value

                userRelacionamento.changeRelacionamentoState(idRelacionamento)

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
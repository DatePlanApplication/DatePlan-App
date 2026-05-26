package mayckgomes.com.dateplan.domain.useCases.invites

import mayckgomes.com.dateplan.core.session.SessionManager
import mayckgomes.com.dateplan.domain.useCases.network.NetworkStatusState
import mayckgomes.com.dateplan.domain.useCases.screens.SyncScreens

class AcceptInvite(
    private val api: mayckgomes.com.dateplan.data.remote.api.invites.ApiAcceptInvite,
    private val networkStatusState: NetworkStatusState,
    private val userClass: SessionManager,
    private val syncScreens: SyncScreens
) {

    suspend fun acceptInvite(id: Long): mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesResults<Long> {

        val request = api.acceptInvite(id)

        return when(request){

            is mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesApiResults.Success -> {

                val relationshipId = request.value

                userClass.changeRelationshipState(relationshipId)

                syncScreens.updateProfile()

                _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesResults.Success(relationshipId)

            }

            is mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesApiResults.Conflict -> {

                _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesResults.Conflict

            }

            else -> {

                networkStatusState.setIsConected(false)

                _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesResults.Offline

            }

        }

    }
}
package mayckgomes.com.dateplan.domain.useCases.invites

import mayckgomes.com.dateplan.core.session.SessionManager
import mayckgomes.com.dateplan.data.remote.api.invites.ApiAcceptInvite
import mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesApiResults
import mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesResults
import mayckgomes.com.dateplan.domain.useCases.network.NetworkStatusState
import mayckgomes.com.dateplan.domain.useCases.screens.SyncScreens

class AcceptInvite(
    private val api: ApiAcceptInvite,
    private val networkStatusState: NetworkStatusState,
    private val userClass: SessionManager,
    private val syncScreens: SyncScreens
) {

    suspend fun acceptInvite(id: Long): InvitesResults<Long> {

        return when (val request = api.acceptInvite(id)) {

            is InvitesApiResults.Success -> {

                val relationshipId = request.value

                userClass.changeRelationshipState(relationshipId)

                syncScreens.updateProfile()

                InvitesResults.Success(
                    relationshipId
                )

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
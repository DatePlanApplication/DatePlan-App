package mayckgomes.com.dateplan.domain.useCases.invites

import mayckgomes.com.dateplan.core.session.SessionManager
import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.data.remote.api.invites.ApiAcceptInvite
import mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesResults
import mayckgomes.com.dateplan.domain.useCases.screens.SyncScreens

class AcceptInvite(
    private val api: ApiAcceptInvite,
    private val userClass: SessionManager,
    private val syncScreens: SyncScreens
) {

    suspend fun acceptInvite(id: Long): InvitesResults<Long> {

        return when (val request = api.acceptInvite(id)) {

            is ApiResult.Success -> {

                val relationshipId = request.data.relationshipId

                userClass.changeRelationshipState(relationshipId)

                syncScreens.updateAll()

                InvitesResults.Success(
                    relationshipId
                )

            }

            is ApiResult.Conflit -> {

                InvitesResults.Conflict

            }

            is ApiResult.NetworkError -> {

                InvitesResults.Offline
            }

            else -> {

                InvitesResults.Error

            }

        }

    }
}
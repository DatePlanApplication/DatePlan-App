package mayckgomes.com.dateplan.domain.useCases.invites

import mayckgomes.com.dateplan.data.remote.api.invites.ApiDeclineInvite
import mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesApiResults
import mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesResults

class DenyInvite(
    private val api: ApiDeclineInvite
) {

    suspend fun denyInvite(id: Long): InvitesResults<Unit> {

        val request = api.declineInvite(id)

        return when (request) {

            is InvitesApiResults.Success -> {

                InvitesResults.Success(
                    Unit
                )

            }

            else -> {

                InvitesResults.Offline

            }

        }

    }

}
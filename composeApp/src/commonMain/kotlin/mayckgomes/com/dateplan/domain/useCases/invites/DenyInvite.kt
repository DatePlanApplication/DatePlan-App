package mayckgomes.com.dateplan.domain.useCases.invites

import mayckgomes.com.dateplan.data.api.invites.ApiDenyInvite
import mayckgomes.com.dateplan.data.api.invites.resultsTypes.InvitesApiResults
import mayckgomes.com.dateplan.data.api.invites.resultsTypes.InvitesResults

class DenyInvite(
    private val api: ApiDenyInvite
) {

    suspend fun denyInvite(id: Int, token: String): InvitesResults<Unit> {

        val request = api.denyInvite(id, token)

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
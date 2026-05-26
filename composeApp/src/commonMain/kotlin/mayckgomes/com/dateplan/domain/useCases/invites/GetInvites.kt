package mayckgomes.com.dateplan.domain.useCases.invites

import mayckgomes.com.dateplan.data.api.invites.ApiGetInvites
import mayckgomes.com.dateplan.data.api.invites.resultsTypes.InvitesApiResults
import mayckgomes.com.dateplan.data.api.invites.resultsTypes.InvitesResults
import mayckgomes.com.dateplan.domain.models.invite.InviteListResponse

class GetInvites(
    private val api: ApiGetInvites
) {

    suspend fun getInvites(): InvitesResults<List<InviteListResponse>> {

        val request = api.getInvites()

        return when(request){

            is InvitesApiResults.Success -> {

                InvitesResults.Success(request.value)

            }

            else -> {

                InvitesResults.Offline

            }

        }

    }

}
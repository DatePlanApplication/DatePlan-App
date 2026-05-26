package mayckgomes.com.dateplan.domain.useCases.invites

import mayckgomes.com.dateplan.data.remote.api.invites.ApiGetInvites
import mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesApiResults
import mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesResults
import mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesResults.*
import mayckgomes.com.dateplan.domain.models.invite.InviteListResponse

class GetInvites(
    private val api: ApiGetInvites
) {

    suspend fun getInvites(): InvitesResults<List<InviteListResponse>> {

        return when (val request = api.getInvites()) {

            is InvitesApiResults.Success -> {

                Success(
                    request.value
                )

            }

            else -> {

                Offline

            }

        }

    }

}
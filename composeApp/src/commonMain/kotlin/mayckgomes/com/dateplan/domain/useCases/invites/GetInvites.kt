package mayckgomes.com.dateplan.domain.useCases.invites

import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.data.remote.api.invites.ApiGetInvites
import mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesResults
import mayckgomes.com.dateplan.domain.models.invite.InviteResponse

class GetInvites(
    private val api: ApiGetInvites
) {

    suspend fun getInvites(): InvitesResults<List<InviteResponse>> {

        return when (val request = api.getInvites()) {

            is ApiResult.Success -> {

                InvitesResults.Success(
                    request.data
                )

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
package mayckgomes.com.dateplan.domain.useCases.invites

import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.data.remote.api.invites.ApiDeclineInvite
import mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesResults

class DeclineInvite(
    private val api: ApiDeclineInvite
) {

    suspend fun declineInvite(id: Long): InvitesResults<Unit> {

        val request = api.declineInvite(id)

        return when (request) {

            is ApiResult.Success -> {

                InvitesResults.Success(
                    Unit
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
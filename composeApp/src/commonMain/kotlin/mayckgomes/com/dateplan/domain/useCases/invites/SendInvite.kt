package mayckgomes.com.dateplan.domain.useCases.invites

import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.data.remote.api.invites.ApiSendInvite
import mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesResults
import mayckgomes.com.dateplan.domain.models.invite.InviteRequest

class SendInvite(
    private val api: ApiSendInvite
) {

    suspend fun sendInvite(
        idDestiny: String,
        userPublicId: String

    ): InvitesResults<Unit> {

        val request = api.sendInvite(
            InviteRequest(
                publicIdTo = idDestiny,
                publicIdFrom = userPublicId
            )
        )

        return when (request) {
            is ApiResult.Success -> {
                InvitesResults.Success(
                    Unit
                )

            }

            is ApiResult.Conflit -> {
                InvitesResults.Conflict
            }

            is ApiResult.NotFound -> {
                InvitesResults.NotFound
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
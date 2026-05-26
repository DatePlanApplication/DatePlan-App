package mayckgomes.com.dateplan.domain.useCases.invites

import mayckgomes.com.dateplan.data.remote.api.invites.ApiSendInvite
import mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesApiResults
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
            is InvitesApiResults.Success -> {
                InvitesResults.Success(
                    Unit
                )

            }

            is InvitesApiResults.Conflict -> {
                InvitesResults.Conflict
            }

            is InvitesApiResults.NotFound -> {
                InvitesResults.NotFound
            }

            else -> {
                InvitesResults.Offline
            }
        }

    }

}
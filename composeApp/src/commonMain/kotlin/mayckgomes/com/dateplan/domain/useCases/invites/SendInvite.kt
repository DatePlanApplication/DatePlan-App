package mayckgomes.com.dateplan.domain.useCases.invites

import mayckgomes.com.dateplan.domain.models.invite.InviteRequest

class SendInvite(
    private val api: mayckgomes.com.dateplan.data.remote.api.invites.ApiSendInvite
) {

    suspend fun sendInvite(
        idDestiny: String,
        userPublicId: String

    ): mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesResults<Unit> {

        val request = api.sendInvite(
            InviteRequest(
                publicIdTo = idDestiny,
                publicIdFrom = userPublicId
            )
        )

        return when(request){
            is mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesApiResults.Success -> {
                _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesResults.Success(Unit)

            }

            is mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesApiResults.Conflict -> {
                _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesResults.Conflict
            }

            else -> {
                _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesResults.Offline
            }
        }

    }

}
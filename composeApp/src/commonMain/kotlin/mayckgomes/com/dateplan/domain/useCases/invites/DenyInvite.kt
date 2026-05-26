package mayckgomes.com.dateplan.domain.useCases.invites

class DenyInvite(
    private val api: mayckgomes.com.dateplan.data.remote.api.invites.ApiDeclineInvite
) {

    suspend fun denyInvite(id: Long): mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesResults<Unit> {

        val request = api.declineInvite(id)

        return when(request){

            is mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesApiResults.Success -> {

                _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesResults.Success(Unit)

            }

            else -> {

                _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesResults.Offline

            }

        }

    }

}
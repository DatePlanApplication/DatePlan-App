package mayckgomes.com.dateplan.domain.useCases.invites

import mayckgomes.com.dateplan.domain.models.invite.InviteListResponse

class GetInvites(
    private val api: mayckgomes.com.dateplan.data.remote.api.invites.ApiGetInvites
) {

    suspend fun getInvites(): mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesResults<List<InviteListResponse>> {

        val request = api.getInvites()

        return when(request){

            is mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesApiResults.Success -> {

                _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesResults.Success(request.value)

            }

            else -> {

                _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesResults.Offline

            }

        }

    }

}
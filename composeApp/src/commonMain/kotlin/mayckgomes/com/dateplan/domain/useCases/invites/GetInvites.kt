package mayckgomes.com.dateplan.domain.useCases.invites

import mayckgomes.com.dateplan.data.api.invites.ApiGetInvites
import mayckgomes.com.dateplan.data.api.invites.resultsTypes.InvitesApiResults
import mayckgomes.com.dateplan.data.api.invites.resultsTypes.InvitesResults
import mayckgomes.com.dateplan.domain.models.invite.PedidoListResponse
import mayckgomes.com.dateplan.domain.models.user.UserSession
import mayckgomes.com.dateplan.user.SessionManager

class GetInvites(
    private val api: ApiGetInvites,
    private val userClass: SessionManager
) {

    suspend fun getInvites(): InvitesResults<List<PedidoListResponse>> {

        val user = userClass.actualUser.value as UserSession.Authenticated

        val request = api.getInvites(
            publicId = user.user.publicId,
            token = user.user.token
        )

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
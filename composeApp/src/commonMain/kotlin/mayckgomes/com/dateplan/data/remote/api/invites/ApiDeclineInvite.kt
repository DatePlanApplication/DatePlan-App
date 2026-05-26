package mayckgomes.com.dateplan.data.remote.api.invites

import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.HttpStatusCode
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesApiResults
import mayckgomes.com.dateplan.domain.models.invite.DeclineInviteRequest

class ApiDeclineInvite: mayckgomes.com.dateplan.data.remote.api.Api() {

    suspend fun declineInvite(id: Long): mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesApiResults<Unit> {

        try {

            val request = _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.Api.authClient.post("/invites/decline") {
                setBody(DeclineInviteRequest(id))

            }

            return when(request.status) {

                HttpStatusCode.OK -> {

                    _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesApiResults.Success(Unit)

                }

                else -> {

                    _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesApiResults.Offline

                }
            }

        } catch (_: Exception){

            return _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesApiResults.Offline

        }

    }

}
package mayckgomes.com.dateplan.data.remote.api.invites

import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.HttpStatusCode
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesApiResults
import mayckgomes.com.dateplan.domain.models.invite.AcceptInviteRequest
import mayckgomes.com.dateplan.domain.models.invite.AcceptInviteResponse

class ApiAcceptInvite: mayckgomes.com.dateplan.data.remote.api.Api() {

    suspend fun acceptInvite(inviteId: Long): mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesApiResults<Long> {

        try {
            val request = _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.Api.authClient.post("/invites/accept"){
                setBody(AcceptInviteRequest(inviteId))
            }

            return when (request.status) {

                HttpStatusCode.Created -> {

                    val data = request.body<AcceptInviteResponse>()

                    _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.Api.loginRepository.setAccessToken(data.accessToken)

                    _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesApiResults.Success(data.relationshipId)

                }
                HttpStatusCode.Conflict -> {

                    _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesApiResults.Conflict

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
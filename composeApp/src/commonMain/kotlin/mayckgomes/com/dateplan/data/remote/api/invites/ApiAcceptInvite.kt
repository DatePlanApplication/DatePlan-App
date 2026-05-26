package mayckgomes.com.dateplan.data.remote.api.invites

import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.HttpStatusCode
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesApiResults
import mayckgomes.com.dateplan.domain.models.invite.AcceptInviteRequest
import mayckgomes.com.dateplan.domain.models.invite.AcceptInviteResponse

class ApiAcceptInvite : Api() {

    suspend fun acceptInvite(inviteId: Long): InvitesApiResults<Long> {

        try {
            val request = authClient.post("/invites/accept") {
                setBody(AcceptInviteRequest(inviteId))
            }

            return when (request.status) {

                HttpStatusCode.Created -> {

                    val data = request.body<AcceptInviteResponse>()

                    loginRepository.setAccessToken(data.accessToken)

                    InvitesApiResults.Success(data.relationshipId)

                }

                HttpStatusCode.Conflict -> {

                    InvitesApiResults.Conflict

                }

                else -> {

                    InvitesApiResults.Offline

                }
            }

        } catch (_: Exception) {

            return InvitesApiResults.Offline

        }
    }

}
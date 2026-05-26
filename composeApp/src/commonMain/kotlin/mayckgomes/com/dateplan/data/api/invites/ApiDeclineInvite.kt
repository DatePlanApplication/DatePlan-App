package mayckgomes.com.dateplan.data.api.invites

import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.HttpStatusCode
import mayckgomes.com.dateplan.data.api.Api
import mayckgomes.com.dateplan.data.api.invites.resultsTypes.InvitesApiResults
import mayckgomes.com.dateplan.domain.models.invite.DeclineInviteRequest

class ApiDeclineInvite: Api() {

    suspend fun declineInvite(id: Long): InvitesApiResults<Unit> {

        try {

            val request = authClient.post("/invites/decline") {
                setBody(DeclineInviteRequest(id))

            }

            return when(request.status) {

                HttpStatusCode.OK -> {

                    InvitesApiResults.Success(Unit)

                }

                else -> {

                    InvitesApiResults.Offline

                }
            }

        } catch (_: Exception){

            return InvitesApiResults.Offline

        }

    }

}
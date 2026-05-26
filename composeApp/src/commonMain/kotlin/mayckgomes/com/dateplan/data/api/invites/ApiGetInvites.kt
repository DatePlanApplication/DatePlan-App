package mayckgomes.com.dateplan.data.api.invites

import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.http.HttpStatusCode
import mayckgomes.com.dateplan.data.api.Api
import mayckgomes.com.dateplan.data.api.invites.resultsTypes.InvitesApiResults
import mayckgomes.com.dateplan.domain.models.invite.InviteListResponse

class ApiGetInvites: Api() {

    suspend fun getInvites(): InvitesApiResults<List<InviteListResponse>> {

        try {

            val request = authClient.get("/invites/toMe")

            return when(request.status) {

                HttpStatusCode.OK -> {

                    InvitesApiResults.Success(request.body<List<InviteListResponse>>())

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
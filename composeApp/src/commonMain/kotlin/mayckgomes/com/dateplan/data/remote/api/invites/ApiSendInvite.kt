package mayckgomes.com.dateplan.data.remote.api.invites

import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.HttpStatusCode
import io.ktor.http.contentType
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesApiResults
import mayckgomes.com.dateplan.domain.models.invite.InviteRequest

class ApiSendInvite : Api() {

    suspend fun sendInvite(pedido: InviteRequest): InvitesApiResults<String> {

        try {
            val request = authClient.post("/invites/create") {
                setBody(pedido)
                contentType(ContentType.Application.Json)
            }

            return when (request.status) {

                HttpStatusCode.Created -> {

                    InvitesApiResults.Success(request.body<String>())

                }

                HttpStatusCode.NotFound -> {

                    InvitesApiResults.NotFound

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
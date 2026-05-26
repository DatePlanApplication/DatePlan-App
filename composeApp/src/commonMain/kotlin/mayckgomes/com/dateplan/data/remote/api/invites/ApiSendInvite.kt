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

class ApiSendInvite: mayckgomes.com.dateplan.data.remote.api.Api() {

    suspend fun sendInvite(pedido: InviteRequest): mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesApiResults<String> {

        try {
            val request = _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.Api.authClient.post("/invites/create") {
                setBody(pedido)
                contentType(ContentType.Application.Json)
            }

            return when (request.status) {

                HttpStatusCode.Created -> {

                    _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesApiResults.Success(request.body<String>())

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
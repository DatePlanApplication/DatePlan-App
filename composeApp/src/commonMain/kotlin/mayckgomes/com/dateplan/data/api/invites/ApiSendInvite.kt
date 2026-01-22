package mayckgomes.com.dateplan.data.api.invites

import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.HttpStatusCode
import io.ktor.http.contentType
import mayckgomes.com.dateplan.data.api.Api
import mayckgomes.com.dateplan.data.api.invites.resultsTypes.InvitesApiResults
import mayckgomes.com.dateplan.domain.models.invite.PedidoRequest

class ApiSendInvite: Api() {

    suspend fun sendInvite(pedido: PedidoRequest): InvitesApiResults<String> {

        try {
            val request = client.post(url + "/pedidos") {
                setBody(pedido)
                contentType(ContentType.Application.Json)
            }

            return when (request.status) {

                HttpStatusCode.Created -> {

                    InvitesApiResults.Success(request.body<String>())

                }

                HttpStatusCode.Conflict -> {

                    InvitesApiResults.Conflict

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
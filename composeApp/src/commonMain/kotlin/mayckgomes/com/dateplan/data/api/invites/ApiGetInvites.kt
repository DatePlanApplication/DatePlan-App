package mayckgomes.com.dateplan.data.api.invites

import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.headers
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import mayckgomes.com.dateplan.data.api.Api
import mayckgomes.com.dateplan.data.api.invites.resultsTypes.InvitesApiResults
import mayckgomes.com.dateplan.domain.models.invite.PedidoListResponse

class ApiGetInvites: Api() {

    suspend fun getInvites(publicId: String, token: String): InvitesApiResults<List<PedidoListResponse>> {

        try {

            val request = client.get(url + "/pedidos") {

                headers {

                    append(HttpHeaders.Authorization, "Bearer $token")

                }

                url {
                    parameters.append("idDestinatario", publicId)
                }


            }

            return when(request.status) {

                HttpStatusCode.OK -> {

                    InvitesApiResults.Success(request.body<List<PedidoListResponse>>())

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
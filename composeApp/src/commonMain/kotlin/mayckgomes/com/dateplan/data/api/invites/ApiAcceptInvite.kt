package mayckgomes.com.dateplan.data.api.invites

import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.headers
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import mayckgomes.com.dateplan.data.api.Api
import mayckgomes.com.dateplan.data.api.invites.resultsTypes.InvitesApiResults

class ApiAcceptInvite: Api() {

    suspend fun acceptInvite(id: Int, token: String): InvitesApiResults<Int> {

        try {
            val request = client.get(url + "/aceitarPedidos") {

                headers {
                    append(HttpHeaders.Authorization, token)
                }

                url {

                    parameters.append("idPedido", id.toString())

                }

            }

            return when (request.status) {

                HttpStatusCode.Accepted -> {

                    InvitesApiResults.Success(request.body<Int>())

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
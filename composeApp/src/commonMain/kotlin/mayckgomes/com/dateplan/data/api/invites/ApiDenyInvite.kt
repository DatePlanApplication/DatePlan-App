package mayckgomes.com.dateplan.data.api.invites

import io.ktor.client.request.get
import io.ktor.client.request.headers
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import mayckgomes.com.dateplan.data.api.Api
import mayckgomes.com.dateplan.data.api.invites.resultsTypes.InvitesApiResults

class ApiDenyInvite: Api() {

    suspend fun denyInvite(id: Int, token: String): InvitesApiResults<Unit> {

        try {

            val request = client.get(url + "/recusarPedidos") {

                headers {
                    append(HttpHeaders.Authorization, token)
                }

                url {

                    parameters.append("idPedido", id.toString())

                }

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
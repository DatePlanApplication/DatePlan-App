package mayckgomes.com.dateplan.data.remote.api.invites

import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.http.HttpStatusCode
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesApiResults
import mayckgomes.com.dateplan.domain.models.invite.InviteListResponse

class ApiGetInvites: mayckgomes.com.dateplan.data.remote.api.Api() {

    suspend fun getInvites(): mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesApiResults<List<InviteListResponse>> {

        try {

            val request = _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.Api.authClient.get("/invites/toMe")

            return when(request.status) {

                HttpStatusCode.OK -> {

                    _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesApiResults.Success(request.body<List<InviteListResponse>>())

                }

                else -> {

                    _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesApiResults.Offline
                }

            }

        } catch (_: Exception) {

            return _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesApiResults.Offline

        }

    }
}
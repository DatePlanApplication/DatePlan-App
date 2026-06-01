package mayckgomes.com.dateplan.data.remote.api.invites

import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.domain.models.invite.InviteRequest

class ApiSendInvite : Api() {

    suspend fun sendInvite(invite: InviteRequest): ApiResult<String> {

        return safeRequest {
            authClient.post("/invites/create") {
                setBody(invite)
            }.body<String>()
        }

    }

}
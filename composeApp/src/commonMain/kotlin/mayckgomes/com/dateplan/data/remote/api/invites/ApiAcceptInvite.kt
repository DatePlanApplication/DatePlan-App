package mayckgomes.com.dateplan.data.remote.api.invites

import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.domain.models.invite.AcceptInviteRequest
import mayckgomes.com.dateplan.domain.models.invite.AcceptInviteResponse

class ApiAcceptInvite : Api() {

    suspend fun acceptInvite(inviteId: Long): ApiResult<AcceptInviteResponse> {

        return safeRequest {
            authClient.post("/invites/accept") {
                setBody(AcceptInviteRequest(inviteId))
            }.body<AcceptInviteResponse>()
        }
    }

}
package mayckgomes.com.dateplan.data.remote.api.invites

import io.ktor.client.call.body
import io.ktor.client.request.get
import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.domain.models.invite.InviteResponse

class ApiGetInvites : mayckgomes.com.dateplan.data.remote.api.Api() {

    suspend fun getInvites(): ApiResult<List<InviteResponse>> {

        return safeRequest {
            authClient.get("/invites/toMe").body<List<InviteResponse>>()
        }

    }
}
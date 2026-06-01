package mayckgomes.com.dateplan.data.remote.api.invites

import io.ktor.client.request.post
import io.ktor.client.request.setBody
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.domain.models.invite.DeclineInviteRequest

class ApiDeclineInvite : Api() {

    suspend fun declineInvite(id: Long): ApiResult<Unit> {

        return safeRequest {

            authClient.post("/invites/decline") {
                setBody(DeclineInviteRequest(id))

            }

        }

    }

}
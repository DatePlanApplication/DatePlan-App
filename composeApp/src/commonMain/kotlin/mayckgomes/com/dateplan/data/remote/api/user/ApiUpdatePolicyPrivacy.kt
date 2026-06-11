package mayckgomes.com.dateplan.data.remote.api.user

import io.ktor.client.call.body
import io.ktor.client.request.patch
import io.ktor.client.request.setBody
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.domain.models.user.UpdateContract

class ApiUpdatePolicyPrivacy: Api() {

    suspend fun updatePolicyPrivacy(version: Long, date: String): ApiResult<Unit> {

        return safeRequest{
            authClient.patch("/users/updatePolicyPrivacy"){
                setBody(
                    UpdateContract(
                        version = version,
                        acceptedDate = date
                    )
                )
            }.body<Unit>()
        }

    }

}
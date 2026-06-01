package mayckgomes.com.dateplan.data.remote.api.user

import io.ktor.client.request.delete
import io.ktor.client.request.setBody
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.domain.models.user.UserDeleteRequest

class ApiDeleteUser : Api() {

    suspend fun deleteUser(id: Long): ApiResult<Unit> {

        val token = loginRepository.getRefreshToken()

        return safeRequest {

            authClient.delete("/users/") {
                setBody(UserDeleteRequest(id, token))

            }

        }

    }

}
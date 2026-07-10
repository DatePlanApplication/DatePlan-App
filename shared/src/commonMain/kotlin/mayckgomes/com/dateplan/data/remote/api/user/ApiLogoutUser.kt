package mayckgomes.com.dateplan.data.remote.api.user

import io.ktor.client.request.post
import io.ktor.client.request.setBody
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.domain.models.auth.logout.LogoutRequest

class ApiLogoutUser: Api() {

    suspend fun logout(): ApiResult<Unit> {
        return safeRequest {
            authClient.post("/auth/logout"){
                setBody(
                    LogoutRequest(
                        accessToken = loginRepository.getAccessToken(),
                        refreshToken = loginRepository.getRefreshToken()
                    )
                )
            }

        }

    }
}
package mayckgomes.com.dateplan.data.remote.api.auth.login

import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.domain.models.auth.UserAuthResponse
import mayckgomes.com.dateplan.domain.models.auth.login.UserLoginRequest

open class ApiLoginUser : Api() {

    suspend fun login(user: UserLoginRequest): ApiResult<UserAuthResponse> {

        return safeRequest {
            client.post("/auth/login") {
                setBody(user)
            }.body<UserAuthResponse>()
        }

    }

}
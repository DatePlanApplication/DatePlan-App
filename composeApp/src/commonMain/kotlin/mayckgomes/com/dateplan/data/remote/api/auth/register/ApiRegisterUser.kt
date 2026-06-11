package mayckgomes.com.dateplan.data.remote.api.auth.register

import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.domain.models.auth.UserAuthResponse
import mayckgomes.com.dateplan.domain.models.auth.register.UserRegisterRequest

open class ApiRegisterUser : Api() {

    suspend fun registerUser(user: UserRegisterRequest): ApiResult<UserAuthResponse> {

        return safeRequest{
            client.post("/auth/register") {
                setBody(user)
            }.body<UserAuthResponse>()
        }

    }

}
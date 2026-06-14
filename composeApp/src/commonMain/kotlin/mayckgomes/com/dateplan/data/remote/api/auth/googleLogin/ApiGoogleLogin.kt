package mayckgomes.com.dateplan.data.remote.api.auth.googleLogin

import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.domain.models.auth.UserAuthResponse
import mayckgomes.com.dateplan.domain.models.auth.googleLogin.GoogleLoginRequest

class ApiGoogleLogin: Api() {

    suspend fun login(data: GoogleLoginRequest): ApiResult<UserAuthResponse> {
        return safeRequest {

            client.post("/auth/google"){
                setBody(data)
            }.body<UserAuthResponse>()

        }
    }

}
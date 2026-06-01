package mayckgomes.com.dateplan.data.remote.api.auth.autologin

import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.domain.models.auth.login.UserAutoLoginRequest
import mayckgomes.com.dateplan.domain.models.auth.login.UserAutoLoginResponse

open class ApiAutoLogin : Api() {

    suspend fun login(user: UserAutoLoginRequest): ApiResult<UserAutoLoginResponse> {

       return safeRequest {

           client.post("/auth/autoLogin") {
               setBody(user)
           }.body<UserAutoLoginResponse>()

       }

    }

}
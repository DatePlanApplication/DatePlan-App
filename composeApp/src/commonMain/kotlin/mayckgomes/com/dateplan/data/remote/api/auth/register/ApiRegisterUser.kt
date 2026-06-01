package mayckgomes.com.dateplan.data.remote.api.auth.register

import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.domain.models.auth.register.UserRegisterRequest
import mayckgomes.com.dateplan.domain.models.auth.register.UserRegisterResponse

open class ApiRegisterUser : Api() {

    suspend fun registerUser(user: UserRegisterRequest): ApiResult<UserRegisterResponse> {

        return safeRequest{
            client.post("/auth/register") {
                contentType(ContentType.Application.Json)
                setBody(user)
            }.body<UserRegisterResponse>()
        }

    }

}
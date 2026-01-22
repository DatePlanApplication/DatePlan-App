package mayckgomes.com.dateplan.data.api.login

import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.HttpStatusCode
import io.ktor.http.contentType
import mayckgomes.com.dateplan.data.api.Api
import mayckgomes.com.dateplan.data.api.login.resultsTypes.LoginApiResults
import mayckgomes.com.dateplan.domain.models.login.UserLoginRequest
import mayckgomes.com.dateplan.domain.models.login.UserLoginResponse

open class ApiAutoLogin: Api() {

    suspend fun login(user: UserLoginRequest): LoginApiResults<UserLoginResponse> {

        try {

            val request = client.post(url + "/autoLogin") {
                contentType(ContentType.Application.Json)
                setBody(user)
            }

            return when (request.status) {

                HttpStatusCode.OK -> {

                    LoginApiResults.Sucess(request.body<UserLoginResponse>())
                }

                HttpStatusCode.NotFound -> {

                    LoginApiResults.NotFound

                }

                else -> {

                    LoginApiResults.Offline

                }

            }

        } catch (_: Exception){

            return LoginApiResults.Offline

        }

    }

}
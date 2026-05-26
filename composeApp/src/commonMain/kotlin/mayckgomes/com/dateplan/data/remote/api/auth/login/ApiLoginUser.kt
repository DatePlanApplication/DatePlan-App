package mayckgomes.com.dateplan.data.remote.api.auth.login

import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.HttpStatusCode
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.auth.login.resultsTypes.LoginApiResults
import mayckgomes.com.dateplan.domain.models.login.UserLoginRequest
import mayckgomes.com.dateplan.domain.models.login.UserLoginResponse

open class ApiLoginUser : Api() {

    suspend fun login(user: UserLoginRequest): LoginApiResults<UserLoginResponse> {

        try {

            val request = client.post("/auth/login") {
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

        } catch (_: Exception) {

            return LoginApiResults.Offline

        }

    }

}
package mayckgomes.com.dateplan.data.remote.api.auth.autologin

import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.HttpStatusCode
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.auth.autologin.resultsTypes.AutoLoginApiResults
import mayckgomes.com.dateplan.domain.models.login.UserAutoLoginRequest
import mayckgomes.com.dateplan.domain.models.login.UserAutoLoginResponse

open class ApiAutoLogin : Api() {

    suspend fun login(user: UserAutoLoginRequest): AutoLoginApiResults<UserAutoLoginResponse> {

        try {

            val request = client.post("/auth/autoLogin") {
                setBody(user)
            }

            return when (request.status) {

                HttpStatusCode.OK -> {

                    AutoLoginApiResults.Sucess(request.body<UserAutoLoginResponse>())
                }

                HttpStatusCode.NotFound -> {

                    AutoLoginApiResults.NotFound

                }

                HttpStatusCode.Unauthorized -> {

                    AutoLoginApiResults.Unauthorized

                }

                HttpStatusCode.Forbidden -> {

                    AutoLoginApiResults.Unauthorized

                }

                else -> {

                    AutoLoginApiResults.Offline

                }

            }

        } catch (_: Exception) {

            return AutoLoginApiResults.Offline

        }

    }

}
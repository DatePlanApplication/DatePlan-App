package mayckgomes.com.dateplan.data.remote.api.auth.autologin

import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.HttpStatusCode
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.auth.autologin.resultsTypes.AutoLoginApiResults
import mayckgomes.com.dateplan.domain.models.login.UserAutoLoginRequest
import mayckgomes.com.dateplan.domain.models.login.UserAutoLoginResponse

open class ApiAutoLogin: mayckgomes.com.dateplan.data.remote.api.Api() {

    suspend fun login(user: UserAutoLoginRequest): mayckgomes.com.dateplan.data.remote.api.auth.autologin.resultsTypes.AutoLoginApiResults<UserAutoLoginResponse> {

        try {

            val request = _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.Api.client.post("/auth/autoLogin") {
                setBody(user)
            }

            return when (request.status) {

                HttpStatusCode.OK -> {

                    _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.auth.autologin.resultsTypes.AutoLoginApiResults.Sucess(request.body<UserAutoLoginResponse>())
                }

                HttpStatusCode.NotFound -> {

                    _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.auth.autologin.resultsTypes.AutoLoginApiResults.NotFound

                }

                HttpStatusCode.Unauthorized -> {

                    _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.auth.autologin.resultsTypes.AutoLoginApiResults.Unauthorized

                }

                HttpStatusCode.Forbidden -> {

                    _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.auth.autologin.resultsTypes.AutoLoginApiResults.Unauthorized

                }

                else -> {

                    _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.auth.autologin.resultsTypes.AutoLoginApiResults.Offline

                }

            }

        } catch (_: Exception){

            return _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.auth.autologin.resultsTypes.AutoLoginApiResults.Offline

        }

    }

}
package mayckgomes.com.dateplan.data.remote.api.auth.login

import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.HttpStatusCode
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.auth.login.resultsTypes.LoginApiResults
import mayckgomes.com.dateplan.domain.models.login.UserLoginRequest
import mayckgomes.com.dateplan.domain.models.login.UserLoginResponse

open class ApiLoginUser: mayckgomes.com.dateplan.data.remote.api.Api() {

    suspend fun login(user: UserLoginRequest): mayckgomes.com.dateplan.data.remote.api.auth.login.resultsTypes.LoginApiResults<UserLoginResponse> {

        try {

            val request = _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.Api.client.post("/auth/login") {
                setBody(user)
            }

            return when(request.status){

                HttpStatusCode.OK -> {
                    _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.auth.login.resultsTypes.LoginApiResults.Sucess(request.body<UserLoginResponse>())
                }

                HttpStatusCode.NotFound -> {

                    _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.auth.login.resultsTypes.LoginApiResults.NotFound

                }


                else -> {

                    _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.auth.login.resultsTypes.LoginApiResults.Offline

                }

            }

        } catch (_: Exception){

            return _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.auth.login.resultsTypes.LoginApiResults.Offline

        }

    }

}
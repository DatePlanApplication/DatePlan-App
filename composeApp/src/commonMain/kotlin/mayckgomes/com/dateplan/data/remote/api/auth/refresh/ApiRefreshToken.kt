package mayckgomes.com.dateplan.data.remote.api.auth.refresh

import io.ktor.client.call.body
import io.ktor.client.request.headers
import io.ktor.client.request.post
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.auth.refresh.resultsTypes.AutoLoginApiResults
import mayckgomes.com.dateplan.data.remote.api.auth.refresh.resultsTypes.AutoLoginApiResults.Fail
import mayckgomes.com.dateplan.data.remote.api.auth.refresh.resultsTypes.AutoLoginApiResults.Offline
import mayckgomes.com.dateplan.data.remote.api.auth.refresh.resultsTypes.AutoLoginApiResults.Sucess
import mayckgomes.com.dateplan.domain.models.login.UserAutoLoginResponse
import org.koin.core.component.KoinComponent

class ApiRefreshToken: mayckgomes.com.dateplan.data.remote.api.Api(), KoinComponent {

    val token = _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.Api.loginRepository.getLoginData().refreshToken

    suspend fun refreshToken(): mayckgomes.com.dateplan.data.remote.api.auth.refresh.resultsTypes.AutoLoginApiResults<Nothing> {

        val request = _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.Api.client.post("/auth/refreshToken") {
            headers {
                append(HttpHeaders.Authorization, "Bearer $token")
            }
        }

        return when(request.status){

            HttpStatusCode.OK -> {

                val request = request.body<UserAutoLoginResponse>()

                _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.Api.loginRepository.saveLoginData(
                    accessToken = request.tokens.accessToken,
                    refreshToken = request.tokens.refreshToken
                )

                _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.auth.refresh.resultsTypes.AutoLoginApiResults.Sucess

            }

            HttpStatusCode.Unauthorized -> {

                _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.auth.refresh.resultsTypes.AutoLoginApiResults.Fail

            }

            else -> {

                _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.auth.refresh.resultsTypes.AutoLoginApiResults.Offline

            }

        }

    }

}
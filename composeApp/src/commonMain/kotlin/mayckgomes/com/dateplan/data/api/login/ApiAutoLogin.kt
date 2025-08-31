package mayckgomes.com.dateplan.data.api.login

import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.HttpStatusCode
import io.ktor.http.contentType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import mayckgomes.com.dateplan.data.api.Api
import mayckgomes.com.dateplan.domain.models.login.LoginRequestResult
import mayckgomes.com.dateplan.domain.models.login.UserLoginRequest
import mayckgomes.com.dateplan.domain.models.login.UserLoginResponse

open class ApiAutoLogin: Api() {

    private val _resultado = MutableStateFlow(LoginRequestResult.None)
    val resultado = _resultado.asStateFlow()

    fun resultadoNone(){ _resultado.value = LoginRequestResult.None }
    fun resultadoFail(){ _resultado.value = LoginRequestResult.Fail }
    fun resultadoSucess(){ _resultado.value = LoginRequestResult.Sucess }
    fun resultadoNotFound(){ _resultado.value = LoginRequestResult.NotFound }
    fun resultadoOffline(){ _resultado.value = LoginRequestResult.Offline }


    suspend fun login(user: UserLoginRequest): UserLoginResponse? {

        try {

            resultadoNone()

            val request = client.post(url + "/autoLogin") {
                contentType(ContentType.Application.Json)
                setBody(user)
            }

            return when (request.status) {

                HttpStatusCode.OK -> {

                    resultadoSucess()

                    request.body<UserLoginResponse>()
                }

                HttpStatusCode.NotFound -> {

                    resultadoNotFound()

                    null

                }

                HttpStatusCode.BadRequest -> {

                    resultadoNotFound()

                    null

                }

                else -> {

                    resultadoFail()

                    null

                }

            }

        } catch (_: io.ktor.client.network.sockets.ConnectTimeoutException) {

            resultadoOffline()

            return null

        } catch (_: Exception){

            resultadoFail()

            return null

        }

    }

}
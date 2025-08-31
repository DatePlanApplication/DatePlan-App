package mayckgomes.com.dateplan.data.api.register

import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.HttpStatusCode
import io.ktor.http.contentType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import mayckgomes.com.dateplan.data.api.Api
import mayckgomes.com.dateplan.domain.models.register.RegisterRequestResult
import mayckgomes.com.dateplan.domain.models.register.UserRegisterRequest
import mayckgomes.com.dateplan.domain.models.register.UserRegisterResponse

open class ApiRegisterUser: Api() {

    private val _resultado = MutableStateFlow(RegisterRequestResult.None)
    val resultado = _resultado.asStateFlow()

    fun resultadoNone(){ _resultado.value = RegisterRequestResult.None }
    fun resultadoFail(){ _resultado.value = RegisterRequestResult.Fail }
    fun resultadoSucess(){ _resultado.value = RegisterRequestResult.Sucess }
    fun resultadoConflit(){ _resultado.value = RegisterRequestResult.Conflit }

    suspend fun registerUser(user: UserRegisterRequest): UserRegisterResponse? {

        try {
            resultadoNone()

            val request = client.post(url + "/register") {
                contentType(ContentType.Application.Json)
                setBody(user)
            }

            return when (request.status) {

                HttpStatusCode.Companion.Created -> {

                    resultadoSucess()

                    request.body<UserRegisterResponse>()

                }

                HttpStatusCode.Companion.Conflict -> {

                    resultadoConflit()

                    null

                }

                else -> {

                    resultadoFail()

                    null

                }

            }
        } catch (_: Exception){

            resultadoFail()

            return null

        }

    }

}
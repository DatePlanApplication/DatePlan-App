package mayckgomes.com.dateplan.data.api

import androidx.compose.ui.text.font.Typeface
import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.HttpStatusCode
import io.ktor.http.contentType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import mayckgomes.com.dateplan.domain.models.LoginRequestResult
import mayckgomes.com.dateplan.user.UserClass
import mayckgomes.com.dateplan.user.model.UserLoginRequest
import mayckgomes.com.dateplan.user.model.UserLoginResponse
import mayckgomes.com.dateplan.user.model.UserModel
import mayckgomes.com.dateplan.user.model.UserRegisterResponse
import mayckgomes.com.dateplan.user.repository.UserLoginRepository

open class ApiLoginUser: Api() {

    private val _resultado = MutableStateFlow(LoginRequestResult.None)
    val resultado = _resultado.asStateFlow()

    fun resultadoNone(){ _resultado.value = LoginRequestResult.None }
    fun resultadoFail(){ _resultado.value = LoginRequestResult.Fail }
    fun resultadoSucess(){ _resultado.value = LoginRequestResult.Sucess }
    fun resultadoNotFound(){ _resultado.value = LoginRequestResult.NotFound }


    suspend fun login(user: UserLoginRequest): UserLoginResponse? {

        try {

            resultadoNone()

            val request = client.post(url + "/login") {
                contentType(ContentType.Application.Json)
                setBody(user)
            }

            return when(request.status){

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

        } catch (e: Exception){

            resultadoFail()

            return null

        }

    }

}
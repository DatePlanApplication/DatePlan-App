package mayckgomes.com.dateplan.data.api

import androidx.compose.ui.text.font.Typeface
import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import mayckgomes.com.dateplan.user.UserClass
import mayckgomes.com.dateplan.user.model.UserLoginRequest
import mayckgomes.com.dateplan.user.model.UserLoginResponse
import mayckgomes.com.dateplan.user.model.UserModel
import mayckgomes.com.dateplan.user.model.UserRegisterResponse
import mayckgomes.com.dateplan.user.repository.UserLoginRepository

open class ApiLoginUser: Api() {

    suspend fun login(user: UserLoginRequest): UserLoginResponse? {

        try {

            val request = client.post(url+"/login") {
                contentType(ContentType.Application.Json)
                setBody(user)
            }.body<UserLoginResponse>()

            return request

        } catch (e: Exception){

            return null

        }

    }

}
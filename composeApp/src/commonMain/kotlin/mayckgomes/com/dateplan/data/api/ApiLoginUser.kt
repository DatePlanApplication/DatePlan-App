package mayckgomes.com.dateplan.data.api

import androidx.compose.ui.text.font.Typeface
import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.contentType
import mayckgomes.com.dateplan.user.UserClass
import mayckgomes.com.dateplan.user.model.UserLoginRequest
import mayckgomes.com.dateplan.user.model.UserLoginResponse
import mayckgomes.com.dateplan.user.model.UserModel
import mayckgomes.com.dateplan.user.repository.UserLoginRepository

class ApiLoginUser(
    private val userLoginRepository: UserLoginRepository,
    private val user: UserClass
): Api() {

    suspend fun login() {



    }

}
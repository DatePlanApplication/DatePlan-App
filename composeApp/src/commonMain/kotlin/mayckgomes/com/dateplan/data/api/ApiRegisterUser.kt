package mayckgomes.com.dateplan.data.api

import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import mayckgomes.com.dateplan.user.UserClass
import mayckgomes.com.dateplan.user.model.UserRegisterRequest
import mayckgomes.com.dateplan.user.model.UserRegisterResponse

class ApiRegisterUser: Api() {

    suspend fun registerUser(user: UserRegisterRequest): UserRegisterResponse? {

        try {

            val request = client.post(url+"/register") {
                contentType(ContentType.Application.Json)
                setBody(user)
            }.body<UserRegisterResponse>()

            return request

        } catch (e: Exception){

            return null

        }
    }

}
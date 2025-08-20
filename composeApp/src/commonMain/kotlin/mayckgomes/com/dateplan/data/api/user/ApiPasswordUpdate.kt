package mayckgomes.com.dateplan.data.api.user

import io.ktor.client.request.headers
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.contentType
import mayckgomes.com.dateplan.data.api.Api
import mayckgomes.com.dateplan.user.model.UserNameUpdate
import mayckgomes.com.dateplan.user.model.UserPasswordUpdate

class ApiPasswordUpdate: Api(){

    suspend fun updatePassword(id: Int, newPassword: String, token: String){

        client.post(url+"/novaSenha") {

            headers {
                append(HttpHeaders.Authorization, "Bearer $token")
            }

            contentType(ContentType.Application.Json)
            setBody(
                UserPasswordUpdate(
                    id = id,
                    senha = newPassword
                )
            )

        }

    }

}
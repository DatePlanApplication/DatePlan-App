package mayckgomes.com.dateplan.data.api.user

import io.ktor.client.request.get
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.contentType
import io.ktor.http.headers
import mayckgomes.com.dateplan.data.api.Api
import mayckgomes.com.dateplan.user.model.UserTokenNotification

class ApiNotificationToken: Api() {

    suspend fun sendNewToken(userId: Int, tokenNotification: String){

        client.get(url+"/novoToken"){

            contentType(ContentType.Application.Json)

            setBody(UserTokenNotification(userId,tokenNotification))

        }

    }

}
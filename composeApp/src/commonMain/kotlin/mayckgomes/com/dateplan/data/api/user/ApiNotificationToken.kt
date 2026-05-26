package mayckgomes.com.dateplan.data.api.user

import io.ktor.client.request.patch
import io.ktor.client.request.setBody
import mayckgomes.com.dateplan.data.api.Api
import mayckgomes.com.dateplan.domain.models.user.UserTokenNotification

class ApiNotificationToken: Api() {

    suspend fun sendNewToken(tokenNotification: String){

        authClient.patch("/users/updateNotificationToken"){
            setBody(UserTokenNotification(tokenNotification))

        }

    }

}
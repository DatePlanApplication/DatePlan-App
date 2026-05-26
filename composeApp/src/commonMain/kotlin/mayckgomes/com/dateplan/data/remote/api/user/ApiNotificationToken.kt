package mayckgomes.com.dateplan.data.remote.api.user

import io.ktor.client.request.patch
import io.ktor.client.request.setBody
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.domain.models.user.UserTokenNotification

class ApiNotificationToken: mayckgomes.com.dateplan.data.remote.api.Api() {

    suspend fun sendNewToken(tokenNotification: String){

        _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.Api.authClient.patch("/users/updateNotificationToken"){
            setBody(UserTokenNotification(tokenNotification))

        }

    }

}
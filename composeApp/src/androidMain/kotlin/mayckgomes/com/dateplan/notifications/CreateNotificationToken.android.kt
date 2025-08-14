package mayckgomes.com.dateplan.notifications

import com.google.firebase.messaging.FirebaseMessaging
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.data.api.user.ApiNotificationToken


actual suspend fun CreateNotificationToken(id: Int) {

    val api = ApiNotificationToken()

    FirebaseMessaging.getInstance().token
        .addOnCompleteListener { task ->

            CoroutineScope(Dispatchers.IO).launch {
                api.sendNewToken(id,task.result)
            }

        }

}
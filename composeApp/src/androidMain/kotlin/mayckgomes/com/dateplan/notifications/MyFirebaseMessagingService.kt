package mayckgomes.com.dateplan.notifications

import android.Manifest
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.annotation.RequiresPermission
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import mayckgomes.com.dateplan.components.notifications.CreateCompromissoUpdateNotification


class MyFirebaseMessagingService() : FirebaseMessagingService(){

    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onMessageReceived(remoteMessage: RemoteMessage) {
        super.onMessageReceived(remoteMessage)

        remoteMessage.notification?.let {
            val title = it.title
            val body = it.body

            CreateCompromissoUpdateNotification(applicationContext,title!!, body!!)
        }
    }

}
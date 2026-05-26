package mayckgomes.com.dateplan.core.utils

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.runtime.Composable
import org.koin.compose.koinInject

@Composable
actual fun OpenUrl(url: String) {

    val context: Context = koinInject()

    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    context.startActivity(intent)

}
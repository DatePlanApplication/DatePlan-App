package mayckgomes.com.dateplan.core.utils

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import platform.Foundation.NSURL
import platform.UIKit.UIApplication

@Composable
actual fun OpenUrl(url: String) {

    // LaunchedEffect: abre uma vez por entrada na composição, não a cada recomposição.
    LaunchedEffect(url) {
        val nsUrl = NSURL.URLWithString(url)
        if (nsUrl != null) {
            // openURL(_:) de 1 argumento é depreciado e falha em iOS recentes.
            UIApplication.sharedApplication.openURL(
                url = nsUrl,
                options = emptyMap<Any?, Any>(),
                completionHandler = null
            )
        }
    }

}

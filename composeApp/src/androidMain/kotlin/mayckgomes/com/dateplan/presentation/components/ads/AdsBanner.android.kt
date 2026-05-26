package mayckgomes.com.dateplan.presentation.components.ads

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.viewinterop.AndroidView
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdView
import com.google.firebase.BuildConfig

@Composable
actual fun AdsBanner(
    idAndroid: String?,
    idIos: String?,
    modifier: Modifier
) {

    val context = LocalContext.current

    val width = with(LocalDensity.current) {
        LocalWindowInfo.current
            .containerSize
            .width
            .toDp()
            .value
            .toInt()
    }

    val adView = remember {

        AdView(context).apply {

            if (BuildConfig.DEBUG) {
                adUnitId = "ca-app-pub-3940256099942544/6300978111"
            } else {
                adUnitId = idAndroid!!
            }

            setAdSize(
                AdSize.getInlineAdaptiveBannerAdSize(
                    width,
                    60
                )
            )

            loadAd(
                AdRequest.Builder().build()
            )
        }
    }

    AndroidView(
        factory = {
            adView
        }
    )

}
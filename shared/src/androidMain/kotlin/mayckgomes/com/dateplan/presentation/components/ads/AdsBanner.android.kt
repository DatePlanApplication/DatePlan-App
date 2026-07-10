package mayckgomes.com.dateplan.presentation.components.ads

import android.annotation.SuppressLint
import android.util.Log
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import com.google.android.gms.ads.AdListener
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.LoadAdError
import mayckgomes.com.dateplan.core.utils.AppConfig
import org.koin.compose.koinInject

private const val TEST_BANNER_ID = "ca-app-pub-3940256099942544/6300978111"

@SuppressLint("MissingPermission")
@Composable
actual fun AdsBanner(
    idAndroid: String?,
    idIos: String?,
    modifier: Modifier
) {

    BoxWithConstraints(
        modifier = modifier
    ) {

        val context = LocalContext.current

        // Converte corretamente para Int após arredondar — evita truncamento incorreto
        val widthDp = maxWidth.value.toInt()

        var adView by remember { mutableStateOf<AdView?>(null) }

        val isDebug = koinInject<AppConfig>().isDebug

        val adUnitId = if (isDebug) {
            TEST_BANNER_ID
        } else {
            idAndroid ?: return@BoxWithConstraints
        }


        // DisposableEffect garante que destroy() seja chamado ao sair da composição
        DisposableEffect(adUnitId) {

            val view = AdView(context).apply {

                setAdSize(AdSize.getInlineAdaptiveBannerAdSize(widthDp, 60))

                adListener = object : AdListener() {
                    override fun onAdFailedToLoad(error: LoadAdError) {
                        // Loga o erro sem crashar — útil para depurar em produção
                        Log.w(
                            "AdsBanner",
                            "Falha ao carregar anúncio [${error.code}]: ${error.message}"
                        )
                    }
                }
                loadAd(AdRequest.Builder().build())
            }
            adView = view

            onDispose {
                view.destroy()
                adView = null
            }
        }

        adView?.let { view ->
            AndroidView(
                modifier = modifier,
                factory = { view }
            )
        }

    }

}
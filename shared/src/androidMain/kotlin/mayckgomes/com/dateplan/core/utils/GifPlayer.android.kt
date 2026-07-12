package mayckgomes.com.dateplan.core.utils

import android.os.Build
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import coil.compose.AsyncImage
import coil.decode.GifDecoder
import coil.decode.ImageDecoderDecoder
import coil.request.ImageRequest
import dateplan.shared.generated.resources.Res
import org.jetbrains.compose.resources.ExperimentalResourceApi

/**
 * Res.drawable.loading é do tipo DrawableResource (compose-resources) — o Coil
 * não sabe interpretar esse tipo diretamente como `data()`, então o
 * AsyncImage ficava sem carregar nada (área em branco, sem erro visível).
 * A correção é ler os bytes do recurso via Res.readBytes (API estável do
 * compose-resources) e entregar isso ao Coil, que consome ByteArray nativamente.
 */
@OptIn(ExperimentalResourceApi::class)
@Composable
actual fun GifPlayer(modifier: Modifier) {

    val context = LocalContext.current

    val gifBytes by produceState<ByteArray?>(initialValue = null) {
        value = Res.readBytes("drawable/loading.gif")
    }

    gifBytes?.let { bytes ->
        AsyncImage(
            modifier = modifier,
            model = ImageRequest.Builder(context)
                .data(bytes)
                .decoderFactory(
                    if (Build.VERSION.SDK_INT >= 28)
                        ImageDecoderDecoder.Factory()
                    else
                        GifDecoder.Factory()
                )
                .build(),
            contentDescription = null
        )
    }

}
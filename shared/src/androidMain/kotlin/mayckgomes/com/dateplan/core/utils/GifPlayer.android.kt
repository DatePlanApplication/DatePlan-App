package mayckgomes.com.dateplan.core.utils

import android.os.Build
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import coil.compose.AsyncImage
import coil.decode.GifDecoder
import coil.decode.ImageDecoderDecoder
import coil.request.ImageRequest
import dateplan.shared.generated.resources.Res
import dateplan.shared.generated.resources.loading

@Composable
actual fun GifPlayer(modifier: Modifier) {

    val context = LocalContext.current

    AsyncImage(
        modifier = modifier,
        model = ImageRequest.Builder(context)
            .data(Res.drawable.loading)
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
package mayckgomes.com.dateplan.core.utils

import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.toComposeImageBitmap
import dateplan.shared.generated.resources.Res
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.skia.Bitmap
import org.jetbrains.skia.Codec
import org.jetbrains.skia.Data
import org.jetbrains.skia.Image as SkiaImage

/**
 * GIF animado no iOS sem dependência extra (o Coil usado no Android é só Android):
 * decodifica com o Codec do Skia, um quadro por vez (o loading.gif tem 640x640
 * e ~100 quadros; decodificar todos de uma vez ocuparia ~170 MB).
 */
@OptIn(ExperimentalResourceApi::class)
@Composable
actual fun GifPlayer(modifier: Modifier) {

    var frame by remember { mutableStateOf<ImageBitmap?>(null) }

    LaunchedEffect(Unit) {
        val bytes = Res.readBytes("drawable/loading.gif")
        val codec = Codec.makeFromData(Data.makeFromBytes(bytes))
        val bitmap = Bitmap().apply { allocPixels(codec.imageInfo) }
        val durations = codec.framesInfo.map { it.duration }
        val count = codec.frameCount
        val shown = ArrayDeque<SkiaImage>()

        try {
            var index = 0
            while (true) {
                withContext(Dispatchers.Default) { codec.readPixels(bitmap, index) }

                val image = SkiaImage.makeFromBitmap(bitmap)
                frame = image.toComposeImageBitmap()
                shown.addLast(image)
                // libera o quadro de 2 passos atrás (já saiu da tela há um ciclo inteiro)
                if (shown.size > 2) shown.removeFirst().close()

                val duration = durations.getOrElse(index) { 100 }
                delay(if (duration <= 0) 100L else duration.toLong())
                index = (index + 1) % count
            }
        } finally {
            shown.forEach { it.close() }
            codec.close()
            bitmap.close()
        }
    }

    frame?.let { Image(bitmap = it, contentDescription = null, modifier = modifier) }

}

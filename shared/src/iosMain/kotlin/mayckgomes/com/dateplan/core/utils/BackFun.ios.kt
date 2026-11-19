package mayckgomes.com.dateplan.core.utils

import androidx.compose.runtime.Composable
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.backhandler.BackHandler

/**
 * Antes chamava back() direto na composição, o que disparava o callback assim
 * que a tela abria (ex.: o diálogo "descartar alterações" aparecia sozinho).
 * Agora registra um BackHandler, que reage ao gesto de voltar (swipe da borda).
 */
@OptIn(ExperimentalComposeUiApi::class)
@Composable
actual fun BackAction(
    back: () -> Unit
) {

    BackHandler(enabled = true) {
        back()
    }

}

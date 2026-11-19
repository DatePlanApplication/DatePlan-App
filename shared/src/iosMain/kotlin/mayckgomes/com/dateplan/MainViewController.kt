package mayckgomes.com.dateplan

import androidx.compose.ui.window.ComposeUIViewController
import mayckgomes.com.dateplan.di.initKoin
import platform.UIKit.UIViewController

// Antes o Koin nunca era iniciado no iOS e o app fechava ao abrir a primeira tela (koinInject).
fun MainViewController(): UIViewController {
    initKoin()
    return ComposeUIViewController { App() }
}

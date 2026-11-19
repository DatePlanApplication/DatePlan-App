package mayckgomes.com.dateplan.core.utils

import org.koin.core.component.KoinComponent

actual class UpdateWidget : KoinComponent {
    actual fun update() {
        // Sem widget no iOS: exigiria uma extensão WidgetKit em Swift (fora do módulo shared).
    }
}

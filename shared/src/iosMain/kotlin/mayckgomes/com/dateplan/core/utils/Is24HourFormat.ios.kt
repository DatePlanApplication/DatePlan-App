package mayckgomes.com.dateplan.core.utils

import platform.Foundation.NSDateFormatter
import platform.Foundation.NSLocale
import platform.Foundation.currentLocale

/**
 * O template "j" devolve o padrão de hora preferido pelo usuário (inclui a
 * opção "Formato 24 horas" do iOS). Se o padrão não tem o marcador AM/PM ("a"),
 * o formato é 24h. Textos entre aspas simples são literais e são ignorados.
 */
actual fun is24HourFormat(): Boolean {
    val pattern = NSDateFormatter.dateFormatFromTemplate(
        tmplate = "j",
        options = 0u,
        locale = NSLocale.currentLocale
    ) ?: return false

    return !pattern.replace(Regex("'[^']*'"), "").contains("a")
}

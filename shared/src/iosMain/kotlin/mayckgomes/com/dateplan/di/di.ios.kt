package mayckgomes.com.dateplan.di

import eu.anifantakis.lib.ksafe.KSafe
import mayckgomes.com.dateplan.core.error.errorReport.ErrorReport
import mayckgomes.com.dateplan.core.utils.AppConfig
import mayckgomes.com.dateplan.core.utils.GetVersion
import mayckgomes.com.dateplan.core.utils.GetVersionIOS
import mayckgomes.com.dateplan.data.local.sqldelight.DriverFactory
import mayckgomes.com.dateplan.domain.useCases.google.GoogleAuthCredentials
import org.koin.core.module.Module
import org.koin.dsl.module
import platform.Foundation.NSBundle
import kotlin.experimental.ExperimentalNativeApi

/** Lê uma chave do Info.plist (preenchida pelo Config.xcconfig); ignora "$(VAR)" não resolvido. */
private fun plistString(key: String): String? =
    (NSBundle.mainBundle.objectForInfoDictionaryKey(key) as? String)
        ?.takeIf { it.isNotBlank() && !it.startsWith("$(") }

@OptIn(ExperimentalNativeApi::class)
actual val platafromModules: Module = module {

    single { DriverFactory() }
    single { KSafe() }
    single<GetVersion> { GetVersionIOS() }
    single { ErrorReport() }
    single { GoogleAuthCredentials() }
    single {
        AppConfig(
            isDebug = Platform.isDebugBinary,
            idWebClient = plistString("GOOGLE_WEB_CLIENT_ID") ?: "",
            // Simulador acessa o backend local via localhost; defina API_BASE_URL no Config.xcconfig para outro.
            apiBaseUrl = plistString("API_BASE_URL") ?: "http://localhost:8080"
        )
    }
}

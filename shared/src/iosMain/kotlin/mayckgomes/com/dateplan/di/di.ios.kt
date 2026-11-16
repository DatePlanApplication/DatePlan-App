package mayckgomes.com.dateplan.di

import eu.anifantakis.lib.ksafe.KSafe
import mayckgomes.com.dateplan.core.error.errorReport.ErrorReport
import mayckgomes.com.dateplan.core.utils.AppConfig
import mayckgomes.com.dateplan.core.utils.GetVersion
import mayckgomes.com.dateplan.core.utils.GetVersionIOS
import mayckgomes.com.dateplan.data.local.sqldelight.DriverFactory
import org.koin.core.module.Module
import org.koin.dsl.module

actual val platafromModules: Module = module {

    single { DriverFactory() }
    single { KSafe() }
    single<GetVersion> { GetVersionIOS() }
    single { ErrorReport() }
    // iOS ainda é experimental: configuração mínima apontando para um backend local.
    single { AppConfig(isDebug = true, idWebClient = "", apiBaseUrl = "http://localhost:8080") }
}
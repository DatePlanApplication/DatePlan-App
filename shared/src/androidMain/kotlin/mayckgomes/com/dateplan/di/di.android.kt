package mayckgomes.com.dateplan.di

import eu.anifantakis.lib.ksafe.KSafe
import mayckgomes.com.dateplan.core.error.errorReport.ErrorReport
import mayckgomes.com.dateplan.data.local.sqldelight.DriverFactory
import mayckgomes.com.dateplan.domain.useCases.google.GoogleAuthCredentials
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

actual val platafromModules = module {

    single { DriverFactory() }
    single { KSafe(androidContext()) }
    single { ErrorReport() }
    single { GoogleAuthCredentials() }

}
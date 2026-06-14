package mayckgomes.com.dateplan.di

import eu.anifantakis.lib.ksafe.KSafe
import mayckgomes.com.dateplan.core.error.errorReport.ErrorReport
import mayckgomes.com.dateplan.core.utils.GetVersion
import mayckgomes.com.dateplan.core.utils.GetVersionAndroid
import mayckgomes.com.dateplan.data.local.sqldelight.DriverFactory
import mayckgomes.com.dateplan.domain.useCases.google.GoogleAuthCredentials
import mayckgomes.com.dateplan.domain.useCases.compromissos.ScheduleDatesAndroid
import mayckgomes.com.dateplan.domain.useCases.dates.ScheduleDatesInterface
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

actual val platafromModules = module {

    single { DriverFactory() }
    single { KSafe(androidContext()) }
    single<GetVersion> { GetVersionAndroid() }
    single<ScheduleDatesInterface> { ScheduleDatesAndroid(get(), get(), androidContext()) }
    single { ErrorReport() }
    single { GoogleAuthCredentials() }

}
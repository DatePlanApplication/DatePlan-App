package mayckgomes.com.dateplan.di

import eu.anifantakis.lib.ksafe.KSafe
import mayckgomes.com.dateplan.data.repository.sqldelight.DriverFactory
import mayckgomes.com.dateplan.domain.compromissos.ScheduleDatesAndroid
import mayckgomes.com.dateplan.domain.useCases.dates.ScheduleDatesInterface
import mayckgomes.com.dateplan.utils.GetVersion
import mayckgomes.com.dateplan.utils.GetVersionAndroid
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

actual val platafromModules = module {

    single { DriverFactory() }
    single { KSafe(androidContext()) }
    single<GetVersion> { GetVersionAndroid(androidContext()) }
    single<ScheduleDatesInterface> { ScheduleDatesAndroid(get(),get(),androidContext()) }

}
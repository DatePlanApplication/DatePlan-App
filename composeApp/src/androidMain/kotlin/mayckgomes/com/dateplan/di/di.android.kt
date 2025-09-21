package mayckgomes.com.dateplan.di

import eu.anifantakis.lib.ksafe.KSafe
import mayckgomes.com.dateplan.data.repository.dataStore.createDataStoreAndroid
import mayckgomes.com.dateplan.data.repository.sqldelight.DriverFactory
import mayckgomes.com.dateplan.domain.compromissos.ScheduleCompromissosAndroid
import mayckgomes.com.dateplan.domain.useCases.compromissos.ScheduleCompromissosInterface
import mayckgomes.com.dateplan.utils.GetVersion
import mayckgomes.com.dateplan.utils.GetVersionAndroid
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

actual val platafromModules = module {

    single { createDataStoreAndroid(get()) }
    single { DriverFactory() }
    single<GetVersion> { GetVersionAndroid(androidContext()) }
    single { KSafe(androidContext()) }
    single<ScheduleCompromissosInterface> { ScheduleCompromissosAndroid(get(),get(),androidContext()) }

}
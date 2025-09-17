package mayckgomes.com.dateplan.di

import eu.anifantakis.lib.ksafe.KSafe
import mayckgomes.com.dateplan.data.repository.createDataStoreIOS
import mayckgomes.com.dateplan.data.repository.sqldelight.DriverFactory
import mayckgomes.com.dateplan.utils.GetVersion
import mayckgomes.com.dateplan.utils.GetVersionIOS
import org.koin.core.module.Module
import org.koin.dsl.module

actual val platafromModules: Module = module {

    single { createDataStoreIOS() }
    single { DriverFactory() }
    single<GetVersion> { GetVersionIOS() }
    single { KSafe() }

}
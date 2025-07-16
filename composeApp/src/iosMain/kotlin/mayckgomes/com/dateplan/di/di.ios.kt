package mayckgomes.com.dateplan.di

import mayckgomes.com.dateplan.data.repository.createDataStoreIOS
import org.koin.core.module.Module
import org.koin.dsl.module

actual val platafromModules: Module = module {

    single { createDataStoreIOS() }

}
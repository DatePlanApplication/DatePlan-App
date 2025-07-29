package mayckgomes.com.dateplan.di

import mayckgomes.com.dateplan.data.repository.dataStore.createDataStoreAndroid
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

actual val platafromModules = module {

    single { createDataStoreAndroid(get()) }

}
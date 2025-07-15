package mayckgomes.com.dateplan.di

import org.koin.core.module.Module
import org.koin.dsl.KoinConfiguration
import org.koin.dsl.module

expect val platafromModules: Module

val commonModules = module {  }

fun koinConfig(): KoinConfiguration {

    return KoinConfiguration{

        modules(platafromModules, commonModules)

    }

}

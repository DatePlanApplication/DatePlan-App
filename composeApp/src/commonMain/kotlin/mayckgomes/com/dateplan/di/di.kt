package mayckgomes.com.dateplan.di


import androidx.lifecycle.viewmodel.compose.viewModel
import mayckgomes.com.dateplan.data.api.ApiLoginUser
import mayckgomes.com.dateplan.data.api.ApiRegisterUser
import mayckgomes.com.dateplan.presentation.register.RegisterViewmodel
import mayckgomes.com.dateplan.user.UserClass
import mayckgomes.com.dateplan.user.repository.UserLoginRepository
import org.koin.core.module.Module
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.KoinConfiguration
import org.koin.dsl.module

expect val platafromModules: Module

val commonModules = module {

    viewModel { RegisterViewmodel(get(), get()) }

    single { UserClass() }

    single { UserLoginRepository(get(), get()) }

    single { ApiLoginUser(get(), get()) }
    single { ApiRegisterUser(get()) }

}

fun koinConfig(): KoinConfiguration {

    return KoinConfiguration{

        modules(platafromModules, commonModules)

    }

}

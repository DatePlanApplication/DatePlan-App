package mayckgomes.com.dateplan.di


import androidx.lifecycle.viewmodel.compose.viewModel
import mayckgomes.com.dateplan.data.api.ApiLoginUpdate
import mayckgomes.com.dateplan.data.api.ApiLoginUser
import mayckgomes.com.dateplan.data.api.ApiRegisterUser
import mayckgomes.com.dateplan.domain.useCases.LoginUpdateUser
import mayckgomes.com.dateplan.domain.useCases.LoginUser
import mayckgomes.com.dateplan.domain.useCases.RegisterUser
import mayckgomes.com.dateplan.presentation.home.HomeViewmodel
import mayckgomes.com.dateplan.presentation.login.LoginViewmodel
import mayckgomes.com.dateplan.presentation.profile.ProfileViewmodel
import mayckgomes.com.dateplan.presentation.register.RegisterViewmodel
import mayckgomes.com.dateplan.presentation.splash.SplashViewmodel
import mayckgomes.com.dateplan.user.UserClass
import mayckgomes.com.dateplan.user.repository.UserLoginRepository
import org.koin.core.module.Module
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.KoinConfiguration
import org.koin.dsl.module

expect val platafromModules: Module

val commonModules = module {

    viewModel { SplashViewmodel(get(), get()) }
    viewModel { RegisterViewmodel(get()) }
    viewModel { LoginViewmodel(get()) }
    viewModel { HomeViewmodel() }
    viewModel { ProfileViewmodel(get()) }

    single { UserClass(get()) }

    single { UserLoginRepository(get()) }

    single { LoginUser(get(),get()) }
    single { RegisterUser(get(),get()) }
    single { LoginUpdateUser(get(),get()) }

    single { ApiLoginUser() }
    single { ApiRegisterUser() }
    single { ApiLoginUpdate() }

}

fun koinConfig(): KoinConfiguration {

    return KoinConfiguration{

        modules(platafromModules, commonModules)

    }

}

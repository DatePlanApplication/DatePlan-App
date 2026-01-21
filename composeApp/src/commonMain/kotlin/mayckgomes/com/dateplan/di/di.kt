package mayckgomes.com.dateplan.di

import mayckgomes.com.dateplan.data.api.compromisso.ApiCompromissos
import mayckgomes.com.dateplan.data.api.login.ApiAutoLogin
import mayckgomes.com.dateplan.data.api.login.ApiLoginUser
import mayckgomes.com.dateplan.data.api.memories.ApiMemories
import mayckgomes.com.dateplan.data.api.network.ApiVerifyNetwork
import mayckgomes.com.dateplan.data.api.pedidos.ApiPedidos
import mayckgomes.com.dateplan.data.api.register.ApiRegisterUser
import mayckgomes.com.dateplan.data.api.relacionamento.ApiRelacionamento
import mayckgomes.com.dateplan.data.api.user.ApiDeleteUser
import mayckgomes.com.dateplan.data.api.user.ApiNameUpdate
import mayckgomes.com.dateplan.data.api.user.ApiNotificationToken
import mayckgomes.com.dateplan.data.api.user.ApiPasswordUpdate
import mayckgomes.com.dateplan.domain.repository.CompromissosDataBase
import mayckgomes.com.dateplan.domain.repository.MemoriesDatabase
import mayckgomes.com.dateplan.domain.repository.RelacionamentoDataBase
import mayckgomes.com.dateplan.domain.repository.ScheduledCompromissosDataBase
import mayckgomes.com.dateplan.domain.repository.ThemeRepository
import mayckgomes.com.dateplan.domain.repository.UserDataBase
import mayckgomes.com.dateplan.domain.repository.UserLoginRepository
import mayckgomes.com.dateplan.domain.repository.UserTimeNotification
import mayckgomes.com.dateplan.domain.useCases.compromissos.ActualCompromisso
import mayckgomes.com.dateplan.domain.useCases.compromissos.CreateCompromissos
import mayckgomes.com.dateplan.domain.useCases.compromissos.DeleteAlarmCompromisso
import mayckgomes.com.dateplan.domain.useCases.compromissos.DeleteCompromissos
import mayckgomes.com.dateplan.domain.useCases.compromissos.EditCompromissos
import mayckgomes.com.dateplan.domain.useCases.compromissos.GetCompromissos
import mayckgomes.com.dateplan.domain.useCases.compromissos.VerifyCompromisso
import mayckgomes.com.dateplan.domain.useCases.login.AutoLoginUser
import mayckgomes.com.dateplan.domain.useCases.login.LoginUser
import mayckgomes.com.dateplan.domain.useCases.memories.ActualMemory
import mayckgomes.com.dateplan.domain.useCases.memories.CreateMemories
import mayckgomes.com.dateplan.domain.useCases.memories.DeleteMemories
import mayckgomes.com.dateplan.domain.useCases.memories.EditMemories
import mayckgomes.com.dateplan.domain.useCases.memories.GetMemories
import mayckgomes.com.dateplan.domain.useCases.network.VerifyNetworkUser
import mayckgomes.com.dateplan.domain.useCases.notifications.NotificationsManager
import mayckgomes.com.dateplan.domain.useCases.pedidos.AcceptPedido
import mayckgomes.com.dateplan.domain.useCases.pedidos.DeclinePedido
import mayckgomes.com.dateplan.domain.useCases.pedidos.GetPedidos
import mayckgomes.com.dateplan.domain.useCases.pedidos.RequestPedido
import mayckgomes.com.dateplan.domain.useCases.register.RegisterUser
import mayckgomes.com.dateplan.domain.useCases.relacionamento.DeleteRelacionamento
import mayckgomes.com.dateplan.domain.useCases.relacionamento.EditInitialDayRelacionamento
import mayckgomes.com.dateplan.domain.useCases.relacionamento.GetRelacionamento
import mayckgomes.com.dateplan.domain.useCases.relacionamento.VerifyRelacionamento
import mayckgomes.com.dateplan.domain.useCases.screens.NetworkScreens
import mayckgomes.com.dateplan.domain.useCases.screens.SyncScreens
import mayckgomes.com.dateplan.domain.useCases.user.DeleteUser
import mayckgomes.com.dateplan.domain.useCases.user.NameUpdateUser
import mayckgomes.com.dateplan.domain.useCases.user.PasswordUpdateUser
import mayckgomes.com.dateplan.domain.useCases.user.SaveUser
import mayckgomes.com.dateplan.presentation.acceptInvites.AcceptInvitesViewmodel
import mayckgomes.com.dateplan.presentation.dates.DatesViewmodel
import mayckgomes.com.dateplan.presentation.home.HomeViewmodel
import mayckgomes.com.dateplan.presentation.login.LoginViewmodel
import mayckgomes.com.dateplan.presentation.main.MainScreenViewmodel
import mayckgomes.com.dateplan.presentation.memories.MemoriesViewmodel
import mayckgomes.com.dateplan.presentation.profile.ProfileViewmodel
import mayckgomes.com.dateplan.presentation.register.RegisterViewmodel
import mayckgomes.com.dateplan.presentation.relationship.RelationshipViewmodel
import mayckgomes.com.dateplan.presentation.sendInvites.SendInvitesViewmodel
import mayckgomes.com.dateplan.presentation.settings.changePassword.ChangePasswordViewmodel
import mayckgomes.com.dateplan.presentation.settings.editName.EditNameViewmodel
import mayckgomes.com.dateplan.presentation.settings.notifications.NotificationsViewmodel
import mayckgomes.com.dateplan.presentation.settings.theme.ThemeViewmodel
import mayckgomes.com.dateplan.presentation.splash.SplashViewmodel
import mayckgomes.com.dateplan.user.SessionManager
import mayckgomes.com.dateplan.user.UserName
import mayckgomes.com.dateplan.user.UserRelacionamento
import org.koin.core.module.Module
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

expect val platafromModules: Module

val commonModules = module {


    viewModel { SplashViewmodel(get(), get(), get(), get(), get()) }
    viewModel { RegisterViewmodel(get()) }
    viewModel { LoginViewmodel(get()) }

    // home e profile são declarados singletons para a inicialização na main ocorrer na mesma instancia
    single { HomeViewmodel(
        get(),
        get(),
        get(),
        get(),
        get(),
        get()
        )
    }
    single {
        RelationshipViewmodel(
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get())
    }
    // é singleton pq é inicializado antes que a tela seja carregada
    single { ThemeViewmodel(get()) }
    viewModel { DatesViewmodel(
        get(),
        get(),
        get(),
        get(),
        get(),
        get(),
        get(),
        get()
    ) }
    viewModel {
        MemoriesViewmodel(
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get()
        )
    }
    viewModel { ProfileViewmodel(get(), get(), get(), get(), get()) }
    viewModel { SendInvitesViewmodel(get(), get(), get()) }
    viewModel { MainScreenViewmodel(get(), get(),get(), get()) }
    viewModel { AcceptInvitesViewmodel(get(),get(),get(), get()) }
    viewModel { ChangePasswordViewmodel(get(),get()) }
    viewModel { EditNameViewmodel(get(), get()) }
    viewModel { NotificationsViewmodel(get(),get(),get()) }

    single { SessionManager() }
    single { UserRelacionamento(get(),get()) }
    single { UserName(get()) }

    single { UserLoginRepository() }
    single { ThemeRepository() }
    single { CompromissosDataBase(get()) }
    single { UserDataBase(get()) }
    single { RelacionamentoDataBase(get()) }
    single { MemoriesDatabase(get()) }
    single { ScheduledCompromissosDataBase(get()) }
    single { UserTimeNotification() }

    single { LoginUser(get(),get(),get()) }
    single { RegisterUser(get(),get(), get()) }
    single { AutoLoginUser(get(),get(), get()) }
    single { NameUpdateUser(get(),get(), get()) }
    single { PasswordUpdateUser(get(), get()) }
    single { SaveUser(get()) }
    single { DeleteUser(get(), get()) }

    single { SyncScreens(get(),get()) }
    single { NetworkScreens() }

    single { VerifyNetworkUser(get()) }

    single { ActualCompromisso() }
    single { GetCompromissos(get(), get()) }
    single { CreateCompromissos(get()) }
    single { EditCompromissos(get()) }
    single { DeleteCompromissos(get(),get(),get()) }
    single { DeleteAlarmCompromisso(get()) }
    single { VerifyCompromisso(get()) }

    single { DeleteRelacionamento(get(), get(), get()) }
    single { VerifyRelacionamento(get(), get()) }
    single { GetRelacionamento(get(),get(), get()) }
    single { EditInitialDayRelacionamento(get(), get(), get(),get()) }

    single { RequestPedido(get(), get()) }
    single { GetPedidos(get(),get()) }
    single { AcceptPedido(get(),get(),get(), get()) }
    single { DeclinePedido(get(),get()) }

    single { ActualMemory() }
    single { GetMemories(get(), get(), get()) }
    single { CreateMemories(get(), get()) }
    single { EditMemories(get(), get()) }
    single { DeleteMemories(get(), get()) }

    single { ApiLoginUser() }
    single { ApiRegisterUser() }
    single { ApiAutoLogin() }
    single { ApiCompromissos() }
    single { ApiRelacionamento() }
    single { ApiPedidos() }
    single { ApiNotificationToken() }
    single { ApiPasswordUpdate() }
    single { ApiNameUpdate() }
    single { ApiVerifyNetwork() }
    single { ApiDeleteUser() }
    single { ApiMemories() }

    single { NotificationsManager(get()) }

}

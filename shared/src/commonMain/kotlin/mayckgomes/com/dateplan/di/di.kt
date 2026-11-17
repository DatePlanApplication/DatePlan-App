package mayckgomes.com.dateplan.di

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.auth.Auth
import io.ktor.client.plugins.auth.providers.BearerTokens
import io.ktor.client.plugins.auth.providers.bearer
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.accept
import io.ktor.client.request.headers
import io.ktor.client.request.post
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.contentType
import io.ktor.http.encodedPath
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import mayckgomes.com.dateplan.core.error.errorDialogUsecase.ErrorDialogUseCase
import mayckgomes.com.dateplan.core.error.errorHandler.ErrorHandler
import mayckgomes.com.dateplan.core.network.NetworkStatusUseCase
import mayckgomes.com.dateplan.core.session.SessionManager
import mayckgomes.com.dateplan.core.utils.UpdateWidget
import mayckgomes.com.dateplan.data.remote.api.ApiAuthClient
import mayckgomes.com.dateplan.data.remote.api.ApiClient
import mayckgomes.com.dateplan.data.remote.api.auth.autologin.ApiAutoLogin
import mayckgomes.com.dateplan.data.remote.api.auth.googleLogin.ApiGoogleLogin
import mayckgomes.com.dateplan.data.remote.api.auth.login.ApiLoginUser
import mayckgomes.com.dateplan.data.remote.api.auth.register.ApiRegisterUser
import mayckgomes.com.dateplan.core.utils.AppConfig
import mayckgomes.com.dateplan.data.remote.api.dates.ApiCreateDate
import mayckgomes.com.dateplan.data.remote.api.dates.ApiDeleteDate
import mayckgomes.com.dateplan.data.remote.api.dates.ApiEditDate
import mayckgomes.com.dateplan.data.remote.api.dates.ApiGetDates
import mayckgomes.com.dateplan.data.remote.api.dates.ApiConvertToMemory
import mayckgomes.com.dateplan.data.remote.api.invites.ApiAcceptInvite
import mayckgomes.com.dateplan.data.remote.api.invites.ApiDeclineInvite
import mayckgomes.com.dateplan.data.remote.api.invites.ApiGetInvites
import mayckgomes.com.dateplan.data.remote.api.invites.ApiSendInvite
import mayckgomes.com.dateplan.data.remote.api.memories.ApiCreateMemories
import mayckgomes.com.dateplan.data.remote.api.memories.ApiDeleteMemories
import mayckgomes.com.dateplan.data.remote.api.memories.ApiEditMemories
import mayckgomes.com.dateplan.data.remote.api.memories.ApiGetMemories
import mayckgomes.com.dateplan.data.remote.api.network.ApiVerifyNetworkStatus
import mayckgomes.com.dateplan.data.remote.api.relationship.ApiDeleteRelationship
import mayckgomes.com.dateplan.data.remote.api.relationship.ApiEditRelationshipInitialDay
import mayckgomes.com.dateplan.data.remote.api.relationship.ApiGetRelationship
import mayckgomes.com.dateplan.data.remote.api.user.ApiDeleteUser
import mayckgomes.com.dateplan.data.remote.api.user.ApiLogoutUser
import mayckgomes.com.dateplan.data.remote.api.user.ApiNameUpdate
import mayckgomes.com.dateplan.data.remote.api.user.ApiNotificationToken
import mayckgomes.com.dateplan.data.remote.api.user.ApiPasswordUpdate
import mayckgomes.com.dateplan.data.remote.api.user.ApiUpdatePolicyPrivacy
import mayckgomes.com.dateplan.data.remote.api.user.ApiUpdateTermsOfUse
import mayckgomes.com.dateplan.domain.models.auth.login.UserRefreshTokenResponse
import mayckgomes.com.dateplan.domain.repository.DatesDataBase
import mayckgomes.com.dateplan.domain.repository.MemoriesDatabase
import mayckgomes.com.dateplan.domain.repository.RelationshipDataBase
import mayckgomes.com.dateplan.domain.repository.ScheduledDateDataBase
import mayckgomes.com.dateplan.domain.repository.ThemeRepository
import mayckgomes.com.dateplan.domain.repository.UserDataBase
import mayckgomes.com.dateplan.domain.repository.UserLoginRepository
import mayckgomes.com.dateplan.domain.repository.UserTimeNotificationRepository
import mayckgomes.com.dateplan.domain.repository.WidgetRepository
import mayckgomes.com.dateplan.domain.useCases.auth.AutoLoginUser
import mayckgomes.com.dateplan.domain.useCases.auth.GoogleLoginUser
import mayckgomes.com.dateplan.domain.useCases.auth.LoginUser
import mayckgomes.com.dateplan.domain.useCases.auth.RegisterUser
import mayckgomes.com.dateplan.domain.useCases.dates.ActualDate
import mayckgomes.com.dateplan.domain.useCases.dates.ConvertDateToMemory
import mayckgomes.com.dateplan.domain.useCases.dates.CreateDates
import mayckgomes.com.dateplan.domain.useCases.dates.DeleteAlarmDate
import mayckgomes.com.dateplan.domain.useCases.dates.DeleteDate
import mayckgomes.com.dateplan.domain.useCases.dates.EditDates
import mayckgomes.com.dateplan.domain.useCases.dates.GetDates
import mayckgomes.com.dateplan.domain.useCases.dates.VerifyDate
import mayckgomes.com.dateplan.domain.useCases.invites.AcceptInvite
import mayckgomes.com.dateplan.domain.useCases.invites.DeclineInvite
import mayckgomes.com.dateplan.domain.useCases.invites.GetInvites
import mayckgomes.com.dateplan.domain.useCases.invites.SendInvite
import mayckgomes.com.dateplan.domain.useCases.memories.ActualMemory
import mayckgomes.com.dateplan.domain.useCases.memories.CreateMemories
import mayckgomes.com.dateplan.domain.useCases.memories.DeleteMemories
import mayckgomes.com.dateplan.domain.useCases.memories.EditMemories
import mayckgomes.com.dateplan.domain.useCases.memories.GetMemories
import mayckgomes.com.dateplan.domain.useCases.network.VerifyNetworkStatus
import mayckgomes.com.dateplan.domain.useCases.notifications.NotificationsManager
import mayckgomes.com.dateplan.domain.useCases.relationship.DeleteRelationship
import mayckgomes.com.dateplan.domain.useCases.relationship.EditRelationshipInitialDay
import mayckgomes.com.dateplan.domain.useCases.relationship.GetRelationship
import mayckgomes.com.dateplan.domain.useCases.screens.SyncScreens
import mayckgomes.com.dateplan.domain.useCases.user.DeleteUser
import mayckgomes.com.dateplan.domain.useCases.user.LogoutUser
import mayckgomes.com.dateplan.domain.useCases.user.NameUpdateUser
import mayckgomes.com.dateplan.domain.useCases.user.PasswordUpdateUser
import mayckgomes.com.dateplan.domain.useCases.user.SaveUser
import mayckgomes.com.dateplan.domain.useCases.user.UpdatePolicyPrivacy
import mayckgomes.com.dateplan.domain.useCases.user.UpdateTermsOfUse
import mayckgomes.com.dateplan.navgation.NavgationCallback
import mayckgomes.com.dateplan.presentation.screens.auth.login.LoginViewmodel
import mayckgomes.com.dateplan.presentation.screens.auth.register.RegisterViewmodel
import mayckgomes.com.dateplan.presentation.screens.dates.DatesViewmodel
import mayckgomes.com.dateplan.presentation.screens.invites.acceptInvites.AcceptInvitesViewmodel
import mayckgomes.com.dateplan.presentation.screens.invites.sendInvites.SendInvitesViewmodel
import mayckgomes.com.dateplan.presentation.screens.main.home.HomeViewmodel
import mayckgomes.com.dateplan.presentation.screens.main.main.MainScreenViewmodel
import mayckgomes.com.dateplan.presentation.screens.main.profile.aboutApp.AboutAppViewmodel
import mayckgomes.com.dateplan.presentation.screens.main.profile.profile.ProfileViewmodel
import mayckgomes.com.dateplan.presentation.screens.main.profile.settings.changePassword.ChangePasswordViewmodel
import mayckgomes.com.dateplan.presentation.screens.main.profile.settings.editName.EditNameViewmodel
import mayckgomes.com.dateplan.presentation.screens.main.profile.settings.notifications.NotificationsViewmodel
import mayckgomes.com.dateplan.presentation.screens.main.profile.settings.theme.ThemeViewmodel
import mayckgomes.com.dateplan.presentation.screens.main.relationship.RelationshipViewmodel
import mayckgomes.com.dateplan.presentation.screens.memories.MemoriesViewmodel
import mayckgomes.com.dateplan.presentation.screens.splash.SplashViewmodel
import org.koin.core.module.Module
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

expect val platafromModules: Module


val notificationManagerModules = module {

    single { NotificationsManager(get()) }

}


val screenManagerModules = module {

    single { SyncScreens(get(), get()) }
}


val viewmodelModules = module {

    viewModel {
        SplashViewmodel(
            get(),
            get(),
            get(),
            get(),
            get()
        )
    }
    viewModel {
        RegisterViewmodel(
            get()
        )
    }
    viewModel {
        LoginViewmodel(
            get(),
            get(),
            get()
        )
    }

    // home e profile são declarados singletons para a inicialização na main ocorrer na mesma instancia
    single {
        HomeViewmodel(
            get(),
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
            get()
        )
    }
    // é singleton pq é inicializado antes que a tela seja carregada
    single {
        ThemeViewmodel(
            get()
        )
    }
    viewModel {
        DatesViewmodel(
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get()
        )
    }
    viewModel {
        MemoriesViewmodel(
            get(),
            get(),
            get(),
            get(),
            get(),
            get()
        )
    }
    viewModel {
        ProfileViewmodel(
            get(),
            get(),
            get(),
            get(),
            get(),
            get()
        )
    }
    viewModel {
        SendInvitesViewmodel(
            get(),
            get(),
            get()
        )
    }
    viewModel {
        MainScreenViewmodel(
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get()
        )
    }
    // is single because preload data
    single {
        AcceptInvitesViewmodel(
            get(),
            get(),
            get(),
            get(),
            get()
        )
    }
    viewModel {
        ChangePasswordViewmodel(
            get(),
            get(),
            get()
        )
    }
    viewModel {
        EditNameViewmodel(
            get(),
            get(),
            get()
        )
    }
    viewModel {
        NotificationsViewmodel(
            get(),
            get(),
            get()
        )
    }
    viewModel {
        AboutAppViewmodel(
            get()
        )
    }

}


val dataBaseModules = module {

    single { UserLoginRepository(get()) }
    single { UserTimeNotificationRepository() }
    single { ThemeRepository() }
    single { WidgetRepository() }

    single { DatesDataBase(get()) }
    single { UserDataBase(get()) }
    single { RelationshipDataBase(get()) }
    single { MemoriesDatabase(get()) }
    single { ScheduledDateDataBase(get()) }

}


val userSessionModules = module {

    single { SessionManager() }

}


val userUseCasesModules = module {

    single { LoginUser(get(), get(), get()) }
    single { GoogleLoginUser(get(), get(), get()) }
    single { RegisterUser(get(), get(), get()) }
    single { AutoLoginUser(get(), get(), get()) }
    single { NameUpdateUser(get(), get()) }
    single { PasswordUpdateUser(get()) }
    single { SaveUser(get()) }
    single { DeleteUser(get(), get()) }
    single { LogoutUser(get(), get()) }
    single { UpdateTermsOfUse(get()) }
    single { UpdatePolicyPrivacy(get()) }

}


val dateUseCasesModules = module {

    single { ActualDate() }
    single { GetDates(get(), get(), get()) }
    single { CreateDates(get()) }
    single { EditDates(get()) }
    single { DeleteDate(get(), get()) }
    single { DeleteAlarmDate(get()) }
    single { VerifyDate(get()) }
    single { ConvertDateToMemory(get()) }

}


val relationshipUseCasesModules = module {

    single { DeleteRelationship(get(), get()) }
    single { GetRelationship(get(), get(), get(), get()) }
    single { EditRelationshipInitialDay(get(), get(), get(), get()) }


}


val inviteUseCasesModules = module {

    single { SendInvite(get()) }
    single { GetInvites(get()) }
    single { AcceptInvite(get(), get(), get()) }
    single { DeclineInvite(get()) }

}


val memoriesUseCasesModules = module {

    single { ActualMemory() }
    single { GetMemories(get(), get()) }
    single { CreateMemories(get()) }
    single { EditMemories(get()) }
    single { DeleteMemories(get()) }

}


val apiModules = module {

    val apiClients = module {

        single {
            ApiAuthClient(

                authClient = HttpClient(CIO) {

                val loginRepository: UserLoginRepository = get()

                val appConfig: AppConfig = get()

                val client = get<ApiClient>() .client

                expectSuccess = true

                install(ContentNegotiation) {
                    json(Json {
                        isLenient = true
                        ignoreUnknownKeys = true
                    })
                }

                install(HttpTimeout) {
                    // Sem connectTimeout o app esperava até o requestTimeout com o servidor fora do ar
                    connectTimeoutMillis = 10_000
                    requestTimeoutMillis = 60_000
                }

                install(Logging) {
                    logger = object : Logger {
                        override fun log(message: String) {
                            println(message)
                        }
                    }
                    level = if (appConfig.isDebug) LogLevel.HEADERS else LogLevel.NONE
                    sanitizeHeader { header -> header.equals(HttpHeaders.Authorization, ignoreCase = true) }
                }

                install(Auth) {

                    bearer {
                        // Quantas vezes tenta o refresh antes de desistir
                        sendWithoutRequest { request ->
                            request.url.encodedPath != "/auth/login" &&
                                    request.url.encodedPath != "/auth/register" &&
                                    request.url.encodedPath != "/auth/refreshToken"
                        }

                        loadTokens {

                            val tokens = loginRepository.getLoginData()

                            val access = tokens.accessToken
                            val refresh = tokens.refreshToken

                            BearerTokens(access, refresh)
                        }

                        refreshTokens {
                            try {

                                val refreshToken = loginRepository.getRefreshToken()

                                val response = client.post("/auth/refreshToken") {
                                    headers {
                                        append(HttpHeaders.Authorization, "Bearer $refreshToken")
                                    }
                                }
                                    .body<UserRefreshTokenResponse>()


                                loginRepository.saveLoginData(
                                    response.accessToken,
                                    response.refreshToken
                                )
                                BearerTokens(response.accessToken, response.refreshToken)

                            } catch (e: ClientRequestException) {

                                // Só encerra a sessão se o servidor rejeitou o refresh token.
                                // Falha de rede ou servidor fora do ar são propagadas e tratadas no safeRequest.
                                val code = e.response.status.value

                                if (code == 400 || code == 401 || code == 403) {
                                    NavgationCallback.callback?.invoke()
                                    null
                                } else {
                                    throw e
                                }
                            }
                        }
                    }
                }

                defaultRequest {

                    url(appConfig.apiBaseUrl)

                    contentType(ContentType.Application.Json)

                    accept(ContentType.Application.Json)

                }

            })
        }

        single {
            ApiClient(
                client = HttpClient(CIO) {

                val appConfig: AppConfig = get()

                expectSuccess = true

                install(ContentNegotiation) {
                    json(Json {
                        isLenient = true
                        ignoreUnknownKeys = true
                    })
                }

                install(HttpTimeout) {
                    // Sem connectTimeout o app esperava até o requestTimeout com o servidor fora do ar
                    connectTimeoutMillis = 10_000
                    requestTimeoutMillis = 60_000
                }

                install(Logging) {
                    logger = object : Logger {
                        override fun log(message: String) {
                            println(message)
                        }
                    }
                    level = if (appConfig.isDebug) LogLevel.HEADERS else LogLevel.NONE
                    sanitizeHeader { header -> header.equals(HttpHeaders.Authorization, ignoreCase = true) }
                }

                defaultRequest {

                    url(appConfig.apiBaseUrl)

                    contentType(ContentType.Application.Json)

                    accept(ContentType.Application.Json)

                }

            }
            )
        }

    }

    val dateApiModule = module {

        single { ApiGetDates() }
        single { ApiCreateDate() }
        single { ApiEditDate() }
        single { ApiDeleteDate() }
        single { ApiConvertToMemory() }

    }

    val loginApiModule = module {

        single { ApiLoginUser() }
        single { ApiAutoLogin() }
        single { ApiGoogleLogin() }

    }

    val registerApiModule = module {

        single { ApiRegisterUser() }

    }

    val memoriesApiModule = module {

        single { ApiDeleteMemories() }
        single { ApiGetMemories() }
        single { ApiCreateMemories() }
        single { ApiEditMemories() }

    }

    val relationshipApiModule = module {

        single { ApiGetRelationship() }
        single { ApiEditRelationshipInitialDay() }
        single { ApiDeleteRelationship() }

    }

    val inviteApiModule = module {

        single { ApiGetInvites() }
        single { ApiSendInvite() }
        single { ApiAcceptInvite() }
        single { ApiDeclineInvite() }

    }


    val userApiModule = module {

        single { ApiNotificationToken() }
        single { ApiPasswordUpdate() }
        single { ApiNameUpdate() }
        single { ApiDeleteUser() }
        single { ApiVerifyNetworkStatus() }
        single { ApiLogoutUser() }
        single { ApiUpdateTermsOfUse() }
        single { ApiUpdatePolicyPrivacy() }

    }

    includes(
        dateApiModule,
        loginApiModule,
        registerApiModule,
        memoriesApiModule,
        relationshipApiModule,
        inviteApiModule,
        userApiModule,
        apiClients
    )

}


val networkStatusModules = module {

    single { NetworkStatusUseCase() }

    single { VerifyNetworkStatus(get()) }

}

val widgetModules = module {

    single { UpdateWidget() }

}

val errorModules = module {

    single { ErrorDialogUseCase() }
    single { ErrorHandler(get(), get()) }
}


val commonModules = module {

    includes(
        notificationManagerModules,
        screenManagerModules,
        viewmodelModules,
        dataBaseModules,
        userSessionModules,
        userUseCasesModules,
        dateUseCasesModules,
        relationshipUseCasesModules,
        inviteUseCasesModules,
        memoriesUseCasesModules,
        apiModules,
        networkStatusModules,
        widgetModules,
        errorModules
    )

}
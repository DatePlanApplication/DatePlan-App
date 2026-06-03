package mayckgomes.com.dateplan.data.remote.api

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
import kotlinx.io.IOException
import kotlinx.serialization.json.Json
import mayckgomes.com.dateplan.core.error.errorHandler.ErrorHandler
import mayckgomes.com.dateplan.core.network.NetworkStatusUseCase
import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.domain.models.auth.login.UserRefreshTokenResponse
import mayckgomes.com.dateplan.domain.repository.UserLoginRepository
import mayckgomes.com.dateplan.navgation.NavgationCallback
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

open class Api : KoinComponent {

    val loginRepository by inject<UserLoginRepository>()

    val errorReport by inject<ErrorHandler>()

    val networkStatus by inject<NetworkStatusUseCase>()

    private val baseUrl = "http://192.168.0.1:8080"

    val client = HttpClient(CIO) {

        expectSuccess = true

        install(ContentNegotiation) {
            json(Json {
                isLenient = true
                ignoreUnknownKeys = true
            })
        }

        install(HttpTimeout) {
            requestTimeoutMillis = 100000
        }

        install(Logging) {
            logger = object : Logger {
                override fun log(message: String) {
                    println(message)
                }
            }
            level = LogLevel.ALL
        }

        defaultRequest {

            url(baseUrl)

            contentType(ContentType.Application.Json)

            accept(ContentType.Application.Json)

        }

    }

    val authClient = HttpClient(CIO) {

        expectSuccess = true

        install(ContentNegotiation) {
            json(Json {
                isLenient = true
                ignoreUnknownKeys = true
            })
        }

        install(HttpTimeout) {
            requestTimeoutMillis = 100000
        }

        install(Logging) {
            logger = object : Logger {
                override fun log(message: String) {
                    println(message)
                }
            }
            level = LogLevel.ALL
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

                    println("LOAD ACCESS -> ${tokens.accessToken.take(40)}")
                    println("LOAD REFRESH -> ${tokens.refreshToken.take(40)}")

                    BearerTokens(access, refresh)
                }

                refreshTokens {
                    try {

                        println("REFRESH INICIADO")

                        val refreshToken = loginRepository.getRefreshToken()

                        println("REFRESH TOKEN USADO:")
                        println(refreshToken)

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

                        println("NOVO ACCESS -> ${response.accessToken.take(40)}")
                        println("NOVO REFRESH -> ${response.refreshToken.take(40)}")

                        BearerTokens(response.accessToken, response.refreshToken)

                    } catch (_: Exception) {
                        NavgationCallback.callback?.invoke()
                        null
                    }
                }
            }
        }

        defaultRequest {

            url(baseUrl)

            contentType(ContentType.Application.Json)

            accept(ContentType.Application.Json)

        }

    }

    protected suspend inline fun <T> safeRequest(
        crossinline block: suspend () -> T
    ): ApiResult<T> {

        return try {

            networkStatus.setStatusOnline()

            ApiResult.Success(block())

        } catch (e: ClientRequestException) {

            networkStatus.setStatusOnline()

            when (e.response.status.value) {

                401 -> ApiResult.Unauthorized

                404 -> ApiResult.NotFound

                409 -> ApiResult.Conflit

                else -> ApiResult.UnknownError
            }

        } catch (_: IOException) {

            networkStatus.setStatusOffline()

            ApiResult.NetworkError

        } catch (e: Exception) {

            errorReport.handle(e)

            ApiResult.UnknownError
        }
    }

    init {
        println("API INSTANCE -> ${this.hashCode()}")
    }

}
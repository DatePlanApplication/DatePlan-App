package mayckgomes.com.dateplan.data.remote.api

import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.ServerResponseException
import kotlinx.coroutines.CancellationException
import mayckgomes.com.dateplan.core.error.errorHandler.ErrorHandler
import mayckgomes.com.dateplan.core.network.NetworkFailureClassifier
import mayckgomes.com.dateplan.core.network.NetworkStatusUseCase
import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.domain.repository.UserLoginRepository
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

open class Api : KoinComponent {

    val loginRepository by inject<UserLoginRepository>()

    val errorReport by inject<ErrorHandler>()

    val networkStatus by inject<NetworkStatusUseCase>()

    val client = inject<ApiClient>().value.client

    val authClient = inject<ApiAuthClient>().value.authClient

    /**
     * O status de rede só muda depois de conhecer o resultado da requisição:
     * - servidor respondeu (2xx, 4xx, 500)  -> Online
     * - 502/503/504                         -> Maintenance (servidor fora do ar)
     * - falha de conexão                    -> Offline (DNS/rede) ou Maintenance (servidor inalcançável)
     * Falhas de conexão e 502/503/504 retornam [ApiResult.NetworkError].
     */
    protected suspend inline fun <T> safeRequest(
        crossinline block: suspend () -> T
    ): ApiResult<T> {

        return try {

            val result = block()

            networkStatus.setStatusOnline()

            ApiResult.Success(result)

        } catch (e: CancellationException) {

            throw e

        } catch (e: ClientRequestException) {

            // O servidor respondeu, então está no ar
            networkStatus.setStatusOnline()

            when (e.response.status.value) {

                401 -> ApiResult.Unauthorized

                404 -> ApiResult.NotFound

                409 -> ApiResult.Conflit

                else -> ApiResult.UnknownError
            }

        } catch (e: ServerResponseException) {

            if (NetworkFailureClassifier.isServerDown(e.response.status.value)) {

                networkStatus.setStatusMaintenance()

                ApiResult.NetworkError

            } else {

                // 500 e similares: o servidor está no ar, mas esse endpoint falhou
                networkStatus.setStatusOnline()

                ApiResult.UnknownError
            }

        } catch (e: Exception) {

            val status = NetworkFailureClassifier.fromException(e)

            if (status != null) {

                networkStatus.setStatus(status)

                ApiResult.NetworkError

            } else {

                errorReport.handle(e)

                println("===========================")
                println(e.stackTraceToString())
                println("===========================")

                ApiResult.UnknownError
            }
        }
    }
}

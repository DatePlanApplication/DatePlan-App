package mayckgomes.com.dateplan.data.remote.api.network

import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.ServerResponseException
import io.ktor.client.plugins.timeout
import io.ktor.client.request.get
import kotlinx.coroutines.CancellationException
import mayckgomes.com.dateplan.core.network.NetworkFailureClassifier
import mayckgomes.com.dateplan.core.network.NetworkStatus
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.domain.useCases.network.NetworkApiResult

/**
 * Health check do servidor. Atualiza o [NetworkStatus] em todos os caminhos.
 *
 * - 2xx, ou 4xx (exceto 402/410): o servidor respondeu            -> Online / Sucess
 * - 402 / 410:                                                    -> Online / NoServiceAvailable
 * - qualquer 5xx (o health check indica serviço doente):          -> Maintenance
 * - falha de conexão: Offline (DNS/rede) ou Maintenance (servidor inalcançável)
 */
class ApiVerifyNetworkStatus : Api() {

    suspend fun verifyNetworkStatus(): NetworkApiResult {

        try {

            client.get("") {
                timeout {
                    connectTimeoutMillis = 10_000
                    requestTimeoutMillis = 15_000
                }
            }

            networkStatus.setStatusOnline()

            return NetworkApiResult.Sucess

        } catch (e: CancellationException) {

            throw e

        } catch (e: ClientRequestException) {

            networkStatus.setStatusOnline()

            return when (e.response.status.value) {

                402, 410 -> NetworkApiResult.NoServiceAvailable

                // 401, 404, 429...: o servidor respondeu, então está no ar
                else -> NetworkApiResult.Sucess
            }

        } catch (_: ServerResponseException) {

            networkStatus.setStatusMaintenance()

            return NetworkApiResult.Maintenance

        } catch (e: Exception) {

            return when (NetworkFailureClassifier.fromException(e)) {

                NetworkStatus.Offline -> {

                    networkStatus.setStatusOffline()

                    NetworkApiResult.Offline
                }

                NetworkStatus.Maintenance -> {

                    networkStatus.setStatusMaintenance()

                    NetworkApiResult.Maintenance
                }

                else -> {

                    errorReport.handle(e)

                    NetworkApiResult.Fail
                }
            }
        }
    }

}

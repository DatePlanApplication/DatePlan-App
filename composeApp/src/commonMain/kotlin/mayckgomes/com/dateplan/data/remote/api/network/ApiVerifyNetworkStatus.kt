package mayckgomes.com.dateplan.data.remote.api.network

import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.ServerResponseException
import io.ktor.client.request.get
import kotlinx.io.IOException
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.domain.useCases.network.NetworkApiResult

class ApiVerifyNetworkStatus : Api() {

    suspend fun verifyNetworkStatus(): NetworkApiResult {

        try {

            val request = client.get("")

            return when (request.status.value) {

                204 -> NetworkApiResult.Sucess

                else -> NetworkApiResult.Fail
            }

        } catch (e: ClientRequestException) {

            return when (e.response.status.value) {

                402 -> NetworkApiResult.NoServiceAvailable

                410 -> NetworkApiResult.NoServiceAvailable

                else -> {

                    networkStatus.setStatusMaintenance()

                    NetworkApiResult.Maintenance
                }

            }

        } catch (_: ServerResponseException) {

            networkStatus.setStatusMaintenance()

            return NetworkApiResult.Maintenance

        } catch (_: IOException){

            networkStatus.setStatusOffline()

            return NetworkApiResult.Offline


        } catch (e: Exception) {

            errorReport.handle(e)

            return NetworkApiResult.Fail

        }

    }

}
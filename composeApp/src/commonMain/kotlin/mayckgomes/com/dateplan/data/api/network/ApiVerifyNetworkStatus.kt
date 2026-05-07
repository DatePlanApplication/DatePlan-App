package mayckgomes.com.dateplan.data.api.network

import io.ktor.client.request.get
import io.ktor.util.network.NetworkAddress
import mayckgomes.com.dateplan.data.api.Api
import mayckgomes.com.dateplan.domain.useCases.network.NetworkApiResult

class ApiVerifyNetworkStatus: Api() {

    suspend fun verifyNetworkStatus(): NetworkApiResult {

        try {

            val request = client.get("https://api.example.com")

            return when (request.status.value) {

                204 -> NetworkApiResult.Sucess

                502 -> NetworkApiResult.Maintenance

                else -> NetworkApiResult.Fail
            }

        } catch (_: Exception){

            return NetworkApiResult.Fail

        }

    }

}
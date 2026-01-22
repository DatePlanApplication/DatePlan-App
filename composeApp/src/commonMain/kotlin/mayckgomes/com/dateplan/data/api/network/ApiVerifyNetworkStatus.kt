package mayckgomes.com.dateplan.data.api.network

import io.ktor.client.request.get
import mayckgomes.com.dateplan.data.api.Api
import mayckgomes.com.dateplan.domain.useCases.network.NetworkApiResult

class ApiVerifyNetworkStatus: Api() {

    suspend fun verifyNetworkStatus(): NetworkApiResult {

        try {

            val request = client.get("https://api.example.com")

            return if (request.status.value == 204) {

                NetworkApiResult.Sucess
            } else {

                NetworkApiResult.Fail
            }

        } catch (_: Exception){

            return NetworkApiResult.Fail

        }

    }

}
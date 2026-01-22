package mayckgomes.com.dateplan.domain.useCases.network

import mayckgomes.com.dateplan.data.api.network.ApiVerifyNetworkStatus

class VerifyNetworkStatus(
    val api: ApiVerifyNetworkStatus
) {

    suspend fun verifyNetwork() = api.verifyNetworkStatus()

}
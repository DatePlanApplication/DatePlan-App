package mayckgomes.com.dateplan.domain.useCases.network

import mayckgomes.com.dateplan.data.remote.api.network.ApiVerifyNetworkStatus

class VerifyNetworkStatus(
    private val api: ApiVerifyNetworkStatus
) {

    suspend fun verifyNetwork() = api.verifyNetworkStatus()

}
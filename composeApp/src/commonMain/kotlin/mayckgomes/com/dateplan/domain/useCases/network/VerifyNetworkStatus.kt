package mayckgomes.com.dateplan.domain.useCases.network

class VerifyNetworkStatus(
    val api: mayckgomes.com.dateplan.data.remote.api.network.ApiVerifyNetworkStatus
) {

    suspend fun verifyNetwork() = api.verifyNetworkStatus()

}
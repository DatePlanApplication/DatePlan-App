package mayckgomes.com.dateplan.domain.useCases.network

import mayckgomes.com.dateplan.data.api.network.ApiVerifyNetwork

class VerifyNetworkUser(
    val api: ApiVerifyNetwork
) {

    suspend fun verifyNetwork() = api.verifyNetwork().isSucess

}
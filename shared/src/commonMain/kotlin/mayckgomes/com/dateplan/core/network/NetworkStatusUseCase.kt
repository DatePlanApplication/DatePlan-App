package mayckgomes.com.dateplan.core.network

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class NetworkStatusUseCase {

    private val _networkStatus = MutableStateFlow(NetworkStatus.Online)

    fun setStatusOnline() {

        _networkStatus.value = NetworkStatus.Online

    }

    fun setStatusOffline() {

        _networkStatus.value = NetworkStatus.Offline

    }

    fun setStatusMaintenance(){

        _networkStatus.value = NetworkStatus.Maintenance

    }

    fun setStatus(status: NetworkStatus) {

        _networkStatus.value = status

    }

    fun asStateFlow() = _networkStatus.asStateFlow()

}
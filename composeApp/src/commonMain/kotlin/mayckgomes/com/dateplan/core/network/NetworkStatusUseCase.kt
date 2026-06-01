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

    fun isOnline() = _networkStatus.value == NetworkStatus.Online
    fun isOffline() = _networkStatus.value == NetworkStatus.Offline

    fun asStateFlow() = _networkStatus.asStateFlow()

}
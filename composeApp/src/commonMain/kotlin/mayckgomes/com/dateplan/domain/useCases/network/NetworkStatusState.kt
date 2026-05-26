package mayckgomes.com.dateplan.domain.useCases.network

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class NetworkStatusState {

    private val _isConected = MutableStateFlow(true)
    val isConected = _isConected.asStateFlow()

    fun setIsConected(value: Boolean) {

        _isConected.value = value

    }

}
package mayckgomes.com.dateplan.domain.repository

import eu.anifantakis.lib.ksafe.KSafe
import eu.anifantakis.lib.ksafe.invoke
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

class PendingRequestsRepository(): KoinComponent {

    private val repository by inject<KSafe>()

    private val pendingRequests by repository(false,"pendingRequests",false)

    private val _pendingRequestsFlow = MutableStateFlow(pendingRequests)
    val pendingRequestsFlow = _pendingRequestsFlow.asStateFlow()

    fun setPendingRequests(value: Boolean){

        CoroutineScope(Dispatchers.IO).launch{

            repository.put("pendingRequests", value)

            _pendingRequestsFlow.value = value

        }

    }

    fun getPendingRequests() {

        CoroutineScope(Dispatchers.IO).launch {

            val result = repository.get("pendingRequests",false,encrypted = false)

            _pendingRequestsFlow.value = result

        }
    }


    init {

        getPendingRequests()

    }

}
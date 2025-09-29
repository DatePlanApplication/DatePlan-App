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

    private val pendingRequests by repository(false,"pendingRequests")

    private val _pendingRequestsFlow = MutableStateFlow(pendingRequests)
    val pendingRequestsFlow = _pendingRequestsFlow.asStateFlow()

    fun setPendingRequests(value: Boolean){

        print("foi set")

        CoroutineScope(Dispatchers.IO).launch{

            print("foi set")

            repository.put("pendingRequests", value)

            _pendingRequestsFlow.value = value

        }

    }

    fun getPendingRequests() {

        print("foi get")

        CoroutineScope(Dispatchers.IO).launch {

            val result = repository.get("pendingRequests",false)

            _pendingRequestsFlow.value = result

            print("o resultdo foi: $result")

        }
    }


    init {

        getPendingRequests()

    }

}
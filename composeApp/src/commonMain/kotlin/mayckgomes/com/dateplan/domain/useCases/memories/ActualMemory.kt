package mayckgomes.com.dateplan.domain.useCases.memories

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import mayckgomes.com.dateplan.domain.models.memories.MemoryRequest

class ActualMemory {

    private val _memory = MutableStateFlow<MemoryRequest?>(null)
    val memory = _memory.asStateFlow()

    fun setMemory(memory: MemoryRequest?) {

        _memory.value = memory

    }

    fun getMemory() = _memory.value


}
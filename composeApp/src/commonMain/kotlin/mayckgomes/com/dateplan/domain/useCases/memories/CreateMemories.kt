package mayckgomes.com.dateplan.domain.useCases.memories

import mayckgomes.com.dateplan.domain.models.memories.MemoryCreateRequest

class CreateMemories(
    private val api: mayckgomes.com.dateplan.data.remote.api.memories.ApiCreateMemories
) {

    suspend fun createMemories(memory: MemoryCreateRequest): mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesResults<Unit> {

        val request = api.createMemory(memory = memory)

        return when(request){

            is mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesApiResults.Success -> {

                _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesResults.Success(Unit)

            }

            is mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesApiResults.NotFound -> {

                _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesResults.NotFound

            }

            else -> {

                _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesResults.Offline
            }

        }

    }

}
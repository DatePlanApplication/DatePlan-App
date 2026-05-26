package mayckgomes.com.dateplan.domain.useCases.memories

import mayckgomes.com.dateplan.domain.models.memories.MemoryEditRequest

class EditMemories(
    private val api: mayckgomes.com.dateplan.data.remote.api.memories.ApiEditMemories
) {

    suspend fun editMemory(memory: MemoryEditRequest): mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesResults<Unit> {

        val request = api.editMemory(memory = memory)

        return when(request){

            is mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesApiResults.Success -> {

                _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesResults.Success(Unit)

            }

            is mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesApiResults.NotFound -> {

                _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesResults.NotFound

            }

            is mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesApiResults.Conflit -> {

                _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesResults.Conflit

            }

            else -> {

                _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesResults.Offline
            }

        }
    }

}
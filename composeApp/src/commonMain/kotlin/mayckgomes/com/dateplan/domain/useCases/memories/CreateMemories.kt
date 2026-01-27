package mayckgomes.com.dateplan.domain.useCases.memories

import mayckgomes.com.dateplan.data.api.memories.ApiCreateMemories
import mayckgomes.com.dateplan.data.api.memories.resultsTypes.MemoriesApiResults
import mayckgomes.com.dateplan.data.api.memories.resultsTypes.MemoriesResults
import mayckgomes.com.dateplan.domain.models.memories.MemoryCreateRequest

class CreateMemories(
    private val api: ApiCreateMemories
) {

    suspend fun createMemories(memory: MemoryCreateRequest, token: String): MemoriesResults<Unit> {

        val request = api.createMemory(token = token, memory = memory)

        return when(request){

            is MemoriesApiResults.Success -> {

                MemoriesResults.Success(Unit)

            }

            is MemoriesApiResults.NotFound -> {

                MemoriesResults.NotFound

            }

            else -> {

                MemoriesResults.Offline
            }

        }

    }

}
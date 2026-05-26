package mayckgomes.com.dateplan.domain.useCases.memories

import mayckgomes.com.dateplan.data.remote.api.memories.ApiCreateMemories
import mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesApiResults
import mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesResults
import mayckgomes.com.dateplan.domain.models.memories.MemoryCreateRequest

class CreateMemories(
    private val api: ApiCreateMemories
) {

    suspend fun createMemories(memory: MemoryCreateRequest): MemoriesResults<Unit> {

        val request = api.createMemory(memory = memory)

        return when (request) {

            is MemoriesApiResults.Success -> {

                MemoriesResults.Success(
                    Unit
                )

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
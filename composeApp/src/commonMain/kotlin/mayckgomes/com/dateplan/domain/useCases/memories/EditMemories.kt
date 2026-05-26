package mayckgomes.com.dateplan.domain.useCases.memories

import mayckgomes.com.dateplan.data.remote.api.memories.ApiEditMemories
import mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesApiResults
import mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesResults
import mayckgomes.com.dateplan.domain.models.memories.MemoryEditRequest

class EditMemories(
    private val api: ApiEditMemories
) {

    suspend fun editMemory(memory: MemoryEditRequest): MemoriesResults<Unit> {

        val request = api.editMemory(memory = memory)

        return when (request) {

            is MemoriesApiResults.Success -> {

                MemoriesResults.Success(
                    Unit
                )

            }

            is MemoriesApiResults.NotFound -> {

                MemoriesResults.NotFound

            }

            is MemoriesApiResults.Conflit -> {

                MemoriesResults.Conflit

            }

            else -> {

                MemoriesResults.Offline
            }

        }
    }

}
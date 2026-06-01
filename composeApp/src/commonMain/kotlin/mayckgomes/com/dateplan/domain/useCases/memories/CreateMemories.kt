package mayckgomes.com.dateplan.domain.useCases.memories

import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.data.remote.api.memories.ApiCreateMemories
import mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesResults
import mayckgomes.com.dateplan.domain.models.memories.MemoryCreateRequest

class CreateMemories(
    private val api: ApiCreateMemories
) {

    suspend fun createMemories(memory: MemoryCreateRequest): MemoriesResults<Unit> {

        val request = api.createMemory(memory = memory)

        return when (request) {

            is ApiResult.Success -> {

                MemoriesResults.Success(
                    Unit
                )

            }

            is ApiResult.NotFound -> {

                MemoriesResults.NotFound

            }

            is ApiResult.NetworkError -> {

                MemoriesResults.Offline
            }

            else -> {
                MemoriesResults.Error

            }

        }

    }

}
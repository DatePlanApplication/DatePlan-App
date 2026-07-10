package mayckgomes.com.dateplan.domain.useCases.memories

import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.data.remote.api.memories.ApiEditMemories
import mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesResults
import mayckgomes.com.dateplan.domain.models.memories.MemoryEditRequest

class EditMemories(
    private val api: ApiEditMemories
) {

    suspend fun editMemory(memory: MemoryEditRequest): MemoriesResults<Unit> {

        val request = api.editMemory(memory = memory)

        return when (request) {

            is ApiResult.Success -> {

                MemoriesResults.Success(
                    Unit
                )

            }

            is ApiResult.NotFound -> {

                MemoriesResults.NotFound

            }

            is ApiResult.Conflit -> {

                MemoriesResults.Conflit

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
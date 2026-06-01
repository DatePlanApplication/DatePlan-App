package mayckgomes.com.dateplan.domain.useCases.memories

import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.data.remote.api.memories.ApiDeleteMemories
import mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesResults

class DeleteMemories(
    private val api: ApiDeleteMemories
) {

    suspend fun deleteMemory(idMemory: Long): MemoriesResults<Unit> {

        val request = api.deleteMemory(idMemory = idMemory)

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
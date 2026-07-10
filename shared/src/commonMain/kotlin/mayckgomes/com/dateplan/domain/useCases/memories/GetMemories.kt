package mayckgomes.com.dateplan.domain.useCases.memories

import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.data.remote.api.memories.ApiGetMemories
import mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesResults
import mayckgomes.com.dateplan.domain.models.memories.MemoryRequest
import mayckgomes.com.dateplan.domain.repository.MemoriesDatabase

class GetMemories(
    private val api: ApiGetMemories,
    private val db: MemoriesDatabase
) {

    val repository = db.data

    suspend fun getMemories(): MemoriesResults<List<MemoryRequest>> {

        return when (val request = api.getMemories()) {

            is ApiResult.Success -> {

                MemoriesResults.Success(
                    db.update(request.data)
                )

            }

            is ApiResult.NetworkError -> {

                MemoriesResults.Success(
                    db.getAll()
                )

            }

            is ApiResult.NotFound -> {

                MemoriesResults.NotFound

            }

            else -> {

                MemoriesResults.Error
            }

        }

    }

}


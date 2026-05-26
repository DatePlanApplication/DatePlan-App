package mayckgomes.com.dateplan.domain.useCases.memories

import mayckgomes.com.dateplan.data.remote.api.memories.ApiGetMemories
import mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesApiResults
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

            is MemoriesApiResults.Success -> {

                db.update(request.data)

                MemoriesResults.Success(
                    request.data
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

    fun getMemoriesOffline(): List<MemoryRequest> {

        db.getAll()

        return db.data.value

    }

}


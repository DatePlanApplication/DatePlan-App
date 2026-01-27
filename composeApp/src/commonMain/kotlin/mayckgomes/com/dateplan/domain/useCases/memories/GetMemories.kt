package mayckgomes.com.dateplan.domain.useCases.memories

import mayckgomes.com.dateplan.data.api.memories.ApiGetMemories
import mayckgomes.com.dateplan.data.api.memories.resultsTypes.MemoriesApiResults
import mayckgomes.com.dateplan.data.api.memories.resultsTypes.MemoriesResults
import mayckgomes.com.dateplan.domain.models.memories.MemoryRequest
import mayckgomes.com.dateplan.domain.repository.MemoriesDatabase

class GetMemories(
    private val api: ApiGetMemories,
    private val db: MemoriesDatabase
) {

    val repository = db.data

    suspend fun getMemories(
        token: String,
        idRelationship: Int
    ): MemoriesResults<List<MemoryRequest>> {

        val request = api.getMemories(token, idRelationship)

        return when(request){

            is MemoriesApiResults.Success -> {

                db.update(request.data)

                MemoriesResults.Success(request.data)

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


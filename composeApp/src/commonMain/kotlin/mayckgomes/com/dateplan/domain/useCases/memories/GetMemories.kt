package mayckgomes.com.dateplan.domain.useCases.memories

import mayckgomes.com.dateplan.domain.models.memories.MemoryRequest
import mayckgomes.com.dateplan.domain.repository.MemoriesDatabase

class GetMemories(
    private val api: mayckgomes.com.dateplan.data.remote.api.memories.ApiGetMemories,
    private val db: MemoriesDatabase
) {

    val repository = db.data

    suspend fun getMemories(): mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesResults<List<MemoryRequest>> {

        val request = api.getMemories()

        return when(request){

            is mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesApiResults.Success -> {

                db.update(request.data)

                _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesResults.Success(request.data)

            }

            is mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesApiResults.NotFound -> {

                _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesResults.NotFound

            }

            else -> {

                _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesResults.Offline
            }

        }

    }

    fun getMemoriesOffline(): List<MemoryRequest> {

        db.getAll()

        return db.data.value

    }

}


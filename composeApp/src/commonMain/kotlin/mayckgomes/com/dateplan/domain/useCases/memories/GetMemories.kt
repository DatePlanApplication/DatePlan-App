package mayckgomes.com.dateplan.domain.useCases.memories

import mayckgomes.com.dateplan.data.api.memories.ApiGetMemories
import mayckgomes.com.dateplan.data.api.memories.resultsTypes.MemoriesApiResults
import mayckgomes.com.dateplan.data.api.memories.resultsTypes.MemoriesResults
import mayckgomes.com.dateplan.domain.models.memories.MemoryRequest
import mayckgomes.com.dateplan.domain.models.user.UserSession
import mayckgomes.com.dateplan.domain.repository.MemoriesDatabase
import mayckgomes.com.dateplan.user.SessionManager

class GetMemories(
    private val api: ApiGetMemories,
    private val user: SessionManager,
    private val db: MemoriesDatabase
) {

    val repository = db.data

    suspend fun getMemories(): MemoriesResults<List<MemoryRequest>> {

        val user = user.actualUser.value as UserSession.Authenticated

        val token = user.user.token
        val idRelacionamento = user.user.idRelacionamento!!

        val request = api.getMemories(token, idRelacionamento)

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


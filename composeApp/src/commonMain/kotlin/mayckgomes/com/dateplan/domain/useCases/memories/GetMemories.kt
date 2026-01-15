package mayckgomes.com.dateplan.domain.useCases.memories

import mayckgomes.com.dateplan.data.api.memories.ApiMemories
import mayckgomes.com.dateplan.data.api.memories.MemoriesApiResults
import mayckgomes.com.dateplan.data.api.memories.MemoriesResults
import mayckgomes.com.dateplan.domain.models.memories.MemoryRequest
import mayckgomes.com.dateplan.domain.repository.MemoriesDatabase
import mayckgomes.com.dateplan.user.UserClass

class GetMemories(
    private val api: ApiMemories,
    private val user: UserClass,
    private val db: MemoriesDatabase
) {

    val repository = db.data

    suspend fun getMemories(): MemoriesResults<List<MemoryRequest>> {

        val token = user.actualUser.value.token!!
        val idRelacionamento = user.actualUser.value.idRelacionamento!!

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


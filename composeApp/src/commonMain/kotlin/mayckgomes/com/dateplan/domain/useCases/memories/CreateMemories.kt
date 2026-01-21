package mayckgomes.com.dateplan.domain.useCases.memories

import mayckgomes.com.dateplan.data.api.memories.ApiMemories
import mayckgomes.com.dateplan.data.api.memories.MemoriesApiResults
import mayckgomes.com.dateplan.data.api.memories.MemoriesResults
import mayckgomes.com.dateplan.domain.models.memories.MemoryCreateRequest
import mayckgomes.com.dateplan.domain.models.user.UserSession
import mayckgomes.com.dateplan.user.SessionManager

class CreateMemories(
    private val api: ApiMemories,
    private val user: SessionManager
) {

    suspend fun addMemories(memory: MemoryCreateRequest): MemoriesResults<Unit> {

        val user = user.actualUser.value as UserSession.Authenticated

        val request = api.addMemory(token = user.user.token, memory = memory)

        return when(request){

            is MemoriesApiResults.Success -> {

                MemoriesResults.Success(Unit)

            }

            is MemoriesApiResults.NotFound -> {

                MemoriesResults.NotFound

            }

            else -> {

                MemoriesResults.Offline
            }

        }

    }

}
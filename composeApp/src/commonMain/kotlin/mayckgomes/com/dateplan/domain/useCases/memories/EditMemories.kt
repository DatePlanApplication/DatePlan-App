package mayckgomes.com.dateplan.domain.useCases.memories

import mayckgomes.com.dateplan.data.api.memories.ApiMemories
import mayckgomes.com.dateplan.data.api.memories.MemoriesApiResults
import mayckgomes.com.dateplan.data.api.memories.MemoriesResults
import mayckgomes.com.dateplan.domain.models.memories.MemoryEditRequest
import mayckgomes.com.dateplan.user.UserClass

class EditMemories(
    private val api: ApiMemories,
    private val user: UserClass
) {

    suspend fun editMemory(memory: MemoryEditRequest): MemoriesResults<Unit> {

        val request = api.editMemory(token = user.actualUser.value.token!!, memory = memory)

        return when(request){

            is MemoriesApiResults.Success -> {

                MemoriesResults.Success(Unit)

            }

            is MemoriesApiResults.NotFound -> {

                MemoriesResults.NotFound

            }

            is MemoriesApiResults.Conflit -> {

                MemoriesResults.Conflit

            }

            else -> {

                MemoriesResults.Offline
            }

        }
    }

}
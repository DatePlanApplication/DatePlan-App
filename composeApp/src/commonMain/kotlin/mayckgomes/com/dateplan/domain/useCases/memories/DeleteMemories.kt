package mayckgomes.com.dateplan.domain.useCases.memories

import mayckgomes.com.dateplan.data.api.memories.ApiMemories
import mayckgomes.com.dateplan.data.api.memories.MemoriesApiResults
import mayckgomes.com.dateplan.data.api.memories.MemoriesResults
import mayckgomes.com.dateplan.user.UserClass

class DeleteMemories(
    private val api: ApiMemories,
    private val user: UserClass
) {

    suspend fun deleteMemory(idMemory: Int): MemoriesResults<Unit> {

        val request = api.deleteMemory(token = user.actualUser.value.token!!, idMemory = idMemory)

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
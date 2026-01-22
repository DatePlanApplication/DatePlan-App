package mayckgomes.com.dateplan.domain.useCases.memories

import mayckgomes.com.dateplan.data.api.memories.ApiDeleteMemories
import mayckgomes.com.dateplan.data.api.memories.resultsTypes.MemoriesApiResults
import mayckgomes.com.dateplan.data.api.memories.resultsTypes.MemoriesResults
import mayckgomes.com.dateplan.domain.models.user.UserSession
import mayckgomes.com.dateplan.user.SessionManager

class DeleteMemories(
    private val api: ApiDeleteMemories,
    private val user: SessionManager
) {

    suspend fun deleteMemory(idMemory: Int): MemoriesResults<Unit> {

        val user = user.actualUser.value as UserSession.Authenticated

        val request = api.deleteMemory(token = user.user.token, idMemory = idMemory)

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
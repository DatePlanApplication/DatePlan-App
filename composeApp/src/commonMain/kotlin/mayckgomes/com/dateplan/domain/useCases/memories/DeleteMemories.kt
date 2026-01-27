package mayckgomes.com.dateplan.domain.useCases.memories

import mayckgomes.com.dateplan.data.api.memories.ApiDeleteMemories
import mayckgomes.com.dateplan.data.api.memories.resultsTypes.MemoriesApiResults
import mayckgomes.com.dateplan.data.api.memories.resultsTypes.MemoriesResults

class DeleteMemories(
    private val api: ApiDeleteMemories
) {

    suspend fun deleteMemory(idMemory: Int, token: String): MemoriesResults<Unit> {

        val request = api.deleteMemory(token = token, idMemory = idMemory)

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
package mayckgomes.com.dateplan.domain.useCases.memories

import mayckgomes.com.dateplan.data.api.memories.ApiMemories
import mayckgomes.com.dateplan.data.api.memories.MemoriesApiResults
import mayckgomes.com.dateplan.data.api.memories.MemoriesResults
import mayckgomes.com.dateplan.domain.models.memories.MemoryRequest

class GetMemories(
    private val api: ApiMemories
) {

    suspend fun getMemories(token: String, idRelacionamento: Int): MemoriesResults<List<MemoryRequest>> {

        val request = api.getMemories(token, idRelacionamento)

        return when(request){

            is MemoriesApiResults.Success -> {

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

}
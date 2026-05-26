package mayckgomes.com.dateplan.domain.useCases.memories

class DeleteMemories(
    private val api: mayckgomes.com.dateplan.data.remote.api.memories.ApiDeleteMemories
) {

    suspend fun deleteMemory(idMemory: Long): mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesResults<Unit> {

        val request = api.deleteMemory(idMemory = idMemory)

        return when(request){

            is mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesApiResults.Success -> {

                _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesResults.Success(Unit)

            }

            is mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesApiResults.NotFound -> {

                _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesResults.NotFound

            }

            else -> {

                _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesResults.Offline


            }

        }

    }

}
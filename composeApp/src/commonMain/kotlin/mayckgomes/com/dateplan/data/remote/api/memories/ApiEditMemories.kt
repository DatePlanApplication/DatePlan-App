package mayckgomes.com.dateplan.data.remote.api.memories

import io.ktor.client.call.body
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.http.HttpStatusCode
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesApiResults
import mayckgomes.com.dateplan.domain.models.memories.MemoryEditRequest

class ApiEditMemories: mayckgomes.com.dateplan.data.remote.api.Api() {

    suspend fun editMemory(memory: MemoryEditRequest): mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesApiResults<Unit> {

        try {
            val request = _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.Api.authClient.put("/memories/edit") {
                setBody(memory)
            }

            when(request.status){

                HttpStatusCode.OK -> {

                    return _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesApiResults.Success(request.body<Unit>())

                }

                HttpStatusCode.NotFound -> {

                    return  _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesApiResults.NotFound

                }

                HttpStatusCode.Conflict -> {

                    return  _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesApiResults.Conflit

                }

                else -> {

                    return _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesApiResults.Offline

                }

            }

        } catch (_: Exception){

            return _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesApiResults.Offline

        }
    }

}
package mayckgomes.com.dateplan.data.remote.api.memories

import io.ktor.client.call.body
import io.ktor.client.request.delete
import io.ktor.client.request.setBody
import io.ktor.http.HttpStatusCode
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesApiResults
import mayckgomes.com.dateplan.domain.models.memories.MemoryDeleteRequest

class ApiDeleteMemories: mayckgomes.com.dateplan.data.remote.api.Api() {

    suspend fun deleteMemory(idMemory: Long): mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesApiResults<Unit> {

        try {
            val request = _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.Api.authClient.delete("/memories/delete") {
                setBody(MemoryDeleteRequest(idMemory))
            }

            when(request.status){

                HttpStatusCode.NoContent -> {

                    return _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesApiResults.Success(request.body<Unit>())

                }

                HttpStatusCode.NotFound -> {

                    return  _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesApiResults.NotFound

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
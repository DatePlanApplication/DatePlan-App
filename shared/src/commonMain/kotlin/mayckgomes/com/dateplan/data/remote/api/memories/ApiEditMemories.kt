package mayckgomes.com.dateplan.data.remote.api.memories

import io.ktor.client.request.put
import io.ktor.client.request.setBody
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.domain.models.memories.MemoryEditRequest

class ApiEditMemories : Api() {

    suspend fun editMemory(memory: MemoryEditRequest): ApiResult<Unit> {

        return safeRequest{
            authClient.put("/memories/edit") {
                setBody(memory)
            }
        }
    }

}
package mayckgomes.com.dateplan.data.remote.api.memories

import io.ktor.client.request.delete
import io.ktor.client.request.setBody
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.domain.models.memories.MemoryDeleteRequest

class ApiDeleteMemories : Api() {

    suspend fun deleteMemory(idMemory: Long): ApiResult<Unit> {

        return safeRequest{
            authClient.delete("/memories/delete") {
                setBody(MemoryDeleteRequest(idMemory))
            }
        }

    }
}
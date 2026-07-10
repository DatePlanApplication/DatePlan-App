package mayckgomes.com.dateplan.data.remote.api.relationship

import io.ktor.client.request.delete
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult

class ApiDeleteRelationship : Api() {

    suspend fun deleteRelationship(): ApiResult<Unit> {

       return safeRequest { authClient.delete("/relationship/") }

    }

}
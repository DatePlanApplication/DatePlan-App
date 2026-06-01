package mayckgomes.com.dateplan.data.remote.api.dates

import io.ktor.client.call.body
import io.ktor.client.request.delete
import io.ktor.client.request.setBody
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.domain.models.date.DeleteDateRequest

class ApiDeleteDate : Api() {

    suspend fun deleteDate(date: DeleteDateRequest): ApiResult<Unit> {

       return safeRequest {
           authClient.delete("/dates/delete") {
               setBody(date)
           }.body()
       }
    }

}
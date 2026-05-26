package mayckgomes.com.dateplan.data.remote.api.dates

import io.ktor.client.request.delete
import io.ktor.client.request.setBody
import io.ktor.http.HttpStatusCode
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateApiResults
import mayckgomes.com.dateplan.domain.models.date.DeleteDateRequest

class ApiDeleteDate: mayckgomes.com.dateplan.data.remote.api.Api() {

    suspend fun deleteDate(date: DeleteDateRequest): mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateApiResults<Unit> {

        try {

            val request = _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.Api.authClient.delete("/dates/delete") {
                setBody(date)
            }

            return when{

                request.status == HttpStatusCode.NoContent -> {

                    _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateApiResults.Success(Unit)

                }

                else -> {

                    _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateApiResults.Offline

                }

            }

        } catch (_: Exception){

            return _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateApiResults.Offline

        }
    }

}
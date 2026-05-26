package mayckgomes.com.dateplan.data.remote.api.dates

import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.HttpStatusCode
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateApiResults
import mayckgomes.com.dateplan.domain.models.date.CreateDateRequest

class ApiCreateDate: mayckgomes.com.dateplan.data.remote.api.Api() {

    suspend fun createDate(date: CreateDateRequest): mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateApiResults<Unit> {

        try {

            val request = _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.Api.authClient.post("/dates/create") {
                setBody(date)
            }

            return when (request.status) {

                HttpStatusCode.Created -> {

                    _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateApiResults.Success(Unit)

                }
                HttpStatusCode.NotFound -> {

                    _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateApiResults.NotFound

                }
                else -> {

                    _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateApiResults.Offline
                }
            }


        } catch (_: Exception) {

            return _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateApiResults.Offline

        }
    }

}
package mayckgomes.com.dateplan.data.remote.api.dates

import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.http.HttpStatusCode
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateApiResults
import mayckgomes.com.dateplan.domain.models.date.DateResponse
import org.koin.core.component.KoinComponent

class ApiGetDates: mayckgomes.com.dateplan.data.remote.api.Api(), KoinComponent {

    suspend fun getDates(): mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateApiResults<List<DateResponse>> {

        try {

            val request = _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.Api.authClient.get("/dates")

            return when(request.status) {

                HttpStatusCode.OK -> {

                    _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateApiResults.Success(request.body<List<DateResponse>>())
                }

                HttpStatusCode.NotFound -> {

                    _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateApiResults.NotFound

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
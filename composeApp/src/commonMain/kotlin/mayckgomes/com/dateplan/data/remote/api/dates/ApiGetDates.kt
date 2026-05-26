package mayckgomes.com.dateplan.data.remote.api.dates

import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.http.HttpStatusCode
import mayckgomes.com.dateplan.domain.models.date.DateResponse
import org.koin.core.component.KoinComponent

class ApiGetDates : mayckgomes.com.dateplan.data.remote.api.Api(), KoinComponent {

    suspend fun getDates(): mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateApiResults<List<DateResponse>> {

        try {

            val request = authClient.get("/dates")

            return when (request.status) {

                HttpStatusCode.OK -> {

                    mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateApiResults.Success(
                        request.body<List<DateResponse>>()
                    )
                }

                HttpStatusCode.NotFound -> {

                    mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateApiResults.NotFound

                }


                else -> {

                    mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateApiResults.Offline

                }
            }


        } catch (_: Exception) {

            return mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateApiResults.Offline
        }

    }

}
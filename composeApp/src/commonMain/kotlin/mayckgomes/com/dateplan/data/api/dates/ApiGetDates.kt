package mayckgomes.com.dateplan.data.api.dates

import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.http.HttpStatusCode
import mayckgomes.com.dateplan.data.api.Api
import mayckgomes.com.dateplan.data.api.dates.resultsTypes.DateApiResults
import mayckgomes.com.dateplan.domain.models.date.DateResponse
import org.koin.core.component.KoinComponent

class ApiGetDates: Api(), KoinComponent {

    suspend fun getDates(): DateApiResults<List<DateResponse>> {

        try {

            val request = authClient.get("/dates")

            return when(request.status) {

                HttpStatusCode.OK -> {

                    DateApiResults.Success(request.body<List<DateResponse>>())
                }

                HttpStatusCode.NotFound -> {

                    DateApiResults.NotFound

                }


                else -> {

                    DateApiResults.Offline

                }
            }


        } catch (_: Exception){

            return DateApiResults.Offline
        }

    }

}
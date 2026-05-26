package mayckgomes.com.dateplan.data.api.dates

import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.http.HttpStatusCode
import mayckgomes.com.dateplan.data.api.Api
import mayckgomes.com.dateplan.data.api.dates.resultsTypes.DateApiResults
import mayckgomes.com.dateplan.domain.models.date.EditDateRequest

class ApiEditDate: Api() {

    suspend fun editDate(date: EditDateRequest): DateApiResults<Unit> {

        try {

            val request = authClient.put("/dates/edit"){
                setBody(date)

            }


            return when (request.status) {

                HttpStatusCode.OK -> {

                    DateApiResults.Success(Unit)


                }
                HttpStatusCode.NotFound -> {

                    DateApiResults.NotFound

                }
                HttpStatusCode.Conflict -> {

                    DateApiResults.Conflit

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
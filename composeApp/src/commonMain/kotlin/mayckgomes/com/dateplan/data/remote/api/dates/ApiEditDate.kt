package mayckgomes.com.dateplan.data.remote.api.dates

import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.http.HttpStatusCode
import mayckgomes.com.dateplan.domain.models.date.EditDateRequest

class ApiEditDate : mayckgomes.com.dateplan.data.remote.api.Api() {

    suspend fun editDate(date: EditDateRequest): mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateApiResults<Unit> {

        try {

            val request = authClient.put("/dates/edit") {
                setBody(date)

            }


            return when (request.status) {

                HttpStatusCode.OK -> {

                    mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateApiResults.Success(
                        Unit
                    )


                }

                HttpStatusCode.NotFound -> {

                    mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateApiResults.NotFound

                }

                HttpStatusCode.Conflict -> {

                    mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateApiResults.Conflit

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
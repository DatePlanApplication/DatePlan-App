package mayckgomes.com.dateplan.data.remote.api.dates

import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.http.HttpStatusCode
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateApiResults
import mayckgomes.com.dateplan.domain.models.date.EditDateRequest

class ApiEditDate: mayckgomes.com.dateplan.data.remote.api.Api() {

    suspend fun editDate(date: EditDateRequest): mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateApiResults<Unit> {

        try {

            val request = _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.Api.authClient.put("/dates/edit"){
                setBody(date)

            }


            return when (request.status) {

                HttpStatusCode.OK -> {

                    _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateApiResults.Success(Unit)


                }
                HttpStatusCode.NotFound -> {

                    _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateApiResults.NotFound

                }
                HttpStatusCode.Conflict -> {

                    _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateApiResults.Conflit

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
package mayckgomes.com.dateplan.domain.useCases.dates

import mayckgomes.com.dateplan.data.api.dates.ApiCreateDate
import mayckgomes.com.dateplan.data.api.dates.resultsTypes.DateApiResults
import mayckgomes.com.dateplan.data.api.dates.resultsTypes.DateResults
import mayckgomes.com.dateplan.domain.models.date.comprimissosCreateRequest

class CreateDates(
    private val api: ApiCreateDate
) {

    suspend fun createCompromisso(date: comprimissosCreateRequest): DateResults<Unit> {

        val request = api.createDate(date)

        return when (request){

            is DateApiResults.Success -> {

                DateResults.Success(request.data)

            }

            is DateApiResults.NotFound -> {

                DateResults.NotFound

            }

            is DateApiResults.Offline -> {

                DateResults.Offline

            }

            else -> {

                DateResults.Offline

            }



        }

    }

}
package mayckgomes.com.dateplan.domain.useCases.dates

import mayckgomes.com.dateplan.data.api.dates.ApiEditDate
import mayckgomes.com.dateplan.data.api.dates.resultsTypes.DateApiResults
import mayckgomes.com.dateplan.data.api.dates.resultsTypes.DateResults
import mayckgomes.com.dateplan.domain.models.date.CompromissoEditRequest

class EditDates(
    private val api: ApiEditDate
) {

    suspend fun editCompromisso(date: CompromissoEditRequest): DateResults<Unit> {

        val request = api.editDate(date)

        return when(request){

            is DateApiResults.Success -> {

                DateResults.Success(request.data)

            }

            is DateApiResults.NotFound -> {

                DateResults.NotFound

            }

            is DateApiResults.Conflit -> {

                DateResults.Conflit

            }

            else -> {

                DateResults.Offline

            }
        }

    }


}
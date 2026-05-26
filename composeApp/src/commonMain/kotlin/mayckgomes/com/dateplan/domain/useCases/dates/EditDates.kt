package mayckgomes.com.dateplan.domain.useCases.dates

import mayckgomes.com.dateplan.data.remote.api.dates.ApiEditDate
import mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateApiResults
import mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateResults
import mayckgomes.com.dateplan.domain.models.date.EditDateRequest

class EditDates(
    private val api: ApiEditDate
) {

    suspend fun editDate(date: EditDateRequest): DateResults<Unit> {

        return when (val request = api.editDate(date)) {

            is DateApiResults.Success -> {

                DateResults.Success(
                    request.data
                )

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
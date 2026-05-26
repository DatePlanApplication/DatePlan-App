package mayckgomes.com.dateplan.domain.useCases.dates

import mayckgomes.com.dateplan.data.remote.api.dates.ApiCreateDate
import mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateApiResults
import mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateResults
import mayckgomes.com.dateplan.domain.models.date.CreateDateRequest

class CreateDates(
    private val api: ApiCreateDate
) {

    suspend fun createDate(date: CreateDateRequest): DateResults<Unit> {

        return when (val request = api.createDate(date)) {

            is DateApiResults.Success -> {

                DateResults.Success(
                    request.data
                )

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
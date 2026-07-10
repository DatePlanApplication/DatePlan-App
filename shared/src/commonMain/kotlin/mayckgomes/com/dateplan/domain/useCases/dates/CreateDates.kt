package mayckgomes.com.dateplan.domain.useCases.dates

import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.data.remote.api.dates.ApiCreateDate
import mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateResults
import mayckgomes.com.dateplan.domain.models.date.CreateDateRequest

class CreateDates(
    private val api: ApiCreateDate
) {

    suspend fun createDate(date: CreateDateRequest): DateResults<Unit> {

        val request = api.createDate(date)

        return when (request) {

            is ApiResult.Success -> {

                DateResults.Success(Unit)

            }

            is ApiResult.NotFound -> {

                DateResults.NotFound

            }

            is ApiResult.NetworkError -> {

                DateResults.Offline

            }

            else -> {

                DateResults.Fail

            }


        }

    }

}
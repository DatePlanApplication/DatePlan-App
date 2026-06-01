package mayckgomes.com.dateplan.domain.useCases.dates

import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.data.remote.api.dates.ApiEditDate
import mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateResults
import mayckgomes.com.dateplan.domain.models.date.EditDateRequest

class EditDates(
    private val api: ApiEditDate
) {

    suspend fun editDate(date: EditDateRequest): DateResults<Unit> {

        return when (val request = api.editDate(date)) {

            is ApiResult.Success -> {

                DateResults.Success(
                    request.data
                )

            }

            is ApiResult.NotFound -> {

                DateResults.NotFound

            }

            is ApiResult.Conflit -> {

                DateResults.Conflit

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
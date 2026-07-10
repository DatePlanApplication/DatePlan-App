package mayckgomes.com.dateplan.domain.useCases.dates

import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.data.remote.api.dates.ApiDeleteDate
import mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateResults
import mayckgomes.com.dateplan.domain.models.date.DeleteDateRequest

class DeleteDate(
    private val api: ApiDeleteDate,
    private val alarmManager: ScheduleDatesInterface
) {

    suspend fun deleteDate(
        dateId: Long,
        dateTitle: String
    ): DateResults<Unit> {


        val result = api.deleteDate(
            DeleteDateRequest(
                dateId = dateId
            )
        )

        return when (result) {

            is ApiResult.Success -> {

                alarmManager.deleteSingleDateAlarm(dateId, dateTitle)

                DateResults.Success(Unit)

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
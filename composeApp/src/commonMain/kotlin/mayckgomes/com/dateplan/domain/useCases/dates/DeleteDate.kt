package mayckgomes.com.dateplan.domain.useCases.dates

import mayckgomes.com.dateplan.data.remote.api.dates.ApiDeleteDate
import mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateApiResults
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

        if (result is DateApiResults.Success) {

            alarmManager.deleteSingleDateAlarm(dateId, dateTitle)

        }

        return when (result) {

            is DateApiResults.Success -> {

                DateResults.Success(
                    result.data
                )

            }

            else -> {

                DateResults.Offline

            }

        }

    }

}
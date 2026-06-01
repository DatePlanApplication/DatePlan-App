package mayckgomes.com.dateplan.domain.useCases.dates

import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.data.remote.api.dates.ApiGetDates
import mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateResults
import mayckgomes.com.dateplan.domain.models.date.DateResponse
import mayckgomes.com.dateplan.domain.repository.DatesDataBase
import mayckgomes.com.dateplan.domain.useCases.notifications.NotificationsManager

class GetDates(
    private val api: ApiGetDates,
    private val db: DatesDataBase,
    private val scheduleNotifications: NotificationsManager
) {

    suspend fun getDates(): DateResults<List<DateResponse>> {

        return when (val result = api.getDates()) {

            is ApiResult.Success -> {
                scheduleNotifications.scheduleNotifications(result.data)

                DateResults.Success(
                    db.update(result.data)
                )
            }

            is ApiResult.NetworkError -> {

                DateResults.Success(
                    db.getAll()
                )

            }

            is ApiResult.NotFound -> {

                DateResults.NotFound

            }

            else -> {
                DateResults.Fail
            }
        }
    }

    fun getDatesOffline() = db.getAll()
}

package mayckgomes.com.dateplan.domain.useCases.dates

import mayckgomes.com.dateplan.data.remote.api.dates.ApiGetDates
import mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateApiResults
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

        return try {

            when (

                val result = api.getDates()

            ) {

                is DateApiResults.Success -> {

                    db.update(result.data)

                    scheduleNotifications.scheduleNotifications(result.data)

                    DateResults.Success(
                        db.data.value
                    )
                }

                else -> {

                    DateResults.Offline
                }
            }

        } catch (_: Exception) {

            DateResults.Offline
        }
    }

    fun getDatesOffline(): List<DateResponse> {

        db.getAll()

        return db.data.value
    }
}

package mayckgomes.com.dateplan.domain.useCases.dates

import mayckgomes.com.dateplan.domain.models.date.DateResponse
import mayckgomes.com.dateplan.domain.repository.DatesDataBase
import mayckgomes.com.dateplan.domain.useCases.notifications.NotificationsManager

class GetDates(
    private val api: mayckgomes.com.dateplan.data.remote.api.dates.ApiGetDates,
    private val db: DatesDataBase,
    private val scheduleNotifications: NotificationsManager
) {

    suspend fun getDates(): mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateResults<List<DateResponse>> {

        return try {

            when (

                val result = api.getDates()

            ) {

                is mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateApiResults.Success -> {

                    db.update(result.data)

                    scheduleNotifications.scheduleNotifications(result.data)

                    _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateResults.Success(db.data.value)
                }

                else -> {

                    _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateResults.Offline
                }
            }

        } catch (_: Exception) {

            _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateResults.Offline
        }
    }

    fun getDatesOffline(): List<DateResponse> {

        db.getAll()

        return db.data.value
    }
}

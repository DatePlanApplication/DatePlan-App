package mayckgomes.com.dateplan.domain.useCases.dates

import mayckgomes.com.dateplan.data.api.dates.ApiGetDates
import mayckgomes.com.dateplan.data.api.dates.resultsTypes.DateApiResults
import mayckgomes.com.dateplan.data.api.dates.resultsTypes.DateResults
import mayckgomes.com.dateplan.domain.models.date.CompromissoResponse
import mayckgomes.com.dateplan.domain.repository.DatesDataBase
import mayckgomes.com.dateplan.domain.useCases.notifications.NotificationsManager

class GetDates(
    private val api: ApiGetDates,
    private val db: DatesDataBase,
    private val scheduleNotifications: NotificationsManager
) {

    suspend fun getDates(idRelacionamento: Int, token: String): DateResults<List<CompromissoResponse>> {

        val result = api.getDates(idRelacionamento, token)

        return when (result) {

            is DateApiResults.Success -> {
                db.update(result.data)

                scheduleNotifications.scheduleNotifications(result.data)

                DateResults.Success(db.data.value)
            }

            else -> DateResults.Offline
        }
    }

    fun getCompromissosOffline(): List<CompromissoResponse> {

        db.getAll()

        return db.data.value
    }
}

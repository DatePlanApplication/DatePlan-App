package mayckgomes.com.dateplan.domain.useCases.dates

import mayckgomes.com.dateplan.domain.models.date.DeleteDateRequest

class DeleteDate(
    private val api: mayckgomes.com.dateplan.data.remote.api.dates.ApiDeleteDate,
    private val alarmManager: ScheduleDatesInterface
) {

    suspend fun deleteDate(
        dateId: Long,
        dateTitle: String
    ): mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateResults<Unit> {


        val result = api.deleteDate(DeleteDateRequest(
            dateId = dateId
        ))

        if (result is mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateApiResults.Success){

            alarmManager.deleteSingleDateAlarm(dateId,dateTitle)

        }

        return when(result){

            is mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateApiResults.Success -> {

                _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateResults.Success(result.data)

            }

            else -> {

                _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateResults.Offline

            }

        }

    }

}
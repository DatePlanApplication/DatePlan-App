package mayckgomes.com.dateplan.domain.useCases.dates

import mayckgomes.com.dateplan.domain.models.date.EditDateRequest

class EditDates(
    private val api: mayckgomes.com.dateplan.data.remote.api.dates.ApiEditDate
) {

    suspend fun editDate(date: EditDateRequest): mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateResults<Unit> {

        val request = api.editDate(date)

        return when(request){

            is mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateApiResults.Success -> {

                _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateResults.Success(request.data)

            }

            is mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateApiResults.NotFound -> {

                _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateResults.NotFound

            }

            is mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateApiResults.Conflit -> {

                _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateResults.Conflit

            }

            else -> {

                _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateResults.Offline

            }
        }

    }


}
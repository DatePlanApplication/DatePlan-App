package mayckgomes.com.dateplan.domain.useCases.dates

import mayckgomes.com.dateplan.domain.models.date.CreateDateRequest

class CreateDates(
    private val api: mayckgomes.com.dateplan.data.remote.api.dates.ApiCreateDate
) {

    suspend fun createDate(date: CreateDateRequest): mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateResults<Unit> {

        val request = api.createDate(date)

        return when (request){

            is mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateApiResults.Success -> {

                _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateResults.Success(request.data)

            }

            is mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateApiResults.NotFound -> {

                _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateResults.NotFound

            }

            is mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateApiResults.Offline -> {

                _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateResults.Offline

            }

            else -> {

                _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateResults.Offline

            }



        }

    }

}
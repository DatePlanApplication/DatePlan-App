package mayckgomes.com.dateplan.domain.useCases.dates

import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.data.remote.api.dates.ApiConvertToMemory
import mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateResults

class ConvertDateToMemory(
    private val api: ApiConvertToMemory
) {

    suspend fun convert(dateId: Long): DateResults<Unit> {

        val result = api.convert(dateId)

        return when(result){

            is ApiResult.Success -> DateResults.Success(Unit)

            is ApiResult.Conflit -> DateResults.Conflit

            is ApiResult.NetworkError -> DateResults.Offline

            else -> DateResults.Fail

        }

    }

}
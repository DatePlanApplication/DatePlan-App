package mayckgomes.com.dateplan.domain.useCases.user

import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.data.remote.api.user.ApiUpdateTermsOfUse
import mayckgomes.com.dateplan.data.remote.api.user.resultsTypes.UserResults

class UpdateTermsOfUse(
    private val api: ApiUpdateTermsOfUse
) {

    suspend fun update(version: Long, date: String): UserResults<Unit> {

        val result = api.updateTermsOfUse(
            version = version,
            date = date
        )

        return when(result){

            is ApiResult.Success -> {

                UserResults.Success(Unit)

            }

            else -> {

                UserResults.Error

            }

        }

    }

}
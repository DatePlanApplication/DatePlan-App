package mayckgomes.com.dateplan.domain.useCases.user

import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.data.remote.api.user.ApiUpdatePolicyPrivacy
import mayckgomes.com.dateplan.data.remote.api.user.resultsTypes.UserResults

class UpdatePolicyPrivacy(
    private val api: ApiUpdatePolicyPrivacy
) {

    suspend fun update(version: Long, date: String): UserResults<Unit> {

        val result = api.updatePolicyPrivacy(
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
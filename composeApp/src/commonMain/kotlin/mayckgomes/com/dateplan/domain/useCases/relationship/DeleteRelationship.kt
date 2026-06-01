package mayckgomes.com.dateplan.domain.useCases.relationship

import mayckgomes.com.dateplan.core.session.SessionManager
import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.data.remote.api.relationship.ApiDeleteRelationship
import mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipResult
import mayckgomes.com.dateplan.domain.useCases.dates.ScheduleDatesInterface

class DeleteRelationship(
    private val userClass: SessionManager,
    private val api: ApiDeleteRelationship,
    private val alarmManager: ScheduleDatesInterface
) {

    suspend fun deleteRelationship(): RelationshipResult<Unit> {

        val request = api.deleteRelationship()

        return when(request){

            is ApiResult.Success -> {

                alarmManager.deleteAllDateAlarm()

                RelationshipResult.Sucess(Unit)

            }

            is ApiResult.NetworkError -> {

                RelationshipResult.Offline

            }

            is ApiResult.NotFound -> {

                RelationshipResult.NotFound

            }

            else -> {

                RelationshipResult.Error

            }



        }

    }

}
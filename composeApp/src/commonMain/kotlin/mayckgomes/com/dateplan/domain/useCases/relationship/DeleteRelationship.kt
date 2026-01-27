package mayckgomes.com.dateplan.domain.useCases.relationship

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.data.api.relationship.ApiDeleteRelationship
import mayckgomes.com.dateplan.data.api.relationship.resultsTypes.RelationshipApiResult
import mayckgomes.com.dateplan.domain.useCases.dates.ScheduleDatesInterface
import mayckgomes.com.dateplan.user.SessionManager

class DeleteRelationship(
    private val userClass: SessionManager,
    private val api: ApiDeleteRelationship,
    private val alarmManager: ScheduleDatesInterface
) {

    suspend fun deleteRelationship(idRelationship: Int, token: String){

        val request = api.deleteRelationship(
            idRelationship = idRelationship,
            token = token
        )

        if (request == RelationshipApiResult.Success(Unit)){

            userClass.changeRelationshipState(null)

            CoroutineScope(Dispatchers.Main).launch {
                alarmManager.deleteAllDateAlarm()

            }

        }

    }

}
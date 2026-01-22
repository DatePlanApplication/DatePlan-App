package mayckgomes.com.dateplan.domain.useCases.relationship

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.data.api.relationship.ApiDeleteRelationship
import mayckgomes.com.dateplan.data.api.relationship.resultsTypes.RelationshipApiResult
import mayckgomes.com.dateplan.domain.models.user.UserSession
import mayckgomes.com.dateplan.domain.useCases.dates.ScheduleDatesInterface
import mayckgomes.com.dateplan.user.SessionManager

class DeleteRelationship(
    private val user: SessionManager,
    private val api: ApiDeleteRelationship,
    private val alarmManager: ScheduleDatesInterface
) {

    suspend fun deleteRelacionamento(){

        val user = user.actualUser.value as UserSession.Authenticated

        val request = api.deleteRelationship(
            idRelationship = user.user.idRelacionamento!!,
            token = user.user.token
        )

        if (request == RelationshipApiResult.Success(Unit)){

            CoroutineScope(Dispatchers.Main).launch {
                alarmManager.deleteAllCompromissoAlarm()
            }

        }

    }

}
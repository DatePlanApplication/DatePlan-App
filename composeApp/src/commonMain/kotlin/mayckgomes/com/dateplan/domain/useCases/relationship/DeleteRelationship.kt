package mayckgomes.com.dateplan.domain.useCases.relationship

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.core.session.SessionManager
import mayckgomes.com.dateplan.data.remote.api.relationship.ApiDeleteRelationship
import mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipApiResult
import mayckgomes.com.dateplan.domain.useCases.dates.ScheduleDatesInterface

class DeleteRelationship(
    private val userClass: SessionManager,
    private val api: ApiDeleteRelationship,
    private val alarmManager: ScheduleDatesInterface
) {

    suspend fun deleteRelationship() {

        val request = api.deleteRelationship()

        if (request == RelationshipApiResult.Success(Unit)) {

            userClass.changeRelationshipState(null)

            CoroutineScope(Dispatchers.Main).launch {
                alarmManager.deleteAllDateAlarm()

            }

        }

    }

}
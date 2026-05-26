package mayckgomes.com.dateplan.domain.useCases.relationship

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.data.remote.api.relationship.ApiDeleteRelationship
import mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipApiResult
import mayckgomes.com.dateplan.domain.useCases.dates.ScheduleDatesInterface
import mayckgomes.com.dateplan.core.session.SessionManager

class DeleteRelationship(
    private val userClass: SessionManager,
    private val api: mayckgomes.com.dateplan.data.remote.api.relationship.ApiDeleteRelationship,
    private val alarmManager: ScheduleDatesInterface
) {

    suspend fun deleteRelationship(){

        val request = api.deleteRelationship()

        if (request == _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipApiResult.Success(Unit)){

            userClass.changeRelationshipState(null)

            CoroutineScope(Dispatchers.Main).launch {
                alarmManager.deleteAllDateAlarm()

            }

        }

    }

}
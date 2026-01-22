package mayckgomes.com.dateplan.domain.useCases.relationship

import kotlinx.datetime.LocalDate
import mayckgomes.com.dateplan.data.api.relationship.ApiEditRelationshipInitialDay
import mayckgomes.com.dateplan.data.api.relationship.resultsTypes.RelationshipApiResult
import mayckgomes.com.dateplan.domain.models.relationship.RelacionamentoEditInitialDay
import mayckgomes.com.dateplan.domain.models.user.UserSession
import mayckgomes.com.dateplan.domain.repository.RelacionamentoDataBase
import mayckgomes.com.dateplan.domain.useCases.screens.NetworkStatusState
import mayckgomes.com.dateplan.user.SessionManager

class EditRelationshipInitialDay(
    private val userClass: SessionManager,
    private val api: ApiEditRelationshipInitialDay,
    private val repository: RelacionamentoDataBase,
    private val network: NetworkStatusState
) {

    suspend fun editInitialDay(date: LocalDate){

        val user = userClass.actualUser.value as UserSession.Authenticated

        val request = api.editRelationshipInitialDay(
            token = user.user.token,
            relacionamentoEditInitialDay = RelacionamentoEditInitialDay(
                idRelacionamento = user.user.idRelacionamento!!,
                novaData = date.toString()
            )
        )

        when(request){

            is RelationshipApiResult.Success -> {

                network.setIsConected(true)

                repository.updateInitialDay(date.toString())

            }

            else -> {

                network.setIsConected(false)

            }
        }

    }

}
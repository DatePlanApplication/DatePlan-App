package mayckgomes.com.dateplan.domain.useCases.relationship

import kotlinx.datetime.LocalDate
import mayckgomes.com.dateplan.data.remote.api.relationship.ApiEditRelationshipInitialDay
import mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipApiResult
import mayckgomes.com.dateplan.domain.models.relationship.RelationshipEditInitialDay
import mayckgomes.com.dateplan.domain.repository.RelationshipDataBase
import mayckgomes.com.dateplan.domain.repository.WidgetRepository
import mayckgomes.com.dateplan.domain.useCases.network.NetworkStatusState
import mayckgomes.com.dateplan.core.utils.UpdateWidget

class EditRelationshipInitialDay(
    private val api: mayckgomes.com.dateplan.data.remote.api.relationship.ApiEditRelationshipInitialDay,
    private val repository: RelationshipDataBase,
    private val widgetRepository: WidgetRepository,
    private val widget: UpdateWidget,
    private val network: NetworkStatusState
) {

    suspend fun editInitialDay(date: LocalDate){

        val request = api.editRelationshipInitialDay(
            initialDay = RelationshipEditInitialDay(date.toString())
        )

        when(request){

            is mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipApiResult.Success -> {

                network.setIsConected(true)

                repository.updateInitialDay(date.toString())

                widgetRepository.setDayInitial(date.toString())

                widget.update()

            }

            else -> {

                network.setIsConected(false)

            }
        }

    }

}
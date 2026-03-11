package mayckgomes.com.dateplan.domain.useCases.relationship

import kotlinx.datetime.LocalDate
import mayckgomes.com.dateplan.data.api.relationship.ApiEditRelationshipInitialDay
import mayckgomes.com.dateplan.data.api.relationship.resultsTypes.RelationshipApiResult
import mayckgomes.com.dateplan.domain.models.relationship.RelacionamentoEditInitialDay
import mayckgomes.com.dateplan.domain.repository.RelacionamentoDataBase
import mayckgomes.com.dateplan.domain.repository.WidgetRepository
import mayckgomes.com.dateplan.domain.useCases.network.NetworkStatusState
import mayckgomes.com.dateplan.utils.UpdateWidget

class EditRelationshipInitialDay(
    private val api: ApiEditRelationshipInitialDay,
    private val repository: RelacionamentoDataBase,
    private val widgetRepository: WidgetRepository,
    private val widget: UpdateWidget,
    private val network: NetworkStatusState
) {

    suspend fun editInitialDay(date: LocalDate, token: String, idRelationship: Int){

        val request = api.editRelationshipInitialDay(
            token = token,
            relacionamentoEditInitialDay = RelacionamentoEditInitialDay(
                idRelacionamento = idRelationship,
                novaData = date.toString()
            )
        )

        when(request){

            is RelationshipApiResult.Success -> {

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
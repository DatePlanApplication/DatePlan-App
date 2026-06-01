package mayckgomes.com.dateplan.domain.useCases.relationship

import kotlinx.datetime.LocalDate
import mayckgomes.com.dateplan.core.utils.UpdateWidget
import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.data.remote.api.relationship.ApiEditRelationshipInitialDay
import mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipResult
import mayckgomes.com.dateplan.domain.models.relationship.RelationshipEditInitialDay
import mayckgomes.com.dateplan.domain.repository.RelationshipDataBase
import mayckgomes.com.dateplan.domain.repository.WidgetRepository

class EditRelationshipInitialDay(
    private val api: ApiEditRelationshipInitialDay,
    private val repository: RelationshipDataBase,
    private val widgetRepository: WidgetRepository,
    private val widget: UpdateWidget
) {

    suspend fun editInitialDay(date: LocalDate): RelationshipResult<Unit> {

        val request = api.editRelationshipInitialDay(
            initialDay = RelationshipEditInitialDay(date.toString())
        )

        return when (request) {

            is ApiResult.Success -> {

                repository.updateInitialDay(date.toString())

                widgetRepository.setDayInitial(date.toString())

                widget.update()

                RelationshipResult.Sucess(Unit)

            }

            is ApiResult.NotFound -> {

                RelationshipResult.NotFound
            }

            is ApiResult.NetworkError -> {
                RelationshipResult.Offline
            }

            else -> {

                RelationshipResult.Error

            }
        }

    }

}
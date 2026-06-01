package mayckgomes.com.dateplan.domain.useCases.relationship

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.core.utils.UpdateWidget
import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.data.remote.api.relationship.ApiGetRelationship
import mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipResult
import mayckgomes.com.dateplan.domain.models.relationship.RelationshipDomain
import mayckgomes.com.dateplan.domain.repository.RelationshipDataBase
import mayckgomes.com.dateplan.domain.repository.WidgetRepository

class GetRelationship(
    private val api: ApiGetRelationship,
    private val widget: UpdateWidget,
    private val relationshipRepository: RelationshipDataBase,
    private val widgetRepository: WidgetRepository
) {

    val scope = CoroutineScope(Dispatchers.IO)

    suspend fun getRelationship(
        userid: Long,
        userName: String

    ): RelationshipResult<RelationshipDomain> {

        return when (val request = api.getRelationship()) {

            is ApiResult.Success -> {

                val relationship = RelationshipDomain(
                    id = request.data.id,
                    initialDay = request.data.initialDay,
                    idPartner = if (userid == request.data.userId1) request.data.userId2 else request.data.userId1,
                    namePartner = if (userName == request.data.nameUser1) request.data.nameUser2 else request.data.nameUser1

                )

                scope.launch {

                    widgetRepository.setUserName(userName)
                    widgetRepository.setPartnerName(relationship.namePartner)
                    widgetRepository.setDayInitial(relationship.initialDay)

                    widget.update()

                }

                RelationshipResult.Sucess(relationshipRepository.update(relationship))

            }

            is ApiResult.NotFound -> {

                scope.launch {

                    relationshipRepository.clear()
                    widget.update()

                }

                RelationshipResult.NotFound


            }

            is ApiResult.NetworkError -> {

                RelationshipResult.Sucess(relationshipRepository.getAll())

            }

            else -> {

                RelationshipResult.Error

            }

        }


    }

    fun getPartnerName() = relationshipRepository.getPartnerName()

}
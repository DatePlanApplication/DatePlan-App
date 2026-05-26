package mayckgomes.com.dateplan.domain.useCases.relationship

import DatePlan.Relationship
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.data.remote.api.relationship.ApiGetRelationship
import mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipApiResult
import mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipResult
import mayckgomes.com.dateplan.domain.repository.RelationshipDataBase
import mayckgomes.com.dateplan.domain.repository.WidgetRepository
import mayckgomes.com.dateplan.core.utils.UpdateWidget

class GetRelationship(
    private val api: mayckgomes.com.dateplan.data.remote.api.relationship.ApiGetRelationship,
    private val widget: UpdateWidget,
    private val relationshiprepository: RelationshipDataBase,
    private val widgetRepository: WidgetRepository
) {

    val scope = CoroutineScope(Dispatchers.IO)

    suspend fun getRelationship(
        userid: Long,
        userName: String

    ): mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipResult<Relationship> {

        val request = api.getRelationship()

        return when (request) {

            is mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipApiResult.Success -> {

                val relationship = Relationship(
                    id = request.data.id,
                    initial_day = request.data.initialDay,
                    id_partner = if (userid == request.data.userId1) request.data.userId2 else request.data.userId1,
                    name_partner = if (userName == request.data.nameUser1) request.data.nameUser2 else request.data.nameUser1

                )

                scope.launch {

                    relationshiprepository.clear()

                    relationshiprepository.insert(
                        id = relationship.id,
                        initialDay = relationship.initial_day,
                        idPartner = relationship.id_partner,
                        namePartner = relationship.name_partner
                    )

                    widgetRepository.setUserName(userName)
                    widgetRepository.setPartnerName(relationship.name_partner)
                    widgetRepository.setDayInitial(relationship.initial_day)

                    widget.update()

                }

                _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipResult.Have(relationship)

            }

            is mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipApiResult.NotFound -> {

                scope.launch {

                    relationshiprepository.clear()
                    widget.update()

                }

                 _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipResult.DontHave


            }

            else -> {

                 _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipResult.Offline

            }

        }
    }


     fun getRelationshipOffline(): Relationship? {
        return relationshiprepository.getAll()
     }

}
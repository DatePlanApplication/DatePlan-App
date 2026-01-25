package mayckgomes.com.dateplan.domain.useCases.relationship

import DatePlan.Relacionamento
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.data.api.relationship.ApiGetRelationship
import mayckgomes.com.dateplan.data.api.relationship.resultsTypes.RelationshipApiResult
import mayckgomes.com.dateplan.data.api.relationship.resultsTypes.RelationshipResult
import mayckgomes.com.dateplan.domain.models.user.UserSession
import mayckgomes.com.dateplan.domain.repository.RelacionamentoDataBase
import mayckgomes.com.dateplan.user.SessionManager

class GetRelationship(
    private val userClass: SessionManager,
    private val api: ApiGetRelationship,
    private val repository: RelacionamentoDataBase
) {

    val scope = CoroutineScope(Dispatchers.IO)

    suspend fun getRelationship(): RelationshipResult<Relacionamento> {

        val user = userClass.actualUser.value as UserSession.Authenticated

        val request = api.getRelationship(
            idRelationship = user.user.idRelacionamento!!,
            token = user.user.token
        )

        return when (request) {

            is RelationshipApiResult.Success -> {

                val relacionamento = Relacionamento(
                    dataInicial = request.data.dataInicial,
                    idConjuge = if (user.user.publicId == request.data.idUser1) request.data.idUser2 else request.data.idUser1,
                    nomeConjuge = if (user.user.nome == request.data.nomeUser1) request.data.nomeUser2 else request.data.nomeUser1

                )

                scope.launch {

                        repository.clear()

                        repository.insert(
                            dataInicial = relacionamento.dataInicial,
                            idConjuge = relacionamento.idConjuge,
                            nomeConjuge = relacionamento.nomeConjuge
                        )

                }

                RelationshipResult.Have(relacionamento)

            }

            is RelationshipApiResult.NotFound -> {

                 RelationshipResult.DontHave


            }

            else -> {

                 RelationshipResult.Offline

            }

        }
    }


     fun getRelationshipOffline(): Relacionamento? {
        return repository.getAll()
     }

}
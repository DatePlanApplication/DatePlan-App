package mayckgomes.com.dateplan.domain.useCases.relacionamento

import DatePlan.Relacionamento
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.data.api.relacionamento.ApiRelacionamento
import mayckgomes.com.dateplan.data.api.relacionamento.RelationshipApiResult
import mayckgomes.com.dateplan.data.api.relacionamento.RelationshipResult
import mayckgomes.com.dateplan.domain.repository.RelacionamentoDataBase
import mayckgomes.com.dateplan.user.UserClass

class GetRelacionamento(
    private val userClass: UserClass,
    private val apiRelacionamento: ApiRelacionamento,
    private val repository: RelacionamentoDataBase
) {

    val scope = CoroutineScope(Dispatchers.IO)

    suspend fun getRelacionamento(): RelationshipResult<Relacionamento> {

        val request = apiRelacionamento.getRelacionamento(
            idRelacionamento = userClass.actualUser.value.idRelacionamento!!,
            token = userClass.actualUser.value.token!!
        )

        return when (request) {

            is RelationshipApiResult.Success -> {

                val user = userClass.actualUser.value

                val relacionamento = Relacionamento(
                    dataInicial = request.data.dataInicial,
                    idConjuge = if (user.publicId == request.data.idUser1) request.data.idUser2 else request.data.idUser1,
                    nomeConjuge = if (user.nome == request.data.nomeUser1) request.data.nomeUser2 else request.data.nomeUser1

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


     fun getRelacionamentoOffline(): Relacionamento {
        return repository.getAll()
     }

}
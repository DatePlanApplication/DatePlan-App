package mayckgomes.com.dateplan.domain.useCases.relacionamento

import DatePlan.Relacionamento
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.data.api.relacionamento.ApiRelacionamento
import mayckgomes.com.dateplan.data.api.relacionamento.isFail
import mayckgomes.com.dateplan.data.api.relacionamento.isOffline
import mayckgomes.com.dateplan.data.api.relacionamento.isSucess
import mayckgomes.com.dateplan.domain.repository.RelacionamentoDataBase
import mayckgomes.com.dateplan.user.UserClass

class GetRelacionamento(
    private val userClass: UserClass,
    private val apiRelacionamento: ApiRelacionamento,
    private val repository: RelacionamentoDataBase
) {

    val requestResult = apiRelacionamento.result

    val scope = CoroutineScope(Dispatchers.IO)

    suspend fun getRelacionamento(): Relacionamento? {

        val request = apiRelacionamento.getRelacionamento(
            idRelacionamento = userClass.actualUser.value.idRelacionamento!!,
            token = userClass.actualUser.value.token!!
        )

        val requestResult = apiRelacionamento.result


        return when{

            requestResult.value.isSucess() -> {

                val user = userClass.actualUser.value

                val relacionamento = Relacionamento(
                    dataInicial = request!!.dataInicial,
                    idConjuge = if (user.publicId == request.idUser1) request.idUser2 else request.idUser1,
                    nomeConjuge = if (user.nome == request.nomeUser1) request.nomeUser2 else request.nomeUser1

                )

                scope.launch {

                        repository.clear()

                        repository.insert(
                            dataInicial = relacionamento.dataInicial,
                            idConjuge = relacionamento.idConjuge,
                            nomeConjuge = relacionamento.nomeConjuge
                        )

                }

                relacionamento

            }

            requestResult.value.isFail() -> {

                null

            }

            requestResult.value.isOffline() -> {

                repository.getAll()

            }

            else -> {

                null

            }

        }
    }


     fun getRelacionamentoOffline(): Relacionamento {
        return repository.getAll()
    }

    fun getName(): String {

        return repository.getName()
    }

}
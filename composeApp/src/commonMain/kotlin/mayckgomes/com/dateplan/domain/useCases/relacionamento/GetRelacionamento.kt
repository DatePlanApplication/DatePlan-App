package mayckgomes.com.dateplan.domain.useCases.relacionamento

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.data.api.relacionamento.ApiRelacionamento
import mayckgomes.com.dateplan.data.api.relacionamento.isFail
import mayckgomes.com.dateplan.data.api.relacionamento.isOffline
import mayckgomes.com.dateplan.data.api.relacionamento.isSucess
import mayckgomes.com.dateplan.domain.models.relationship.RelacionamentoResponse
import mayckgomes.com.dateplan.domain.repository.RelacionamentoDataBase
import mayckgomes.com.dateplan.user.UserClass

class GetRelacionamento(
    private val userClass: UserClass,
    private val apiRelacionamento: ApiRelacionamento,
    private val repository: RelacionamentoDataBase
) {

    val requestResult = apiRelacionamento.result

    val scope = CoroutineScope(Dispatchers.IO)

    suspend fun getRelacionamento(): RelacionamentoResponse? {

        val request = apiRelacionamento.getRelacionamento(
            idRelacionamento = userClass.actualUser.value.idRelacionamento!!,
            token = userClass.actualUser.value.token!!
        )

        val requestResult = apiRelacionamento.result


        return when{

            requestResult.value.isSucess() -> {

                scope.launch {

                    repository.clear()

                    repository.insert(
                        idUser1 = request!!.idUser1,
                        nomeUser1 = request.nomeUser1,
                        nomeUser2 = request.nomeUser2,
                        idUser2 = request.idUser2,
                        dataInicial = request.dataInicial
                    )

                }

                request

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


     fun getRelacionamentoOffline(): RelacionamentoResponse {
        return repository.getAll()
    }

}
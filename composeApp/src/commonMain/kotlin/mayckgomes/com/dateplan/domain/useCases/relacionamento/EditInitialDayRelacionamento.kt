package mayckgomes.com.dateplan.domain.useCases.relacionamento

import kotlinx.datetime.LocalDate
import mayckgomes.com.dateplan.data.api.relacionamento.ApiRelacionamento
import mayckgomes.com.dateplan.data.api.relacionamento.isSucess
import mayckgomes.com.dateplan.domain.models.relationship.RelacionamentoEditInitialDay
import mayckgomes.com.dateplan.domain.repository.RelacionamentoDataBase
import mayckgomes.com.dateplan.domain.useCases.screens.NetworkScreens
import mayckgomes.com.dateplan.user.UserClass

class EditInitialDayRelacionamento(
    private val userClass: UserClass,
    private val api: ApiRelacionamento,
    private val repository: RelacionamentoDataBase,
    private val network: NetworkScreens
) {

    val requestResult = api.result.value

    suspend fun editInitialDay(date: LocalDate){

        api.editInitialDayRelacionamento(
            token = userClass.actualUser.value.token!!,
            relacionamentoEditInitialDay = RelacionamentoEditInitialDay(
                idRelacionamento = userClass.actualUser.value.idRelacionamento!!,
                novaData = date.toString()
            )
        )

        when{

            requestResult.isSucess() -> {

                network.setIsConected(true)

                repository.updateInitialDay(date.toString())

            }

            else -> {

                network.setIsConected(false)

            }
        }

    }

}
package mayckgomes.com.dateplan.domain.useCases.relacionamento

import kotlinx.datetime.LocalDate
import mayckgomes.com.dateplan.data.api.relacionamento.ApiRelacionamento
import mayckgomes.com.dateplan.data.api.relacionamento.RelationshipApiResult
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

    suspend fun editInitialDay(date: LocalDate){

        val request = api.editInitialDayRelacionamento(
            token = userClass.actualUser.value.token!!,
            relacionamentoEditInitialDay = RelacionamentoEditInitialDay(
                idRelacionamento = userClass.actualUser.value.idRelacionamento!!,
                novaData = date.toString()
            )
        )

        when(request){

            is RelationshipApiResult.Success -> {

                network.setIsConected(true)

                repository.updateInitialDay(date.toString())

            }

            else -> {

                network.setIsConected(false)

            }
        }

    }

}
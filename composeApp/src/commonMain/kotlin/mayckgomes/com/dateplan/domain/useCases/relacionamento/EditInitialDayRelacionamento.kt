package mayckgomes.com.dateplan.domain.useCases.relacionamento

import kotlinx.datetime.LocalDate
import mayckgomes.com.dateplan.data.api.relacionamento.ApiRelacionamento
import mayckgomes.com.dateplan.data.api.relacionamento.RelationshipApiResult
import mayckgomes.com.dateplan.domain.models.relationship.RelacionamentoEditInitialDay
import mayckgomes.com.dateplan.domain.models.user.UserSession
import mayckgomes.com.dateplan.domain.repository.RelacionamentoDataBase
import mayckgomes.com.dateplan.domain.useCases.screens.NetworkScreens
import mayckgomes.com.dateplan.user.SessionManager

class EditInitialDayRelacionamento(
    private val userClass: SessionManager,
    private val api: ApiRelacionamento,
    private val repository: RelacionamentoDataBase,
    private val network: NetworkScreens
) {

    suspend fun editInitialDay(date: LocalDate){

        val user = userClass.actualUser.value as UserSession.Authenticated

        val request = api.editInitialDayRelacionamento(
            token = user.user.token,
            relacionamentoEditInitialDay = RelacionamentoEditInitialDay(
                idRelacionamento = user.user.idRelacionamento!!,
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
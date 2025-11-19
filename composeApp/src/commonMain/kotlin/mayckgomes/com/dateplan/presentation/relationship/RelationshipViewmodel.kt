package mayckgomes.com.dateplan.presentation.relationship

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.datetime.LocalDate
import mayckgomes.com.dateplan.domain.useCases.relacionamento.GetRelacionamento
import mayckgomes.com.dateplan.user.UserClass
import mayckgomes.com.dateplan.utils.DateFormat
import mayckgomes.com.dateplan.utils.DateParse
import network.chaintech.kmp_date_time_picker.utils.now

class RelationshipViewmodel(
    private val userClass: UserClass,
    private val relacionamentoRepository: GetRelacionamento
): ViewModel() {

    val user = userClass.actualUser
    val isConnected = MutableStateFlow(true)


    val relacionamento = relacionamentoRepository.getRelacionamentoOffline()

    val nomePar = relacionamento.nomeConjuge

    val titulo = "${user.value.nome}&${nomePar}"

    val daysTogether = LocalDate.now().toEpochDays() - DateParse(relacionamento.dataInicial).toEpochDays()
    val dayOne = DateFormat(DateParse(relacionamento.dataInicial))
}
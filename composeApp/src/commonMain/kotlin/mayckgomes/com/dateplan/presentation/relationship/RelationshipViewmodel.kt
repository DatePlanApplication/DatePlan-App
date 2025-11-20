package mayckgomes.com.dateplan.presentation.relationship

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.datetime.LocalDate
import mayckgomes.com.dateplan.domain.useCases.relacionamento.EditInitialDayRelacionamento
import mayckgomes.com.dateplan.domain.useCases.relacionamento.GetRelacionamento
import mayckgomes.com.dateplan.user.UserClass
import mayckgomes.com.dateplan.utils.DateParse
import network.chaintech.kmp_date_time_picker.utils.now

class RelationshipViewmodel(
    private val userClass: UserClass,
    private val relacionamentoRepository: GetRelacionamento,
    private val editInitialDay: EditInitialDayRelacionamento
): ViewModel() {

    val user = userClass.actualUser
    val isConnected = MutableStateFlow(true)

    val relacionamento = relacionamentoRepository.getRelacionamentoOffline()

    val nomePar = relacionamento.nomeConjuge

    val titulo = "${user.value.nome}&${nomePar}"

    private val _dayInitial = MutableStateFlow(DateParse(relacionamento.dataInicial))
    val dayInitial = _dayInitial.asStateFlow()

    fun setDayInitial(date: LocalDate){

        _dayInitial.value = date

        viewModelScope.launch{

            editInitialDay.editInitialDay(date)

        }

    }

    private val _daysTogether = MutableStateFlow(LocalDate.now().toEpochDays() - dayInitial.value.toEpochDays())
    val daysTogether = _daysTogether.asStateFlow()


    private val _showDatePicker = MutableStateFlow(false)
    val showDatePicker = _showDatePicker.asStateFlow()

    fun setShowDatePicker(value: Boolean) {

        _showDatePicker.value = value

    }

}
package mayckgomes.com.dateplan.presentation.relationship

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.datetime.LocalDate
import mayckgomes.com.dateplan.domain.useCases.relacionamento.EditInitialDayRelacionamento
import mayckgomes.com.dateplan.domain.useCases.relacionamento.GetRelacionamento
import mayckgomes.com.dateplan.domain.useCases.screens.NetworkScreens
import mayckgomes.com.dateplan.user.UserClass
import mayckgomes.com.dateplan.utils.DateParse

class RelationshipViewmodel(
    private val userClass: UserClass,
    private val relacionamentoRepository: GetRelacionamento,
    private val editInitialDay: EditInitialDayRelacionamento,
    private val networkScreens: NetworkScreens
): ViewModel() {

    val user = userClass.actualUser

    val isConnected = networkScreens.isConected

    val relacionamento = MutableStateFlow(relacionamentoRepository.getRelacionamentoOffline())

    fun updateRelacionamento(){

        setIsLoading(true)

        relacionamento.value = relacionamentoRepository.getRelacionamentoOffline()

        setIsLoading(false)
    }

    val nomePar = relacionamento.value.nomeConjuge

    val titulo = "${user.value.nome}&${nomePar}"


    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    fun setIsLoading(value: Boolean){

        _isLoading.value = value

    }


    private val _dayInitial = MutableStateFlow(DateParse(relacionamento.value.dataInicial))
    val dayInitial = _dayInitial.asStateFlow()

    fun setDayInitial(date: LocalDate){

        _dayInitial.value = date

        viewModelScope.launch{

            editInitialDay.editInitialDay(date)

        }

    }


    private val _showDatePicker = MutableStateFlow(false)
    val showDatePicker = _showDatePicker.asStateFlow()

    fun setShowDatePicker(value: Boolean) {

        _showDatePicker.value = value

    }

}
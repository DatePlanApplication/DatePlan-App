package mayckgomes.com.dateplan.domain.useCases.compromissos

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import mayckgomes.com.dateplan.domain.models.date.CompromissoResponse

class ActualCompromisso {


    private val _compromisso = MutableStateFlow<CompromissoResponse?>(null)
    val compromisso = _compromisso.asStateFlow()

    fun setCompromisso(compromisso: CompromissoResponse){

        _compromisso.value = compromisso

    }

    fun getCompromisso() = _compromisso.value


}
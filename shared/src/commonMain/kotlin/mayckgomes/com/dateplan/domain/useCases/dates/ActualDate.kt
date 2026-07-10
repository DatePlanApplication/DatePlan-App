package mayckgomes.com.dateplan.domain.useCases.dates

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import mayckgomes.com.dateplan.domain.models.date.DateResponse

class ActualDate {


    private val _date = MutableStateFlow<DateResponse?>(null)
    val date = _date.asStateFlow()

    fun setDate(compromisso: DateResponse) {

        _date.value = compromisso

    }

    fun getDate() = _date.value


}
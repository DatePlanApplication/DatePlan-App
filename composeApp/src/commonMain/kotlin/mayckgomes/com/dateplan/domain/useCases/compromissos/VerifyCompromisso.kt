package mayckgomes.com.dateplan.domain.useCases.compromissos

import kotlinx.datetime.LocalDate
import mayckgomes.com.dateplan.domain.repository.CompromissosDataBase

class VerifyCompromisso(
    private val repository: CompromissosDataBase
) {

    fun existsCompromisso(date: LocalDate): Boolean = repository.verifyDate(date)

}
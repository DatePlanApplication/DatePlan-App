package mayckgomes.com.dateplan.domain.useCases.dates

import kotlinx.datetime.LocalDate
import mayckgomes.com.dateplan.domain.repository.DatesDataBase

class VerifyDate(
    private val repository: DatesDataBase
) {

    fun existsCompromisso(date: LocalDate): Boolean = repository.verifyDate(date)

}
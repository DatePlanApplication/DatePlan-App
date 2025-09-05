package mayckgomes.com.dateplan.domain.useCases.compromissos

import mayckgomes.com.dateplan.data.repository.sqldelight.CompromissosDataBase

class VerifyCompromisso(
    private val repository: CompromissosDataBase
) {

    fun existsCompromisso(date: String): Boolean {

        val numberOfDates = repository.verifyDate(date)

        return numberOfDates > 1

    }

}
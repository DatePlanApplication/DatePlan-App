package mayckgomes.com.dateplan.domain.useCases.compromissos

import mayckgomes.com.dateplan.data.api.compromisso.ApiCompromissos
import mayckgomes.com.dateplan.data.api.compromisso.DateApiResults
import mayckgomes.com.dateplan.domain.models.date.comprimissosCreateRequest

class CreateCompromissos(
    private val api: ApiCompromissos
) {

    suspend fun createCompromisso(compromissos: comprimissosCreateRequest): DateApiResults<Unit> {

        return api.createCompromisso(compromissos)

    }

}
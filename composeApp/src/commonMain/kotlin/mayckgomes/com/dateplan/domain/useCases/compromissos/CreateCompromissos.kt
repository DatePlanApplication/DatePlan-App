package mayckgomes.com.dateplan.domain.useCases.compromissos

import mayckgomes.com.dateplan.data.api.compromisso.ApiCompromissos
import mayckgomes.com.dateplan.domain.models.compromisso.comprimissosCreateRequest

class CreateCompromissos(
    private val api: ApiCompromissos
) {

    val resultado = api.resultado

    suspend fun createCompromisso(compromissos: comprimissosCreateRequest){

        api.createCompromisso(compromissos)

    }

}
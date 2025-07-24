package mayckgomes.com.dateplan.domain.useCases.compromissos

import mayckgomes.com.dateplan.data.api.compromisso.ApiCompromissos
import mayckgomes.com.dateplan.domain.models.compromisso.CompromissoEditRequest

class EditCompromissos(
    private val api: ApiCompromissos
) {

    val resultado = api.resultado

    suspend fun EditCompromisso(compromissos: CompromissoEditRequest){

        api.editCompromisso(compromissos)

    }

}
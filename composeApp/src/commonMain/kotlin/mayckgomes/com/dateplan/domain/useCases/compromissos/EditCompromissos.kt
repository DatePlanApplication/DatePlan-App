package mayckgomes.com.dateplan.domain.useCases.compromissos

import mayckgomes.com.dateplan.data.api.compromisso.ApiCompromissos
import mayckgomes.com.dateplan.domain.models.date.CompromissoEditRequest

class EditCompromissos(
    private val api: ApiCompromissos
) {

    suspend fun editCompromisso(compromissos: CompromissoEditRequest) = api.editCompromisso(compromissos)

}
package mayckgomes.com.dateplan.domain.useCases.compromissos

import mayckgomes.com.dateplan.data.api.compromisso.ApiCompromissos
import mayckgomes.com.dateplan.domain.models.compromisso.CompromissoResponse

class GetCompromissos(
    private val api: ApiCompromissos
) {

    suspend fun getCompromissos(idRelacionamento: Int, token:String): List<CompromissoResponse>? {

        return api.getCompromissos(idRelacionamento,token)

    }

}
package mayckgomes.com.dateplan.domain.useCases.compromissos

import mayckgomes.com.dateplan.data.api.compromisso.ApiCompromissos

class DeleteCompromissos(
    private val api: ApiCompromissos
) {

    suspend fun deleteCompromisso(idCompromisso: Int, token: String){

        api.deleteCompromisso(idCompromisso,token)

    }

}
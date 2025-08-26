package mayckgomes.com.dateplan.domain.useCases.compromissos

import mayckgomes.com.dateplan.data.api.compromisso.ApiCompromissos
import mayckgomes.com.dateplan.data.repository.sqldelight.CompromissosDataBase
import mayckgomes.com.dateplan.domain.models.compromisso.CompromissoResponse

class GetCompromissos(
    private val api: ApiCompromissos,
    private val db: CompromissosDataBase
) {

    val data = db.data

    val resultado = api.resultado

    suspend fun getCompromissos(idRelacionamento: Int, token:String): List<CompromissoResponse> {

        val list = api.getCompromissos(idRelacionamento,token)

        db.update(list)

        return db.data.value

    }

    suspend fun getCompromissosOffline():List<CompromissoResponse>{

        db.getAll()

        return db.data.value
    }

}
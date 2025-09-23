package mayckgomes.com.dateplan.domain.useCases.compromissos

import mayckgomes.com.dateplan.data.api.compromisso.ApiCompromissos
import mayckgomes.com.dateplan.domain.models.compromisso.CompromissoResponse
import mayckgomes.com.dateplan.domain.repository.CompromissosDataBase
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

class GetCompromissos(
    private val api: ApiCompromissos,
    private val db: CompromissosDataBase
): KoinComponent {

    val scheduleCompromissos = inject<ScheduleCompromissosInterface>().value

    val data = db.data

    val resultado = api.resultado

    suspend fun getCompromissos(idRelacionamento: Int, token:String): List<CompromissoResponse> {

        val list = api.getCompromissos(idRelacionamento,token)

        db.update(list)

        scheduleCompromissos.setCompromissoAlarm(list)

        return db.data.value

    }

    suspend fun getCompromissosOffline():List<CompromissoResponse>{

        db.getAll()

        return db.data.value
    }

}
package mayckgomes.com.dateplan.domain.useCases.compromissos

import mayckgomes.com.dateplan.data.api.compromisso.ApiCompromissos
import mayckgomes.com.dateplan.data.api.compromisso.DateApiResults
import mayckgomes.com.dateplan.data.api.compromisso.DateResults
import mayckgomes.com.dateplan.domain.models.date.CompromissoResponse
import mayckgomes.com.dateplan.domain.repository.CompromissosDataBase
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

class GetCompromissos(
    private val api: ApiCompromissos,
    private val db: CompromissosDataBase
): KoinComponent {

    val scheduleCompromissos = inject<ScheduleCompromissosInterface>().value

    val repository = db.data

    suspend fun getCompromissos(idRelacionamento: Int, token:String): DateResults<List<CompromissoResponse>> {

        val list = api.getCompromissos(idRelacionamento, token)

        return when(list){

            is DateApiResults.Success -> {

                db.update(list.data)

                scheduleCompromissos.setCompromissoAlarm(list.data)

                DateResults.Success(db.data.value)
            }
            else -> {

                DateResults.Offline

            }
        }

    }

    fun getCompromissosOffline():List<CompromissoResponse>{

        db.getAll()

        return db.data.value
    }

}
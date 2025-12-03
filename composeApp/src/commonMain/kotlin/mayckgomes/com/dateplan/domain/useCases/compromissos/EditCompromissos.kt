package mayckgomes.com.dateplan.domain.useCases.compromissos

import mayckgomes.com.dateplan.data.api.compromisso.ApiCompromissos
import mayckgomes.com.dateplan.data.api.compromisso.DateApiResults
import mayckgomes.com.dateplan.data.api.compromisso.DateResults
import mayckgomes.com.dateplan.domain.models.date.CompromissoEditRequest

class EditCompromissos(
    private val api: ApiCompromissos
) {

    suspend fun editCompromisso(compromissos: CompromissoEditRequest): DateResults<Unit> {

        val request = api.editCompromisso(compromissos)

        return when(request){

            is DateApiResults.Success -> {

                DateResults.Success(request.data)

            }

            is DateApiResults.NotFound -> {

                DateResults.NotFound

            }

            is DateApiResults.Conflit -> {

                DateResults.Conflit

            }

            else -> {

                DateResults.Offline

            }
        }

    }


}
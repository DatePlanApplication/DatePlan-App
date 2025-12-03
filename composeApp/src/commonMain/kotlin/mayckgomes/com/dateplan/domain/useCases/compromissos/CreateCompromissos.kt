package mayckgomes.com.dateplan.domain.useCases.compromissos

import mayckgomes.com.dateplan.data.api.compromisso.ApiCompromissos
import mayckgomes.com.dateplan.data.api.compromisso.DateApiResults
import mayckgomes.com.dateplan.data.api.compromisso.DateResults
import mayckgomes.com.dateplan.domain.models.date.comprimissosCreateRequest

class CreateCompromissos(
    private val api: ApiCompromissos
) {

    suspend fun createCompromisso(compromissos: comprimissosCreateRequest): DateResults<Unit> {

        val request = api.createCompromisso(compromissos)

        return when (request){

            is DateApiResults.Success -> {

                DateResults.Success(request.data)

            }

            is DateApiResults.NotFound -> {

                DateResults.NotFound

            }

            is DateApiResults.Offline -> {

                DateResults.Offline

            }

            else -> {

                DateResults.Offline

            }



        }

    }

}
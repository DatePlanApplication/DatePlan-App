package mayckgomes.com.dateplan.domain.repository

import mayckgomes.com.dateplan.data.repository.sqldelight.DriverFactory
import mayckgomes.com.dateplan.data.repository.sqldelight.createDatabase
import mayckgomes.com.dateplan.domain.models.relacionamento.RelacionamentoResponse

class RelacionamentoDataBase(driverFactory: DriverFactory) {

    private val database = createDatabase(driverFactory)

    suspend fun getAll(): RelacionamentoResponse {

        val relacionamento = database.relacionamentoQueries.get().executeAsOne()

        return RelacionamentoResponse(
            idUser1 = relacionamento.idUser1,
            nomeUser1 = relacionamento.nomeUser1,
            idUser2 = relacionamento.idUser2,
            nomeUser2 = relacionamento.nomeUser2
        )
    }


    suspend fun insert(idUser1: String, nomeUser1: String, nomeUser2: String, idUser2: String){

        clear()

        database.relacionamentoQueries.insert(
            nomeUser1 = nomeUser1,
            idUser1 = idUser1,
            nomeUser2 = nomeUser2,
            idUser2 = idUser2
        )

    }

    suspend fun clear(){

        database.relacionamentoQueries.clear()

    }

}
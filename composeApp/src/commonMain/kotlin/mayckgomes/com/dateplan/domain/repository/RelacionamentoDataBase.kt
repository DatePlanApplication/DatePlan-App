package mayckgomes.com.dateplan.domain.repository

import mayckgomes.com.dateplan.data.repository.sqldelight.DriverFactory
import mayckgomes.com.dateplan.data.repository.sqldelight.createRelacionamentoDatabase
import mayckgomes.com.dateplan.domain.models.relationship.RelacionamentoResponse

class RelacionamentoDataBase(driverFactory: DriverFactory) {

    private val database = createRelacionamentoDatabase(driverFactory)

    fun getAll(): RelacionamentoResponse {

        val relacionamento = database.getAll().executeAsOne()

        return RelacionamentoResponse(
            idUser1 = relacionamento.idUser1,
            nomeUser1 = relacionamento.nomeUser1,
            idUser2 = relacionamento.idUser2,
            nomeUser2 = relacionamento.nomeUser2,
            dataInicial = relacionamento.dataInicial
        )
    }


    fun insert(idUser1: String, nomeUser1: String, nomeUser2: String, idUser2: String, dataInicial: String){

        clear()

        database.insert(
            nomeUser1 = nomeUser1,
            idUser1 = idUser1,
            nomeUser2 = nomeUser2,
            idUser2 = idUser2,
            dataInicial = dataInicial
        )

    }

    fun clear(){

        database.clear()

    }

}
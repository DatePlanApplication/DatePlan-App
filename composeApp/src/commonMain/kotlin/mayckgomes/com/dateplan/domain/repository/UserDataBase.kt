package mayckgomes.com.dateplan.domain.repository

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import mayckgomes.com.dateplan.data.repository.sqldelight.DriverFactory
import mayckgomes.com.dateplan.data.repository.sqldelight.createDatabase
import mayckgomes.com.dateplan.domain.models.user.UserModel

class UserDataBase(driverFactory: DriverFactory) {

    private val database = createDatabase(driverFactory)

    private val scope = CoroutineScope(Dispatchers.IO)

    fun getUser(): UserModel {

        val dbUser = database.userQueries.getUser().executeAsOne()

        return UserModel(
            id = dbUser.id.toInt(),
            publicId = dbUser.publicId,
            nome = dbUser.nome,
            token = dbUser.token,
            idRelacionamento = dbUser.idRelacionamento!!.toInt(),
            plano = dbUser.plano
        )
    }

    suspend fun setUser(id: Int, publicId: String, nome: String, token: String, idRelacionamento: Int?, plano: String){

        clearUser()

        database.userQueries.insertUser(
            id = id.toLong(),
            publicId = publicId,
            nome = nome,
            token = token,
            idRelacionamento = idRelacionamento?.toLong(),
            plano = plano
        )
    }

    suspend fun clearUser(){
        database.userQueries.clear()
    }

    suspend fun updateRelacionamento(value: Int?){

        database.userQueries.updateRelacionamento(value?.toLong())

    }

}
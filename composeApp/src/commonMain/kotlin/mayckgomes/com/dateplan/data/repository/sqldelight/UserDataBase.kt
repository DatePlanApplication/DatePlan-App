package mayckgomes.com.dateplan.data.repository.sqldelight

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import mayckgomes.com.dateplan.user.model.UserModel

class UserDataBase(driverFactory: DriverFactory) {

    private val database = createDatabase(driverFactory)

    private val scope = CoroutineScope(Dispatchers.IO)

    fun getUser(): UserModel {

        val dbUser = database.userQueries.getUser().executeAsOne()

        return UserModel(
            id = dbUser.id.toInt(),
            publicId = dbUser.publicId,
            nome = dbUser.nome,
            token = "",
            idRelacionamento = dbUser.idRelacionamento!!.toInt(),
            plano = dbUser.plano
        )
    }

    suspend fun setUser(id: Int, publicId: String, nome: String, idRelacionamento: Int?, plano: String){

        clearUser()

        database.userQueries.insertUser(
            id = id.toLong(),
            publicId = publicId,
            nome = nome,
            idRelacionamento = idRelacionamento?.toLong(),
            plano = plano
        )
    }

    suspend fun clearUser(){
        database.userQueries.clear()
    }

}
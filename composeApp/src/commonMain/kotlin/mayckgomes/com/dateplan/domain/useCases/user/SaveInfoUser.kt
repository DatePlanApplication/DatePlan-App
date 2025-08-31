package mayckgomes.com.dateplan.domain.useCases.user

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.data.repository.sqldelight.UserDataBase
class SaveInfoUser(
    private val repository: UserDataBase
) {

    val scope = CoroutineScope(Dispatchers.IO)

    fun saveUser(id: Int, publicId: String, nome: String, token: String, idRelacionamento: Int?, plano: String){

        scope.launch{

            repository.setUser(
                id,
                publicId,
                nome,
                token,
                idRelacionamento,
                plano
            )
        }

    }

}
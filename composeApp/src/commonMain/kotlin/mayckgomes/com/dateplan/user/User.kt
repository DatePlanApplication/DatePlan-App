package mayckgomes.com.dateplan.user

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.user.model.UserModel
import mayckgomes.com.dateplan.user.repository.UserLoginRepository

class UserClass(
    private val repository: UserLoginRepository
){

    private val _actualUser = MutableStateFlow(
        UserModel(
            id = null,
            publicId = null,
            nome = null,
            token = null,
            idRelacionamento = null,
            plano = null
        )
    )
    val actualUser = _actualUser.asStateFlow()

    fun loginUser(
        user: UserModel,
        email: String,
        senha: String
    ){
        _actualUser.value = user

        CoroutineScope(Dispatchers.IO).launch {

              repository.saveLoginData(email,senha)

        }
    }

    fun loginOfflineUser(
        user: UserModel
    ){
        _actualUser.value = user
    }

    suspend fun logoutUser(){
        repository.saveLoginData("","")

        _actualUser.value = UserModel(
            id = null,
            publicId = null,
            nome = null,
            token = null,
            idRelacionamento = null,
            plano = null
        )
    }

    fun changeRelacionamentoState(state: Int? = null){

        _actualUser.value = UserModel(
            id = _actualUser.value.id,
            publicId = _actualUser.value.publicId,
            nome = _actualUser.value.nome,
            token = _actualUser.value.token,
            idRelacionamento = state,
            plano = _actualUser.value.plano
        )

    }

    fun changeName(newName: String){
        _actualUser.value = UserModel(
            id = _actualUser.value.id,
            publicId = _actualUser.value.publicId,
            nome = newName,
            token = _actualUser.value.token,
            idRelacionamento = _actualUser.value.idRelacionamento,
            plano = _actualUser.value.plano
        )
    }

}

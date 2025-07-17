package mayckgomes.com.dateplan.user

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import mayckgomes.com.dateplan.user.model.UserModel

class UserClass(){

    private val _actualUser = MutableStateFlow(
        UserModel(
            id = null,
            nome = null,
            token = null,
            idRelacionamento = null
        )
    )
    val actualUser = _actualUser.asStateFlow()

    fun loginUser(user: UserModel){
        _actualUser.value = user
    }

    fun logoutUser(){
        _actualUser.value = UserModel(
            id = null,
            nome = null,
            token = null,
            idRelacionamento = null
        )
    }

}

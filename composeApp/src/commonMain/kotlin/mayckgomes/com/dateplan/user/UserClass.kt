package mayckgomes.com.dateplan.user

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.domain.models.user.UserModel
import mayckgomes.com.dateplan.domain.repository.UserLoginRepository
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject
import kotlin.getValue

open class UserClass: KoinComponent {

    val _actualUser = MutableStateFlow(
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

    fun setActualUser(value: UserModel){

        _actualUser.value = value

    }

    val repository by inject<UserLoginRepository>()

    fun loginOnlineUser(
        user: UserModel,
        email: String,
        senha: String
    ){
        setActualUser(user)

        CoroutineScope(Dispatchers.IO).launch {

            repository.saveLoginData(email,senha)

        }
    }

    fun loginOfflineUser(
        user: UserModel
    ){
        setActualUser(user)
    }

    suspend fun logoutUser(){
        repository.saveLoginData("","")

        setActualUser(UserModel(
            id = null,
            publicId = null,
            nome = null,
            token = null,
            idRelacionamento = null,
            plano = null
        ))
    }

}

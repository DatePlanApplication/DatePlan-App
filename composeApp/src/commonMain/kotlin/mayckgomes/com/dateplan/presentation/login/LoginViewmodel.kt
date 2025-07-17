package mayckgomes.com.dateplan.presentation.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.data.api.ApiLoginUser
import mayckgomes.com.dateplan.domain.models.LoginResult
import mayckgomes.com.dateplan.domain.useCases.LoginUser
import mayckgomes.com.dateplan.user.UserClass
import mayckgomes.com.dateplan.user.model.UserLoginRequest
import mayckgomes.com.dateplan.user.model.UserModel

class LoginViewmodel(
    private val loginUser: LoginUser
): ViewModel() {

    private val _email = MutableStateFlow("")
    val email = _email.asStateFlow()

    fun emailChange(string: String){ _email.value = string }



    private val _senha = MutableStateFlow("")
    val senha = _senha.asStateFlow()

    fun senhaChange(string: String){ _senha.value = string }



    private val _show = MutableStateFlow(false)
    val show = _show.asStateFlow()

    fun showChange(){ _show.value = !_show.value }



    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    fun isLoadingTrue(){ _isLoading.value = true }
    fun isLoadingFalse(){ _isLoading.value = false }

    val resultado = loginUser.resultado

    fun login(){

        viewModelScope.launch{
            isLoadingTrue()

            loginUser.login(email.value, senha.value)

            isLoadingFalse()
        }

    }

    fun clearResult(){
        loginUser.resultadoNone()
    }

}
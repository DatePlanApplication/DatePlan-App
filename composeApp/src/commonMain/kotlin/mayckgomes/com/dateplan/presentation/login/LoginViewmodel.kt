package mayckgomes.com.dateplan.presentation.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.domain.models.LoginResult
import mayckgomes.com.dateplan.domain.models.isSucess
import mayckgomes.com.dateplan.domain.useCases.LoginUser

class LoginViewmodel(
    private val loginUser: LoginUser
): ViewModel() {

    private val _email = MutableStateFlow("")
    val email = _email.asStateFlow()

    fun emailChange(string: String){ _email.value = string.trim() }



    private val _senha = MutableStateFlow("")
    val senha = _senha.asStateFlow()

    fun senhaChange(string: String){ _senha.value = string.trim() }



    private val _show = MutableStateFlow(false)
    val show = _show.asStateFlow()

    fun showChange(){ _show.value = !_show.value }



    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    fun isLoadingTrue(){ _isLoading.value = true }
    fun isLoadingFalse(){ _isLoading.value = false }


    val resultadoRequest = loginUser.resultado


    private val _resultado = MutableStateFlow(LoginResult.None)
    val resultado = _resultado.asStateFlow()

    fun resultadoNone(){ _resultado.value = LoginResult.None }
    fun resultadoSucess(){ _resultado.value = LoginResult.Sucess }
    fun resultadoFail(){ _resultado.value = LoginResult.Fail }


    fun validLogin() {

        resultadoNone()

        if (email.value.isNotEmpty() && senha.value.isNotEmpty()){
            resultadoSucess()
        } else {
            resultadoFail()
        }
    }

    fun login(){

        validLogin()

        if (resultado.value.isSucess()){
            viewModelScope.launch {
                isLoadingTrue()

                loginUser.login(email.value, senha.value)

                isLoadingFalse()
            }
        }
    }

    fun clearResults(){
        loginUser.clearResult()
    }

}
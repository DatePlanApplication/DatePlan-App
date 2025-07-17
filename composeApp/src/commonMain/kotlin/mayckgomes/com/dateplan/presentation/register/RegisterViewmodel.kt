package mayckgomes.com.dateplan.presentation.register

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.domain.models.LoginResult
import mayckgomes.com.dateplan.domain.models.RegisterResult
import mayckgomes.com.dateplan.domain.models.isSucess
import mayckgomes.com.dateplan.domain.useCases.RegisterUser

class RegisterViewmodel(
    private val registerUser: RegisterUser
): ViewModel() {

    private val _nome = MutableStateFlow("")
    val nome = _nome.asStateFlow()

    fun nomeChange(string: String){ _nome.value = string.trim() }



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


    val resultadoRequest = registerUser.resultado

    private val _resultado = MutableStateFlow(RegisterResult.None)
    val resultado = _resultado.asStateFlow()

    fun resultadoNone(){ _resultado.value = RegisterResult.None }
    fun resultadoSucess(){ _resultado.value = RegisterResult.Sucess }
    fun resultadoFail(){ _resultado.value = RegisterResult.Fail }


    fun validRegister(){

        resultadoNone()

        if (nome.value.isNotEmpty() && (email.value.isNotEmpty() && '@' in email.value) && senha.value.isNotEmpty()){
            resultadoSucess()
        } else {
            resultadoFail()
        }

    }

    fun register(){

        validRegister()

        if(resultado.value.isSucess()) {
            viewModelScope.launch {

                isLoadingTrue()

                registerUser.register(
                    nome.value,
                    email.value,
                    senha.value
                )

                isLoadingFalse()

            }
        }

    }

    fun clearResults(){

        registerUser.clearResults()

    }

}
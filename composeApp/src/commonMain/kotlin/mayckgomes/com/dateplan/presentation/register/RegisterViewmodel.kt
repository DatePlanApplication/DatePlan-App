package mayckgomes.com.dateplan.presentation.register

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.data.api.ApiRegisterUser
import mayckgomes.com.dateplan.domain.models.RegisterResult
import mayckgomes.com.dateplan.user.UserClass
import mayckgomes.com.dateplan.user.model.UserModel
import mayckgomes.com.dateplan.user.model.UserRegisterRequest

class RegisterViewmodel(
    private val apiRegister: ApiRegisterUser,
    private val user: UserClass
): ViewModel() {

    private val _nome = MutableStateFlow("")
    val nome = _nome.asStateFlow()

    fun nomeChange(string: String){ _nome.value = string }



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



    private val _resultado = MutableStateFlow<RegisterResult>(RegisterResult.None)
    val resultado = _resultado.asStateFlow()

    fun resultadoNone(){ _resultado.value = RegisterResult.None }
    fun resultadoFail(){ _resultado.value = RegisterResult.Fail }
    fun resultadoSucess(){ _resultado.value = RegisterResult.Sucess }



    fun register(){

        _resultado.value = RegisterResult.None


        viewModelScope.launch{

            isLoadingTrue()

            val resultado = apiRegister.registerUser(

                UserRegisterRequest(
                    _nome.value,
                    _email.value,
                    _senha.value
                )
            )

            if (resultado != null){

                user.loginUser(
                    UserModel(
                        id = resultado.id,
                        token = resultado.token,
                        idRelacionamento = resultado.idRelacionamento
                    )
                )

                resultadoSucess()

            } else {

                resultadoFail()

            }

            isLoadingFalse()

        }

    }

}
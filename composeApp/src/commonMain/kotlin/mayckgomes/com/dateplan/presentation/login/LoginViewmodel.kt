package mayckgomes.com.dateplan.presentation.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.data.remote.api.auth.login.resultsTypes.LoginResults
import mayckgomes.com.dateplan.domain.useCases.login.LoginUser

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


    private val _loginState = MutableStateFlow<mayckgomes.com.dateplan.data.remote.api.auth.login.resultsTypes.LoginResults<Unit>?>(null)
    val loginState = _loginState.asStateFlow()


    fun login(){

        viewModelScope.launch {
            isLoadingTrue()

            val request = loginUser.login(email.value, senha.value)

            when(request){
                is mayckgomes.com.dateplan.data.remote.api.auth.login.resultsTypes.LoginResults.Sucess -> {
                    _loginState.value = _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.auth.login.resultsTypes.LoginResults.Sucess(Unit)
                }
                is mayckgomes.com.dateplan.data.remote.api.auth.login.resultsTypes.LoginResults.NotFound -> {
                    _loginState.value = _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.auth.login.resultsTypes.LoginResults.NotFound
                }
                is mayckgomes.com.dateplan.data.remote.api.auth.login.resultsTypes.LoginResults.Offline -> {
                    _loginState.value = _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.auth.login.resultsTypes.LoginResults.Offline

                }
            }

            isLoadingFalse()
        }

    }

}
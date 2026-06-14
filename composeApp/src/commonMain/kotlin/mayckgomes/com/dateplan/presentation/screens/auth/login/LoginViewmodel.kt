package mayckgomes.com.dateplan.presentation.screens.auth.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.data.remote.api.auth.login.resultsTypes.LoginResults
import mayckgomes.com.dateplan.domain.useCases.auth.GoogleLoginUser
import mayckgomes.com.dateplan.domain.useCases.auth.LoginUser
import mayckgomes.com.dateplan.domain.useCases.google.GoogleAuthCredentials

class LoginViewmodel(
    private val loginUser: LoginUser,
    private val googleLoginUser: GoogleLoginUser,
    private val googleCredentials: GoogleAuthCredentials
) : ViewModel() {

    private val _email = MutableStateFlow("")
    val email = _email.asStateFlow()

    fun emailChange(string: String) {
        _email.value = string.trim()
    }


    private val _password = MutableStateFlow("")
    val password = _password.asStateFlow()

    fun passwordChange(string: String) {
        _password.value = string.trim()
    }


    private val _show = MutableStateFlow(false)
    val show = _show.asStateFlow()

    fun showChange() {
        _show.value = !_show.value
    }


    private val _isLoadingGoogle = MutableStateFlow(false)
    val isLoadingGoogle = _isLoadingGoogle.asStateFlow()

    fun setIsLoadingGoogle(value: Boolean){
        _isLoadingGoogle.value = value
    }


    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    fun setIsLoading(value: Boolean){
        _isLoading.value = value
    }

    private val _showConflictEmail = MutableStateFlow(false)
    val showConflictEmail = _showConflictEmail.asStateFlow()
    
    fun setshowConflictEmail(value: Boolean){
    
        _showConflictEmail.value = value
    
    }

    private val _loginState = MutableStateFlow<LoginResults<Unit>?>(null)
    val loginState = _loginState.asStateFlow()


    fun login() {

        viewModelScope.launch {
            setIsLoading(true)

            val request = loginUser.login(email.value, password.value)

            when (request) {
                is LoginResults.Sucess -> {
                    _loginState.value = LoginResults.Sucess(Unit)
                }

                is LoginResults.NotFound -> {
                    _loginState.value = LoginResults.NotFound
                }

                is LoginResults.Offline -> {
                    _loginState.value = LoginResults.Offline

                }

                else -> {
                    _loginState.value = LoginResults.Error
                }
            }

            setIsLoading(false)
        }

    }

    fun googleGetCredentials(
        onSucess: () -> Unit
    ){
        viewModelScope.launch{

            setIsLoadingGoogle(true)

            val request = googleCredentials.getCredentials()

            when(request){

                is LoginResults.Sucess -> {

                    val result = googleLoginUser.login(credentials = request.data)

                    when(result){

                        is LoginResults.Sucess -> { onSucess() }

                        is LoginResults.Conflict -> { setshowConflictEmail(true) }

                        is LoginResults.Offline -> {

                            _loginState.value = LoginResults.Offline

                        }

                        else -> {

                            _loginState.value = LoginResults.Error

                        }

                    }

                }

                is LoginResults.Offline -> {

                    _loginState.value = LoginResults.Offline

                }

                else -> {

                    _loginState.value = LoginResults.Error

                }

            }

            setIsLoadingGoogle(false)

        }
    }

}
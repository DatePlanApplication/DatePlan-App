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


    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    fun isLoadingTrue() {
        _isLoading.value = true
    }

    fun isLoadingFalse() {
        _isLoading.value = false
    }


    private val _loginState = MutableStateFlow<LoginResults<Unit>?>(null)
    val loginState = _loginState.asStateFlow()


    fun login() {

        viewModelScope.launch {
            isLoadingTrue()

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

                is LoginResults.Error -> {
                    _loginState.value = LoginResults.Error
                }
            }

            isLoadingFalse()
        }

    }

}
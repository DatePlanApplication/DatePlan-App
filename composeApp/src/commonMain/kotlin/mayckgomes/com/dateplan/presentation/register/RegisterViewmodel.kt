package mayckgomes.com.dateplan.presentation.register

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.data.remote.api.auth.register.resultsTypes.RegisterResults
import mayckgomes.com.dateplan.domain.useCases.register.RegisterUser

class RegisterViewmodel(
    private val registerUser: RegisterUser
) : ViewModel() {

    private val _name = MutableStateFlow("")
    val name = _name.asStateFlow()

    fun nameChange(string: String) {
        _name.value = string
    }


    private val _email = MutableStateFlow("")
    val email = _email.asStateFlow()

    fun emailChange(string: String) {
        _email.value = string
    }


    private val _password = MutableStateFlow("")
    val password = _password.asStateFlow()

    fun passwordChange(string: String) {
        _password.value = string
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


    private val _showPP = MutableStateFlow(false)
    val showPP = _showPP.asStateFlow()

    fun setShowPP(state: Boolean) {
        _showPP.value = state
    }


    private val _acceptPP = MutableStateFlow(false)
    val acceptPP = _acceptPP.asStateFlow()

    fun setacceptPP() {
        _acceptPP.value = !_acceptPP.value
    }

    private val _registerState = MutableStateFlow<RegisterResults<Unit>?>(null)
    val registerState = _registerState.asStateFlow()


    fun register() {

        viewModelScope.launch {

            isLoadingTrue()

            val request = registerUser.register(
                name.value.trim(),
                email.value.trim(),
                password.value.trim()
            )

            _registerState.value = request

            isLoadingFalse()

        }

    }

}
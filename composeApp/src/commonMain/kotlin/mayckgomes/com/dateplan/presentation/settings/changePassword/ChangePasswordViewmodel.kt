package mayckgomes.com.dateplan.presentation.settings.changePassword

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.data.api.user.resultsTypes.UserResults
import mayckgomes.com.dateplan.domain.models.user.User
import mayckgomes.com.dateplan.domain.models.user.UserSession
import mayckgomes.com.dateplan.domain.useCases.screens.NetworkStatusState
import mayckgomes.com.dateplan.domain.useCases.user.PasswordUpdateUser
import mayckgomes.com.dateplan.user.SessionManager

class ChangePasswordViewmodel(
    userClass: SessionManager,
    private val changePasswordUseCase: PasswordUpdateUser,
    private val networkStatusState: NetworkStatusState
): ViewModel() {

    val user: StateFlow<User> =
        userClass.actualUser
            .map { (it as UserSession.Authenticated).user }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.Eagerly,
                initialValue = (userClass.actualUser.value as UserSession.Authenticated).user
            )

    private val _password = MutableStateFlow("")
    val password = _password.asStateFlow()

    fun changePassword(value: String){
        _password.value = value
    }

    private val _showPassword = MutableStateFlow(false)
    val showPassword = _showPassword.asStateFlow()

    fun setShowPassword(value: Boolean){
        _showPassword.value = value
    }

    private val _showErrorMessage = MutableStateFlow(false)
    val showErrorMessage = _showErrorMessage.asStateFlow()

    fun setShowErrorMessage(value: Boolean){
        _showErrorMessage.value = value
    }

    private val _showSucessMessage = MutableStateFlow(false)
    val showSucessMessage = _showSucessMessage.asStateFlow()

    fun setShowSucessMessage(value: Boolean){
        _showSucessMessage.value = value
    }

    fun setNewPassword(){

        setShowErrorMessage(false)
        setShowSucessMessage(false)


        viewModelScope.launch{

            val request = changePasswordUseCase.updatePassword(
                newPassword = password.value,
                token = user.value.token,
                userId = user.value.id
            )

            when(request){

                is UserResults.Success -> {

                    networkStatusState.setIsConected(true)

                    setShowErrorMessage(false)

                    setShowSucessMessage(true)

                }

                else -> {

                    networkStatusState.setIsConected(false)

                    setShowSucessMessage(false)

                    setShowErrorMessage(true)

                }
            }

        }

    }

}
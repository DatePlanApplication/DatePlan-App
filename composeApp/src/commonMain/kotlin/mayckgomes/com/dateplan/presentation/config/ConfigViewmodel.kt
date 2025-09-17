package mayckgomes.com.dateplan.presentation.config

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.domain.repository.UserTimeNotification
import mayckgomes.com.dateplan.domain.useCases.user.NameUpdateUser
import mayckgomes.com.dateplan.domain.useCases.user.PasswordUpdateUser

class ConfigViewmodel(
    private val nameUpdateUseCase: NameUpdateUser,
    private val passwordUpdateUseCase: PasswordUpdateUser,
    private val userTimeNotification: UserTimeNotification
): ViewModel() {

    val timeNotificationOption = userTimeNotification.timeNotificationOptionFlow

    private val _name = MutableStateFlow("")
    val name = _name.asStateFlow()

    fun updateName(value: String){ _name.value = value }



    private val _password = MutableStateFlow("")
    val password = _password.asStateFlow()

    fun updatePassword(value: String){ _password.value = value }



    private val _showProfileConfig = MutableStateFlow(false)
    val showProfileConfig = _showProfileConfig.asStateFlow()

    fun updateShowProfileConfig(value: Boolean){ _showProfileConfig.value = value }



    private val _showNotificationConfig = MutableStateFlow(false)
    val showNotificationConfig = _showNotificationConfig.asStateFlow()

    fun updateShowNotificationConfig(value: Boolean){ _showNotificationConfig.value = value }



    private val _showPassword = MutableStateFlow(false)
    val showPassword = _showPassword.asStateFlow()

    fun updateShowPassword(value: Boolean){ _showPassword.value = value }



    fun updateName(){
        nameUpdateUseCase.updateName(_name.value.trim())
    }

    fun updatePassword(){
        passwordUpdateUseCase.updatePassword(_password.value.trim())
    }


    fun changeTimeNotification(option: Int){
        viewModelScope.launch {
            userTimeNotification.setTimeNotification(option)
        }
    }


}
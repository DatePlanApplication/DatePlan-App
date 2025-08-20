package mayckgomes.com.dateplan.presentation.profileUpdate

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import mayckgomes.com.dateplan.domain.useCases.user.NameUpdateUser
import mayckgomes.com.dateplan.domain.useCases.user.PasswordUpdateUser

class ProfileUpdateViewmodel(
    private val nameUpdateUseCase: NameUpdateUser,
    private val passwordUpdateUseCase: PasswordUpdateUser
): ViewModel() {

    private val _name = MutableStateFlow("")
    val name = _name.asStateFlow()

    fun updateName(value: String){ _name.value = value }

    private val _password = MutableStateFlow("")
    val password = _password.asStateFlow()

    fun updatePassword(value: String){ _password.value = value }

    private val _showPassword = MutableStateFlow(false)
    val showPassword = _showPassword.asStateFlow()

    fun updateShowPassword(value: Boolean){ _showPassword.value = value }


    fun updateName(){
        nameUpdateUseCase.updateName(_name.value.trim())
    }

    fun updatePassword(){
        passwordUpdateUseCase.updatePassword(_password.value.trim())
    }

}
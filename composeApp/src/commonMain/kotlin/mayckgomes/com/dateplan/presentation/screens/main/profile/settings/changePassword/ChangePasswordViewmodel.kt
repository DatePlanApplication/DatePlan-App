package mayckgomes.com.dateplan.presentation.screens.main.profile.settings.changePassword

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.filterIsInstance
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.core.network.NetworkStatusUseCase
import mayckgomes.com.dateplan.core.session.SessionManager
import mayckgomes.com.dateplan.data.remote.api.user.resultsTypes.UserResults
import mayckgomes.com.dateplan.domain.models.user.User
import mayckgomes.com.dateplan.domain.models.user.UserSession
import mayckgomes.com.dateplan.domain.useCases.user.PasswordUpdateUser

class ChangePasswordViewmodel(
    userClass: SessionManager,
    networkStatusUseCase: NetworkStatusUseCase,
    private val changePasswordUseCase: PasswordUpdateUser
) : ViewModel() {

    val user: StateFlow<User> =
        userClass.actualUser
            .filterIsInstance<UserSession.Authenticated>()
            .map { it.user }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.Eagerly,
                initialValue = User.EMPTY
            )

    val network = networkStatusUseCase.asStateFlow()

    private val _password = MutableStateFlow("")
    val password = _password.asStateFlow()

    fun changePassword(value: String) {
        _password.value = value
    }

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    fun setIsLoading(value: Boolean) {
        _isLoading.value = value
    }

    private val _showPassword = MutableStateFlow(false)
    val showPassword = _showPassword.asStateFlow()

    fun setShowPassword(value: Boolean) {
        _showPassword.value = value
    }

    private val _showOfflineErrorMessage = MutableStateFlow(false)
    val showOfflineErrorMessage = _showOfflineErrorMessage.asStateFlow()

    fun setShowOfflineErrorMessage(value: Boolean) {
        _showOfflineErrorMessage.value = value
    }

    private val _showSucessMessage = MutableStateFlow(false)
    val showSucessMessage = _showSucessMessage.asStateFlow()

    fun setShowSucessMessage(value: Boolean) {
        _showSucessMessage.value = value
    }

    fun setNewPassword(
        onSucess: () -> Unit
    ) {

        setShowOfflineErrorMessage(false)
        setShowSucessMessage(false)

        viewModelScope.launch {

            setIsLoading(true)

            val request = changePasswordUseCase.updatePassword(
                newPassword = password.value
            )

            when (request) {

                is UserResults.Success -> {

                    setShowOfflineErrorMessage(false)

                    setShowSucessMessage(true)

                    onSucess()

                }

                is UserResults.Offline -> {

                    setShowSucessMessage(false)

                    setShowOfflineErrorMessage(true)

                }

                else -> {}
            }

            setIsLoading(false)

        }

    }

}
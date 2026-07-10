package mayckgomes.com.dateplan.presentation.screens.main.profile.profile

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
import mayckgomes.com.dateplan.core.network.NetworkStatus
import mayckgomes.com.dateplan.core.network.NetworkStatusUseCase
import mayckgomes.com.dateplan.core.network.isOnline
import mayckgomes.com.dateplan.core.session.SessionManager
import mayckgomes.com.dateplan.data.remote.api.user.resultsTypes.UserResults
import mayckgomes.com.dateplan.domain.models.user.User
import mayckgomes.com.dateplan.domain.models.user.UserSession
import mayckgomes.com.dateplan.domain.repository.ThemeRepository
import mayckgomes.com.dateplan.domain.repository.UserTimeNotificationRepository
import mayckgomes.com.dateplan.domain.useCases.user.DeleteUser
import mayckgomes.com.dateplan.domain.useCases.user.LogoutUser

class ProfileViewmodel(
    private val userClass: SessionManager,
    private val deleteUser: DeleteUser,
    private val logoutUsecase: LogoutUser,
    networkUseCase: NetworkStatusUseCase,
    themeRepository: ThemeRepository,
    notificationsRepository: UserTimeNotificationRepository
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

    private val network = networkUseCase.asStateFlow()

    val isOnline = network
        .map { it == NetworkStatus.Online }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.Eagerly,
            initialValue = network.value.isOnline()
        )

    val actualTheme = themeRepository.actualThemeFlow

    val actualTime = notificationsRepository.timeNotificationOptionFlow

    private val _needCopy = MutableStateFlow(false)
    val needCopy = _needCopy.asStateFlow()

    fun needCopyTrue() {
        _needCopy.value = true
    }

    fun needCopyFalse() {
        _needCopy.value = false
    }

    private val _showEditNameBottomSheet = MutableStateFlow(false)
    val showEditNameBottomSheet = _showEditNameBottomSheet.asStateFlow()

    fun setShowEditNameBottomSheet(value: Boolean) {
        _showEditNameBottomSheet.value = value
    }

    private val _showChangePasswordBottomSheet = MutableStateFlow(false)
    val showChangePasswordBottomSheet = _showChangePasswordBottomSheet.asStateFlow()

    fun setShowChangePasswordBottomSheet(value: Boolean) {
        _showChangePasswordBottomSheet.value = value
    }

    private val _showNotificationsBottomSheet = MutableStateFlow(false)
    val showNotificationsBottomSheet = _showNotificationsBottomSheet.asStateFlow()

    fun setShowNotificationsBottomSheet(value: Boolean) {
        _showNotificationsBottomSheet.value = value
    }

    private val _showThemeBottomSheet = MutableStateFlow(false)
    val showThemeBottomSheet = _showThemeBottomSheet.asStateFlow()

    fun setShowThemeBottomSheet(value: Boolean) {
        _showThemeBottomSheet.value = value
    }

    private val _showPolicyPrivacy = MutableStateFlow(false)
    val showPolicyPrivacy = _showPolicyPrivacy.asStateFlow()

    fun setShowPolicyPrivacy(value: Boolean) {
        _showPolicyPrivacy.value = value
    }

    private val _showDeleteError = MutableStateFlow(false)
    val showDeleteError = _showDeleteError.asStateFlow()

    fun setShowDeleteError(value: Boolean) {
        _showDeleteError.value = value
    }

    private val _showDeleteMsg1 = MutableStateFlow(false)
    val showDeleteMsg1 = _showDeleteMsg1.asStateFlow()

    fun setShowDeleteMsg1(value: Boolean) {
        _showDeleteMsg1.value = value
    }

    private val _showDeleteMsg2 = MutableStateFlow(false)
    val showDeleteMsg2 = _showDeleteMsg2.asStateFlow()

    fun setShowDeleteMsg2(value: Boolean) {
        _showDeleteMsg2.value = value
    }

    fun logout(
        back: () -> Unit
    ) {

        viewModelScope.launch{
            val result = logoutUsecase.logout()

            when(result){

                is UserResults.Success ->{

                    userClass.cleanActualUser()

                    back()

                }

                else -> {}

            }
        }

    }

    private val _showDeleteUserRelationshipError = MutableStateFlow(false)
    val showDeleteUserRelationshipError = _showDeleteUserRelationshipError.asStateFlow()

    fun setShowDeleteUserRelationshipError(value: Boolean){
        _showDeleteUserRelationshipError.value = value
    }

    fun deleteUser(
        back: () -> Unit
    ) {

        viewModelScope.launch {

            val request = deleteUser.deleteUser(
                userId = user.value.id
            )

            when (request) {

                is UserResults.Success -> back()

                is UserResults.Conflit -> {

                    setShowDeleteUserRelationshipError(true)

                }

                else -> {}

            }

        }

    }


}
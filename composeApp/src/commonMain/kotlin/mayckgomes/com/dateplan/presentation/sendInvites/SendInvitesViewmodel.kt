package mayckgomes.com.dateplan.presentation.sendInvites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.core.session.SessionManager
import mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesResults
import mayckgomes.com.dateplan.domain.models.user.User
import mayckgomes.com.dateplan.domain.models.user.UserSession
import mayckgomes.com.dateplan.domain.useCases.invites.SendInvite
import mayckgomes.com.dateplan.domain.useCases.network.NetworkStatusState

class SendInvitesViewmodel(
    private val requestuseCase: SendInvite,
    private val networkUseCase: NetworkStatusState,
    userClass: SessionManager

) : ViewModel() {

    val user: StateFlow<User> =
        userClass.actualUser
            .map { (it as UserSession.Authenticated).user }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.Eagerly,
                initialValue = (userClass.actualUser.value as UserSession.Authenticated).user
            )

    val isConnected = networkUseCase.isConected


    private val _publicId = MutableStateFlow("")
    val publicId = _publicId.asStateFlow()

    fun publicIdUpdate(text: String) {
        _publicId.value = text
    }

    fun clearId() {
        _publicId.value = ""
    }


    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    fun isLoadingTrue() {
        _isLoading.value = true
    }

    fun isLoadingFalse() {
        _isLoading.value = false
    }


    private val _showConflitAlert = MutableStateFlow(false)
    val showConflitAlert = _showConflitAlert.asStateFlow()

    fun changeShowConflitAlert(value: Boolean) {

        _showConflitAlert.value = value

    }

    private val _showNotFoundAlert = MutableStateFlow(false)
    val showNotFoundAlert = _showNotFoundAlert.asStateFlow()

    fun changeShowNotFoundAlert(value: Boolean) {

        _showNotFoundAlert.value = value

    }

    private val _showSucessAlert = MutableStateFlow(false)
    val showSucessAlert = _showSucessAlert.asStateFlow()

    fun changeShowSucessAlert(value: Boolean) {

        _showSucessAlert.value = value

    }


    private val _showFailAlert = MutableStateFlow(false)
    val showFailAlert = _showFailAlert.asStateFlow()

    fun changeShowFailAlert(value: Boolean) {

        _showFailAlert.value = value

    }


    private val _showOfflineAlert = MutableStateFlow(false)
    val showOfflineAlert = _showOfflineAlert.asStateFlow()

    fun changeShowOfflineAlert(value: Boolean) {

        _showOfflineAlert.value = value

    }


    private val _showNameAlert = MutableStateFlow(false)
    val showNameAlert = _showNameAlert.asStateFlow()

    fun changeShowNameAlert(value: Boolean) {

        _showNameAlert.value = value

    }


    private val _showEmptyNameAlert = MutableStateFlow(false)
    val showEmptyNameAlert = _showEmptyNameAlert.asStateFlow()

    fun changeShowEmptyNameAlert(value: Boolean) {

        _showEmptyNameAlert.value = value

    }


    fun sendInvite(
        onDismiss: () -> Unit
    ) {

        viewModelScope.launch {

            isLoadingTrue()

            try {

                clearAlerts()

                if (publicId.value == user.value.publicId) {

                    changeShowNameAlert(true)

                } else {

                    if (publicId.value == "") {

                        changeShowEmptyNameAlert(true)

                    } else {

                        changeShowConflitAlert(false)

                        val request = requestuseCase.sendInvite(
                            idDestiny = publicId.value,
                            userPublicId = user.value.publicId
                        )

                        when (request) {

                            is InvitesResults.Success -> {

                                clearId()

                                changeShowNotFoundAlert(false)
                                changeShowConflitAlert(false)
                                changeShowNameAlert(false)
                                changeShowFailAlert(false)
                                changeShowEmptyNameAlert(false)

                                changeShowSucessAlert(true)

                                viewModelScope.launch {

                                    delay(2000)

                                    onDismiss()

                                }

                            }

                            is InvitesResults.Conflict -> {

                                clearId()

                                changeShowConflitAlert(true)

                                viewModelScope.launch {

                                    delay(2000)

                                    onDismiss()

                                }

                            }

                            is InvitesResults.NotFound -> {

                                clearId()

                                changeShowNotFoundAlert(true)

                                viewModelScope.launch {

                                    delay(2000)

                                    onDismiss()

                                }

                            }

                            else -> {

                                clearId()

                                changeShowOfflineAlert(true)

                                networkUseCase.setIsConected(false)

                                viewModelScope.launch {

                                    delay(2000)

                                    onDismiss()

                                }

                            }
                        }

                    }
                }

            } catch (_: Exception) {

                changeShowOfflineAlert(true)

                networkUseCase.setIsConected(false)

                viewModelScope.launch {

                    delay(2000)

                    onDismiss()

                }

            }


            isLoadingFalse()
        }
    }

    fun clearAlerts() {

        changeShowSucessAlert(false)
        changeShowFailAlert(false)
        changeShowOfflineAlert(false)
        changeShowNameAlert(false)
        changeShowEmptyNameAlert(false)

    }

}
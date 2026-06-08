package mayckgomes.com.dateplan.presentation.acceptInvites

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
import mayckgomes.com.dateplan.core.session.SessionManager
import mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesResults
import mayckgomes.com.dateplan.domain.models.invite.InviteResponse
import mayckgomes.com.dateplan.domain.models.user.User
import mayckgomes.com.dateplan.domain.models.user.UserSession
import mayckgomes.com.dateplan.domain.useCases.invites.AcceptInvite
import mayckgomes.com.dateplan.domain.useCases.invites.DeclineInvite
import mayckgomes.com.dateplan.domain.useCases.invites.GetInvites
import mayckgomes.com.dateplan.core.network.NetworkStatusUseCase
import mayckgomes.com.dateplan.core.network.isOnline

class AcceptInvitesViewmodel(
    userClass: SessionManager,
    networkUseCase: NetworkStatusUseCase,
    private val getInvites: GetInvites,
    private val acceptInvite: AcceptInvite,
    private val declineInvites: DeclineInvite,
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

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    fun setIsLoading(value: Boolean) {
        _isLoading.value = value
    }


    private val _showConflitDialog = MutableStateFlow(false)
    val showConflitDialog = _showConflitDialog.asStateFlow()

    fun setShowConflitDialog(value: Boolean) {
        _showConflitDialog.value = value
    }

    private val _showOfflineDialog = MutableStateFlow(false)
    val showOfflineDialog = _showOfflineDialog.asStateFlow()

    fun setShowOfflineDialog(value: Boolean) {
        _showOfflineDialog.value = value
    }


    private val _list = MutableStateFlow<List<InviteResponse>>(emptyList())
    val list = _list.asStateFlow()

    fun setList(list: List<InviteResponse>) {
        _list.value = list
    }


    fun acceptInvite(
        idInvite: Long,
        onSucess: () -> Unit
    ) {

        viewModelScope.launch {

            setIsLoading(true)

            val request = acceptInvite.acceptInvite(
                id = idInvite
            )

            when (request) {

                is InvitesResults.Success -> {

                    onSucess()

                }

                is InvitesResults.Conflict -> {

                    setShowConflitDialog(true)

                }

                is InvitesResults.Offline -> {
                    setShowOfflineDialog(true)
                }

                else ->{}

            }

            setIsLoading(false)
        }

    }

    fun declineInvite(
        id: Long
    ) {

        viewModelScope.launch {

            setIsLoading(true)

            val request = declineInvites.declineInvite(id = id)

            when (request) {

                is InvitesResults.Success -> {
                    getInvites()

                }

                is InvitesResults.Offline -> {
                    setShowOfflineDialog(true)
                }

                else ->{}

            }


            setIsLoading(false)

        }
    }

    fun getInvites() {

        viewModelScope.launch {

            setIsLoading(true)

            when (val invitesList = getInvites.getInvites()) {

                is InvitesResults.Success -> {

                    setList(invitesList.data)

                }

                is InvitesResults.Offline -> {
                    setShowOfflineDialog(true)
                }

                else -> {


                }
            }

            setIsLoading(false)

        }

    }

    init {
        getInvites()
    }

}
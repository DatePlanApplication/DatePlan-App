package mayckgomes.com.dateplan.presentation.acceptInvites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.data.api.invites.resultsTypes.InvitesResults
import mayckgomes.com.dateplan.domain.models.invite.PedidoListResponse
import mayckgomes.com.dateplan.domain.models.user.User
import mayckgomes.com.dateplan.domain.models.user.UserSession
import mayckgomes.com.dateplan.domain.useCases.invites.AcceptInvite
import mayckgomes.com.dateplan.domain.useCases.invites.DenyInvite
import mayckgomes.com.dateplan.domain.useCases.invites.GetInvites
import mayckgomes.com.dateplan.domain.useCases.network.NetworkStatusState
import mayckgomes.com.dateplan.user.SessionManager

class AcceptInvitesViewmodel(
    userClass: SessionManager,
    private val networkUseCase: NetworkStatusState,
    private val getInvites: GetInvites,
    private val acceptInvite: AcceptInvite,
    private val denyInvites: DenyInvite,
): ViewModel() {

    val isConnected = networkUseCase.isConected

    val user: StateFlow<User> =
        userClass.actualUser
            .map { (it as UserSession.Authenticated).user }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.Eagerly,
                initialValue = (userClass.actualUser.value as UserSession.Authenticated).user
            )


    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    fun setIsLoading(value: Boolean){
        _isLoading.value = value
    }


    private val _showConflitDialog = MutableStateFlow(false)
    val showConflitDialog = _showConflitDialog.asStateFlow()

    fun setShowConflitDialog(value: Boolean){
        _showConflitDialog.value = value
    }


    private val _list = MutableStateFlow<List<PedidoListResponse>>(emptyList())
    val list = _list.asStateFlow()

    fun setList(list: List<PedidoListResponse>){
        _list.value = list
    }


    fun acceptInvite(
        idInvite: Int,
        onSucess: () -> Unit
    ){

        viewModelScope.launch {

            setIsLoading(true)

            val request = acceptInvite.acceptInvite(
                id = idInvite,
                token = user.value.token
            )

            when(request){

                is InvitesResults.Success -> {

                    onSucess()

                }

                is InvitesResults.Conflict -> {

                    setShowConflitDialog(true)

                }

                else -> {

                    networkUseCase.setIsConected(false)

                }

            }

            setIsLoading(false)
        }

    }

    fun denyInvite(
        idPedido: Int,
        token: String,
        publicId: String
    ){

        viewModelScope.launch {

            setIsLoading(true)

            val request = denyInvites.denyInvite(
                id = idPedido,
                token = token
                )

            when(request){

                is InvitesResults.Success -> {
                    pegarPedidos(
                        publicId = publicId,
                        token = token
                    )

                }

                else -> {

                    networkUseCase.setIsConected(false)
                }

            }


            setIsLoading(false)

        }
    }

    fun pegarPedidos(
        publicId: String,
        token: String
    ){

        viewModelScope.launch {

            setIsLoading(true)

            val invitesList = getInvites.getInvites(
                userPublicId = publicId,
                token = token
            )

            when(invitesList){

                is InvitesResults.Success -> {

                    setList(invitesList.data)

                }

                else -> {

                    networkUseCase.setIsConected(false)

                }
            }

            setIsLoading(false)

        }

    }

    init {
        pegarPedidos(user.value.publicId, user.value.token)
    }

}
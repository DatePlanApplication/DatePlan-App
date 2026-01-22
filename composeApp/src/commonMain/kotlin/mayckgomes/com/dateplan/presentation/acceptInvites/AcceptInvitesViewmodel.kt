package mayckgomes.com.dateplan.presentation.acceptInvites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.data.api.invites.resultsTypes.InvitesResults
import mayckgomes.com.dateplan.domain.models.invite.PedidoListResponse
import mayckgomes.com.dateplan.domain.useCases.invites.AcceptInvite
import mayckgomes.com.dateplan.domain.useCases.invites.DenyInvite
import mayckgomes.com.dateplan.domain.useCases.invites.GetInvites
import mayckgomes.com.dateplan.domain.useCases.screens.NetworkStatusState

class AcceptInvitesViewmodel(
    private val networkUseCase: NetworkStatusState,
    private val getInvites: GetInvites,
    private val acceptInvite: AcceptInvite,
    private val denyInvites: DenyInvite,
): ViewModel() {

    val isConnected = networkUseCase.isConected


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

            val request = acceptInvite.acceptInvite(idInvite)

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

    fun denyInvite(idPedido: Int){

        viewModelScope.launch {

            setIsLoading(true)

            val request = denyInvites.rejeitarPedido(idPedido)

            when(request){

                is InvitesResults.Success -> {
                    pegarPedidos()

                }

                else -> {

                    networkUseCase.setIsConected(false)
                }

            }


            setIsLoading(false)

        }
    }

    fun pegarPedidos(){

        viewModelScope.launch {

            setIsLoading(true)

            val invitesList = getInvites.getInvites()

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
        pegarPedidos()
    }

}
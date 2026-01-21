package mayckgomes.com.dateplan.presentation.sendInvites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.domain.models.invite.PedidoRequestResult
import mayckgomes.com.dateplan.domain.models.user.UserSession
import mayckgomes.com.dateplan.domain.useCases.pedidos.RequestPedido
import mayckgomes.com.dateplan.domain.useCases.screens.NetworkScreens
import mayckgomes.com.dateplan.user.SessionManager

class SendInvitesViewmodel(
    private val requestuseCase: RequestPedido,
    private val networkUseCase: NetworkScreens,
    userClass: SessionManager

): ViewModel() {

    val user = userClass.actualUser.value as UserSession.Authenticated

    val isConnected = networkUseCase.isConected


    private val _id = MutableStateFlow("")
    val id = _id.asStateFlow()

    fun idUpdate(text: String){
        _id.value = text
    }

    fun clearId(){
        _id.value = ""
    }


    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    fun isLoadingTrue(){
        _isLoading.value = true
    }

    fun isLoadingFalse(){
        _isLoading.value = false
    }


    private val _showConflitAlert = MutableStateFlow(false)
    val showConflitAlert = _showConflitAlert.asStateFlow()

    fun changeShowConflitAlert(value: Boolean){

        _showConflitAlert.value = value

    }



    private val _showSucessAlert = MutableStateFlow(false)
    val showSucessAlert = _showSucessAlert.asStateFlow()

    fun changeShowSucessAlert(value: Boolean){

        _showSucessAlert.value = value

    }



    private val _showFailAlert = MutableStateFlow(false)
    val showFailAlert = _showFailAlert.asStateFlow()

    fun changeShowFailAlert(value: Boolean){

        _showFailAlert.value = value

    }



    private val _showOfflineAlert = MutableStateFlow(false)
    val showOfflineAlert = _showOfflineAlert.asStateFlow()

    fun changeShowOfflineAlert(value: Boolean){

        _showOfflineAlert.value = value

    }



    private val _showNameAlert = MutableStateFlow(false)
    val showNameAlert = _showNameAlert.asStateFlow()

    fun changeShowNameAlert(value: Boolean){

        _showNameAlert.value = value

    }



    private val _showEmptyNameAlert = MutableStateFlow(false)
    val showEmptyNameAlert = _showEmptyNameAlert.asStateFlow()

    fun changeShowEmptyNameAlert(value: Boolean){

        _showEmptyNameAlert.value = value

    }



    fun enviarPedido(
        onDismiss: () -> Unit
    ){

        viewModelScope.launch {

            isLoadingTrue()

            try {

                clearAlerts()

                if (id.value == user.user.publicId) {

                    changeShowNameAlert(true)

                } else {

                    if (_id.value == ""){

                        changeShowEmptyNameAlert(true)

                    } else {

                        changeShowConflitAlert(false)

                        requestuseCase.enviarPedido(id.value)

                        val requestResult = requestuseCase.resultado

                        when(requestResult.value){

                            PedidoRequestResult.None -> {}

                            PedidoRequestResult.Sucess -> {

                                clearId()

                                changeShowSucessAlert(true)

                                viewModelScope.launch {

                                    delay(2000)

                                    onDismiss()

                                }

                            }

                            PedidoRequestResult.Fail -> {

                                clearId()

                                changeShowFailAlert(true)

                                viewModelScope.launch {

                                    delay(2000)

                                    onDismiss()

                                }

                            }

                            PedidoRequestResult.Conflict -> {

                                clearId()

                                changeShowConflitAlert(true)

                                viewModelScope.launch {

                                    delay(2000)

                                    onDismiss()

                                }

                            }

                            PedidoRequestResult.Offline -> {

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

    fun clearAlerts(){

        changeShowSucessAlert(false)
        changeShowFailAlert(false)
        changeShowOfflineAlert(false)
        changeShowNameAlert(false)
        changeShowEmptyNameAlert(false)

    }

}
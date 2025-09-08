package mayckgomes.com.dateplan.presentation.enviarPedidos

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.domain.models.pedidos.PedidoRequestResult
import mayckgomes.com.dateplan.domain.useCases.pedidos.RequestPedido
import mayckgomes.com.dateplan.domain.useCases.screens.NetworkScreens
import mayckgomes.com.dateplan.user.UserClass

class EnviarPedidosViewmodel(
    private val requestuseCase: RequestPedido,
    private val networkUseCase: NetworkScreens,
    private val userClass: UserClass

): ViewModel() {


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



    fun enviarPedido(){

        viewModelScope.launch {

            isLoadingTrue()

            try {

                clearAlerts()

                if (id.value == userClass.actualUser.value.publicId) {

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

                            }

                            PedidoRequestResult.Fail -> {

                                clearId()

                                changeShowFailAlert(true)

                            }

                            PedidoRequestResult.Conflict -> {

                                clearId()

                                changeShowConflitAlert(true)

                            }

                            PedidoRequestResult.Offline -> {

                                clearId()

                                changeShowOfflineAlert(true)

                                networkUseCase.setIsConected(false)

                            }
                        }

                    }
                }

            } catch (_: Exception) {

                changeShowOfflineAlert(true)

                networkUseCase.setIsConected(false)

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
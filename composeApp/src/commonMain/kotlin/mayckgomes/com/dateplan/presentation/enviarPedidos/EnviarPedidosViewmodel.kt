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

    val resultado = requestuseCase.resultado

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


    fun enviarPedido(){

        viewModelScope.launch {

            isLoadingTrue()

            if (id.value == userClass.actualUser.value.publicId){

                changeShowConflitAlert(true)

            } else {

                changeShowConflitAlert(false)

                requestuseCase.enviarPedido(id.value)

            }


            isLoadingFalse()
        }
    }

    fun clearResults(){
        requestuseCase.clearResults()
    }

    

}
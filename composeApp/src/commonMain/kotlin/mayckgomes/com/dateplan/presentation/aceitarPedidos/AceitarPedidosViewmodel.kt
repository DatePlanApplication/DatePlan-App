package mayckgomes.com.dateplan.presentation.aceitarPedidos

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.domain.models.pedidos.PedidoListResponse
import mayckgomes.com.dateplan.domain.useCases.pedidos.AcceptPedido
import mayckgomes.com.dateplan.domain.useCases.pedidos.DeclinePedido
import mayckgomes.com.dateplan.domain.useCases.pedidos.GetPedidos
import mayckgomes.com.dateplan.domain.useCases.screens.NetworkScreens

class AceitarPedidosViewmodel(
    private val networkUseCase: NetworkScreens,
    private val pegarPedidos: GetPedidos,
    private val aceitarPedidos: AcceptPedido,
    private val negarPedidos: DeclinePedido,
): ViewModel() {

    val isConnected = networkUseCase.isConected



    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    fun isLoadingTrue(){
        _isLoading.value = true
    }

    fun isLoadingFalse(){
        _isLoading.value = false
    }


    private val _list = MutableStateFlow<List<PedidoListResponse>>(emptyList())
    val list = _list.asStateFlow()

    fun setList(list: List<PedidoListResponse>){
        _list.value = list
    }


    fun aceitarPedido(
        idPedido: Int,
        onSucess: () -> Unit
    ){

        viewModelScope.launch {

            isLoadingTrue()

            try {

                aceitarPedidos.aceitarPedido(idPedido)

                networkUseCase.setIsConected(true)

                onSucess()

            } catch (_: Exception){

                networkUseCase.setIsConected(false)

            }

            isLoadingFalse()
        }

    }

    fun recusarPedido(idPedido: Int){

        viewModelScope.launch {

            isLoadingTrue()

            try {

                negarPedidos.rejeitarPedido(idPedido)

                pegarPedidos()

                networkUseCase.setIsConected(true)

            }catch (_: Exception){

                networkUseCase.setIsConected(false)

            }

            isLoadingFalse()

        }
    }

    fun pegarPedidos(){

        viewModelScope.launch {

            isLoadingTrue()

            try {

                val pedidosList = pegarPedidos.pegarPedidos()

                if (pedidosList != null) {

                    setList(pedidosList)

                }

                networkUseCase.setIsConected(true)

            } catch (_: Exception){

                networkUseCase.setIsConected(false)

            }

            isLoadingFalse()

        }

    }

    init {
        pegarPedidos()
    }

}
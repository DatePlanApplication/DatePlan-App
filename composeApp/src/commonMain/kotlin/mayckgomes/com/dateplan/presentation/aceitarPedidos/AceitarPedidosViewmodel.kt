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


    fun aceitarPedido(idPedido: Int){

        viewModelScope.launch {

            isLoadingTrue()

            aceitarPedidos.aceitarPedido(idPedido)

            isLoadingFalse()

            pegarPedidos()
        }

    }

    fun recusarPedido(idPedido: Int){

        viewModelScope.launch {

            isLoadingTrue()

            negarPedidos.rejeitarPedido(idPedido)

            isLoadingFalse()

            pegarPedidos()

        }
    }

    fun pegarPedidos(){

        viewModelScope.launch {

            isLoadingTrue()

            val pedidosList = pegarPedidos.pegarPedidos()

            if (pedidosList != null){

                setList(pedidosList)

            } else {

                networkUseCase.setIsConected(false)

            }


            isLoadingFalse()

        }

    }

    init {
        pegarPedidos()
    }

}
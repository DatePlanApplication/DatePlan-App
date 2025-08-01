package mayckgomes.com.dateplan.presentation.enviarPedidos

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.domain.useCases.pedidos.RequestPedido

class EnviarPedidosViewmodel(
    private val useCase: RequestPedido
): ViewModel() {

    val resultado = useCase.resultado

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



    fun enviarPedido(){

        viewModelScope.launch {

            isLoadingTrue()

            useCase.enviarPedido(id.value)

            isLoadingFalse()
        }
    }

    fun clearResults(){
        useCase.clearResults()
    }

}
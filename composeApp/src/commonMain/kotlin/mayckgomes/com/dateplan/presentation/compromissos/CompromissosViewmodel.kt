package mayckgomes.com.dateplan.presentation.compromissos

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.domain.models.compromisso.CompromissoEditRequest
import mayckgomes.com.dateplan.domain.models.compromisso.CompromissoResponse
import mayckgomes.com.dateplan.domain.models.compromisso.CompromissoResult
import mayckgomes.com.dateplan.domain.models.compromisso.comprimissosCreateRequest
import mayckgomes.com.dateplan.domain.useCases.compromissos.CreateCompromissos
import mayckgomes.com.dateplan.domain.useCases.compromissos.EditCompromissos
import mayckgomes.com.dateplan.domain.useCases.SyncScreens
import mayckgomes.com.dateplan.domain.useCases.compromissos.DeleteCompromissos
import mayckgomes.com.dateplan.user.UserClass

class CompromissosViewmodel(
    private val createUseCase: CreateCompromissos,
    private val editUseCase: EditCompromissos,
    private val deleteUseCase: DeleteCompromissos,
    private val user: UserClass,
    private val syncUseCase: SyncScreens
): ViewModel() {

    val resultadoCreate = createUseCase.resultado
    val resultadoEdit = editUseCase.resultado

    private val _idIcon = MutableStateFlow(0)
    val idIcon = _idIcon.asStateFlow()

    fun changeIdIcon(id: Int){
        _idIcon.value = id
    }

    
    
    private val _data = MutableStateFlow("")
    val data = _data.asStateFlow()
    
    fun dataUpdate(text: String){
        _data.value = text
    }

    
    
    private val _hora = MutableStateFlow("")
    val hora = _hora.asStateFlow()
    
    fun horaUpdate(text: String){
        _hora.value = text
    }
    


    private val _local = MutableStateFlow("")
    val local = _local.asStateFlow()
    
    fun localUpdate(text: String){
        _local.value = text
    }



    private val _titulo = MutableStateFlow("")
    val titulo = _titulo.asStateFlow()

    fun tituloUpdate(text: String){
        _titulo.value = text
    }



    private val _descricao = MutableStateFlow("")
    val descricao = _descricao.asStateFlow()
    
    fun descricaoUpdate(text: String){
        _descricao.value = text
    }



    private val _showTimePicker = MutableStateFlow(false)
    val showTimePicker = _showTimePicker.asStateFlow()
    
    fun showTimePickerTrue(){
        _showTimePicker.value = true
    }
    
    fun showTimePickerFalse(){
        _showTimePicker.value = false
    }

    
    
    private val _showDatePicker = MutableStateFlow(false)
    val showDatePicker = _showDatePicker.asStateFlow()
    
    fun showDatePickerTrue(){
        _showDatePicker.value = true
    }
    
    fun showDatePickerFalse(){
        _showDatePicker.value = false
    }



    private val _showMenu = MutableStateFlow(false)
    val showMenu = _showMenu.asStateFlow()

    fun showMenuTrue(){
        _showMenu.value = true
    }

    fun showMenuFalse(){
        _showMenu.value = false
    }

    
    
    private val _compromisso = MutableStateFlow<CompromissoResponse?>(null)
    val compromisso = _compromisso.asStateFlow()



    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    fun isLoadingTrue(){
        _isLoading.value = true
    }

    fun isLoadingFalse(){
        _isLoading.value = false
    }

    fun isLoadingChange(){
        _isLoading.value = !_isLoading.value
    }



    fun saveCompromissos(
        onConfirm: () -> Unit
    ){

        viewModelScope.launch {

            isLoadingTrue()

            createUseCase.createCompromisso(
                compromissos = comprimissosCreateRequest(
                    token = user.actualUser.value.token!!,
                    data = data.value,
                    hora = hora.value,
                    lugar = local.value,
                    titulo = titulo.value,
                    descricao = descricao.value,
                    autor = user.actualUser.value.nome!!,
                    idIcone = idIcon.value,
                    idRelacionamento = user.actualUser.value.idRelacionamento!!
                )
            )

            isLoadingFalse()

            if (resultadoCreate.value == CompromissoResult.Sucess){
                onConfirm()
            }

            syncUseCase.updateHomeTrue()

        }


    }

    fun editCompromissos(
        id: Int,
        onConfirm: () -> Unit
    ){

        viewModelScope.launch{
            isLoadingTrue()

            editUseCase.EditCompromisso(
                compromissos = CompromissoEditRequest(
                    id = id,
                    token = user.actualUser.value.token!!,
                    data = data.value,
                    hora = hora.value,
                    lugar = local.value,
                    titulo = titulo.value,
                    descricao = descricao.value,
                    autor = user.actualUser.value.nome!!,
                    idIcone = idIcon.value,
                    idRelacionamento = user.actualUser.value.idRelacionamento!!
                )
            )

            isLoadingFalse()

            if (resultadoEdit.value == CompromissoResult.Sucess){
                onConfirm()
            }


            syncUseCase.updateHomeTrue()
        }

    }

    fun deleteCompromisso(
        idCompromisso: Int,
        onConfirm: () -> Unit
    ){

        viewModelScope.launch {

            isLoadingTrue()

            deleteUseCase.deleteCompromisso(idCompromisso, user.actualUser.value.token!!)

            isLoadingFalse()

            onConfirm()

            syncUseCase.updateHomeTrue()
        }

    }

    fun changeUserRelacionamento(){

        user.changeRelacionamentoState()

        syncUseCase.updateAllTrue()
    }


    private val _isValid = MutableStateFlow(!(data.value.isEmpty() || hora.value.isEmpty() || titulo.value.isEmpty() || local.value.isEmpty() || descricao.value.isEmpty()))
    val isValid = _isValid.asStateFlow()

}
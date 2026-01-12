package mayckgomes.com.dateplan.presentation.dates

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalTime
import kotlinx.datetime.format
import mayckgomes.com.dateplan.data.api.compromisso.DateResults
import mayckgomes.com.dateplan.domain.models.date.CompromissoEditRequest
import mayckgomes.com.dateplan.domain.models.date.CompromissoResponse
import mayckgomes.com.dateplan.domain.models.date.comprimissosCreateRequest
import mayckgomes.com.dateplan.domain.useCases.compromissos.CreateCompromissos
import mayckgomes.com.dateplan.domain.useCases.compromissos.DeleteCompromissos
import mayckgomes.com.dateplan.domain.useCases.compromissos.EditCompromissos
import mayckgomes.com.dateplan.domain.useCases.compromissos.VerifyCompromisso
import mayckgomes.com.dateplan.domain.useCases.screens.NetworkScreens
import mayckgomes.com.dateplan.domain.useCases.screens.SyncScreens
import mayckgomes.com.dateplan.user.UserClass
import mayckgomes.com.dateplan.user.UserRelacionamento

class DatesViewmodel(
    private val user: UserClass,
    private val userRelacionamentoUseCase: UserRelacionamento,
    private val createUseCase: CreateCompromissos,
    private val editUseCase: EditCompromissos,
    private val deleteCompromissoUseCase: DeleteCompromissos,
    private val verifyUseCase: VerifyCompromisso,
    private val syncUseCase: SyncScreens,
    private val networkUseCase: NetworkScreens
): ViewModel() {


    val userClass = user.actualUser

    val isConnected = networkUseCase.isConected

    private val _iconInicialValue = MutableStateFlow(0)
    val iconInicialValue = _iconInicialValue.asStateFlow()

    fun setIconInicialValue(value: Int){
        _iconInicialValue.value = value
        _idIcon.value = value
    }

    private val _idIcon = MutableStateFlow(0)
    val idIcon = _idIcon.asStateFlow()

    fun setIdIcon(id: Int){
        _idIcon.value = id
    }



    private val _datainicialValue = MutableStateFlow<LocalDate?>(null)
    val datainicialValue = _datainicialValue.asStateFlow()

    fun setDataInicialValue(date: LocalDate){

        _datainicialValue.value = date
        _data.value = date

    }

    private val _data = MutableStateFlow<LocalDate?>(null)
    val data = _data.asStateFlow()
    
    fun setData(date: LocalDate){
        _data.value = date
    }

    

    private val _horaInicialValue = MutableStateFlow<LocalTime?>(null)
    val horaInicialValue = _horaInicialValue.asStateFlow()

    fun setHoraInicialValue(value: LocalTime){
        _horaInicialValue.value = value
        _hora.value = value
    }

    private val _hora = MutableStateFlow<LocalTime?>(null)
    val hora = _hora.asStateFlow()
    
    fun setHora(value: LocalTime){
        _hora.value = value
    }
    


    private val _localInicialValue = MutableStateFlow("")
    val localInicialValue = _localInicialValue.asStateFlow()

    fun setlocalInicialValue(value: String){
        _localInicialValue.value = value
        _local.value = value
    }

    private val _local = MutableStateFlow("")
    val local = _local.asStateFlow()
    
    fun setLocal(text: String){
        _local.value = text
    }



    private val _tituloInicialValue = MutableStateFlow("")
    val tituloInicialValue = _tituloInicialValue.asStateFlow()

    fun settituloInicialValue(value: String){
        _tituloInicialValue.value = value
        _titulo.value = value
    }

    private val _titulo = MutableStateFlow("")
    val titulo = _titulo.asStateFlow()

    fun setTitulo(text: String){
        _titulo.value = text
    }



    private val _descricaoInicialValue = MutableStateFlow("")
    val descricaoInicialValue = _descricaoInicialValue.asStateFlow()

    fun setDescricaoInicialValue(value: String){
        _descricaoInicialValue.value = value
        _descricao.value = value
    }

    private val _descricao = MutableStateFlow("")
    val descricao = _descricao.asStateFlow()
    
    fun setDescricao(text: String){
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


    private val _showDeleteDialog = MutableStateFlow(false)
    val showDeleteDialog = _showDeleteDialog.asStateFlow()

    fun showDeleteDialogTrue(){
        _showDeleteDialog.value = true
    }

    fun showDeleteDialogFalse(){
        _showDeleteDialog.value = false
    }



    private val _showBackDialog = MutableStateFlow(false)
    val showBackDialog = _showBackDialog.asStateFlow()

    fun setBackDialog(value: Boolean){

        _showBackDialog.value = value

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


    private val _showNoRelationshipError = MutableStateFlow(false)
    val showNoRelationshipError = _showNoRelationshipError.asStateFlow()

    fun setShowNoRelationshipError(value: Boolean){
        _showNoRelationshipError.value = value
    }


    private val _showOfflineError = MutableStateFlow(false)
    val showOfflineError = _showOfflineError.asStateFlow()

    fun setShowOfflineError(value: Boolean){
        _showOfflineError.value = value
    }


    private val _showDateNotExistsError = MutableStateFlow(false)
    val showDateNotExistsError = _showDateNotExistsError.asStateFlow()

    fun setShowDateNotExistsError(value: Boolean){
        _showDateNotExistsError.value = value
    }


    private val _showDuplicateDateAlert = MutableStateFlow(false)
    val showDuplicateDateAlert = _showDuplicateDateAlert.asStateFlow()


    fun setShowDuplicateDateAlert(value: Boolean){
        _showDuplicateDateAlert.value = value
    }


    fun createCompromissos(
        onConfirm: () -> Unit
    ){

        viewModelScope.launch {

            isLoadingTrue()

            // verifica-se se tem relacionamento antes, pq caso o outro usuario acabe
            // o relacionamento, o app ja trata na hora e atualiza o estado.
            // com isso, deve-se verificar antes, para caso isso aconteça
            if (user.actualUser.value.idRelacionamento == null){

                setShowNoRelationshipError(true)

            } else {

                val result = createUseCase.createCompromisso(
                    compromissos = comprimissosCreateRequest(
                        token = user.actualUser.value.token!!,
                        data = data.value!!.format(LocalDate.Formats.ISO),
                        hora = hora.value!!.format(LocalTime.Formats.ISO),
                        lugar = local.value,
                        titulo = titulo.value,
                        descricao = descricao.value,
                        idAutor = user.actualUser.value.id!!,
                        idIcone = idIcon.value,
                        idRelacionamento = user.actualUser.value.idRelacionamento!!
                    )
                )

                when(result){

                    is DateResults.Success -> {

                        onConfirm()

                        syncUseCase.updateHome()

                    }

                    is DateResults.NotFound -> {

                        setShowNoRelationshipError(true)

                    }


                    else -> {

                        networkUseCase.setIsConected(false)

                        setShowOfflineError(true)

                    }

                }

            }

            isLoadingFalse()

        }


    }

    fun editCompromissos(
        id: Int,
        onConfirm: () -> Unit
    ){

        viewModelScope.launch{

            isLoadingTrue()

            // verifica-se se tem relacionamento antes, pq caso o outro usuario acabe
            // o relacionamento, o app ja trata na hora e atualiza o estado.
            // com isso, deve-se verificar antes, para caso isso aconteça
            if (user.actualUser.value.idRelacionamento == null){

                setShowNoRelationshipError(true)

            } else {

                val result = editUseCase.editCompromisso(
                    compromissos = CompromissoEditRequest(
                        id = id,
                        token = user.actualUser.value.token!!,
                        data = data.value!!.format(LocalDate.Formats.ISO),
                        hora = hora.value!!.format(LocalTime.Formats.ISO),
                        lugar = local.value,
                        titulo = titulo.value,
                        descricao = descricao.value,
                        idAutor = user.actualUser.value.id!!,
                        idIcone = idIcon.value,
                        idRelacionamento = user.actualUser.value.idRelacionamento!!
                    )
                )

                when(result){

                    is DateResults.Success -> {

                        onConfirm()

                        networkUseCase.setIsConected(true)

                        syncUseCase.updateHome()

                    }

                    is DateResults.Conflit -> {

                        networkUseCase.setIsConected(true)

                        setShowDateNotExistsError(true)

                    }

                    is DateResults.NotFound -> {

                        networkUseCase.setIsConected(true)

                        setShowNoRelationshipError(true)

                    }

                    else -> {

                        networkUseCase.setIsConected(false)

                        setShowOfflineError(true)

                    }

                }

            }

            isLoadingFalse()
        }

    }

    fun deleteCompromisso(
        idCompromisso: Int,
        onConfirm: () -> Unit
    ){

        viewModelScope.launch {

            isLoadingTrue()

            val request = deleteCompromissoUseCase.deleteCompromisso(idCompromisso, titulo.value)

            when(request){

                is DateResults.Success -> {

                    onConfirm()

                    syncUseCase.updateHome()

                }

                else -> {

                    setShowOfflineError(true)

                }

            }


            isLoadingFalse()
        }

    }



    fun verifyCompromisso() = verifyUseCase.existsCompromisso(_data.value!!)


    fun updateMainScreen(){

        syncUseCase.updateAll()

    }


    fun changeUserRelacionamento(){

        userRelacionamentoUseCase.changeRelacionamentoState()

        syncUseCase.updateAll()
    }


}
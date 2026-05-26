package mayckgomes.com.dateplan.presentation.memories

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.filterIsInstance
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.datetime.LocalDate
import mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesResults
import mayckgomes.com.dateplan.domain.models.memories.MemoryCreateRequest
import mayckgomes.com.dateplan.domain.models.memories.MemoryEditRequest
import mayckgomes.com.dateplan.domain.models.user.User
import mayckgomes.com.dateplan.domain.models.user.UserSession
import mayckgomes.com.dateplan.domain.useCases.memories.CreateMemories
import mayckgomes.com.dateplan.domain.useCases.memories.DeleteMemories
import mayckgomes.com.dateplan.domain.useCases.memories.EditMemories
import mayckgomes.com.dateplan.domain.useCases.network.NetworkStatusState
import mayckgomes.com.dateplan.domain.useCases.screens.SyncScreens
import mayckgomes.com.dateplan.core.session.SessionManager

class MemoriesViewmodel(
    private val userClass: SessionManager,
    private val createUseCase: CreateMemories,
    private val editUseCase: EditMemories,
    private val deleteUseCase: DeleteMemories,
    private val syncUseCase: SyncScreens,
    private val networkUseCase: NetworkStatusState
): ViewModel() {

    val user: StateFlow<User> =
        userClass.actualUser
            .filterIsInstance<UserSession.Authenticated>()
            .map { it.user }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.Eagerly,
                initialValue = User.EMPTY
            )

    val isConnected = networkUseCase.isConected

    private val _iconInicialValue = MutableStateFlow(0L)
    val iconInicialValue = _iconInicialValue.asStateFlow()

    fun setIconInicialValue(value: Long){
        _iconInicialValue.value = value
        _idIcon.value = value
    }

    private val _idIcon = MutableStateFlow(0L)
    val idIcon = _idIcon.asStateFlow()

    fun setIdIcon(id: Long){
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


    private val _showMemoryNotExistsError = MutableStateFlow(false)
    val showMemoryNotExistsError = _showMemoryNotExistsError.asStateFlow()

    fun setShowMemoryNotExistsError(value: Boolean){
        _showMemoryNotExistsError.value = value
    }

    fun createMemory(
        update: () -> Unit
    ){

        viewModelScope.launch {

            isLoadingTrue()

            // verifica-se se tem relacionamento antes, pq caso o outro usuario acabe
            // o relacionamento, o app ja trata na hora e atualiza o estado.
            // com isso, deve-se verificar antes, para caso isso aconteça
            if (user.value.relationshipId == null){

                setShowNoRelationshipError(true)

            } else {

                val result = createUseCase.createMemories(
                    memory = MemoryCreateRequest(
                        date = _data.value.toString().trim(),
                        local = _local.value.trim(),
                        title = _titulo.value.trim(),
                        description = _descricao.value.trim(),
                        iconId = _idIcon.value,
                        relationshipId = user.value.relationshipId!!,
                        authorId = user.value.id
                    )
                )

                when(result){

                    is mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesResults.Success -> {

                        update()

                    }

                    is mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesResults.NotFound -> {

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

    fun editMemory(
        id: Long,
        update: () -> Unit
    ){

        viewModelScope.launch{

            isLoadingTrue()

            // verifica-se se tem relacionamento antes, pq caso o outro usuario acabe
            // o relacionamento, o app ja trata na hora e atualiza o estado.
            // com isso, deve-se verificar antes, para caso isso aconteça
            if (user.value.relationshipId == null){

                setShowNoRelationshipError(true)

            } else {

                val result = editUseCase.editMemory(
                    memory = MemoryEditRequest(
                        id = id,
                        date = _data.value.toString().trim(),
                        local = _local.value.trim(),
                        title = _titulo.value.trim(),
                        description = _descricao.value.trim(),
                        iconId = _idIcon.value,
                        relationshipId = user.value.relationshipId!!,
                        authorId = user.value.id
                    )
                )

                when(result){

                    is mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesResults.Success -> {

                        update()

                    }

                    is mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesResults.Conflit -> {

                        setShowMemoryNotExistsError(true)

                    }

                    is mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesResults.NotFound -> {

                        setShowNoRelationshipError(true)

                        changeUserRelationship()

                    }

                    else -> {

                        setShowOfflineError(true)

                    }

                }

            }

            isLoadingFalse()
        }

    }

    fun deleteMemory(
        idMemory: Long,
        update: () -> Unit
    ){

        viewModelScope.launch {

            isLoadingTrue()

            val request = deleteUseCase.deleteMemory(
                idMemory = idMemory
            )

            when(request){

                is mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesResults.Success -> {

                    update()

                }

                else -> {

                    networkUseCase.setIsConected(false)

                    setShowOfflineError(true)

                }

            }


            isLoadingFalse()
        }

    }

    fun changeUserRelationship(){

        userClass.changeRelationshipState()

        syncUseCase.updateAll()
    }


}
package mayckgomes.com.dateplan.presentation.screens.memories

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
import mayckgomes.com.dateplan.core.network.NetworkStatus
import mayckgomes.com.dateplan.core.session.SessionManager
import mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesResults
import mayckgomes.com.dateplan.domain.models.memories.MemoryCreateRequest
import mayckgomes.com.dateplan.domain.models.memories.MemoryEditRequest
import mayckgomes.com.dateplan.domain.models.user.User
import mayckgomes.com.dateplan.domain.models.user.UserSession
import mayckgomes.com.dateplan.domain.useCases.memories.CreateMemories
import mayckgomes.com.dateplan.domain.useCases.memories.DeleteMemories
import mayckgomes.com.dateplan.domain.useCases.memories.EditMemories
import mayckgomes.com.dateplan.core.network.NetworkStatusUseCase
import mayckgomes.com.dateplan.core.network.isOnline
import mayckgomes.com.dateplan.domain.useCases.screens.SyncScreens

class MemoriesViewmodel(
    private val userClass: SessionManager,
    private val createUseCase: CreateMemories,
    private val editUseCase: EditMemories,
    private val deleteUseCase: DeleteMemories,
    private val syncUseCase: SyncScreens,
    networkUseCase: NetworkStatusUseCase
) : ViewModel() {

    val user: StateFlow<User> =
        userClass.actualUser
            .filterIsInstance<UserSession.Authenticated>()
            .map { it.user }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.Eagerly,
                initialValue = User.EMPTY
            )

    private val network = networkUseCase.asStateFlow()

    val isOnline = network
        .map { it == NetworkStatus.Online }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.Eagerly,
            initialValue = network.value.isOnline()
        )

    private val _iconInitialValue = MutableStateFlow(0L)
    val iconInitialValue = _iconInitialValue.asStateFlow()

    fun setIconInitialValue(value: Long) {
        _iconInitialValue.value = value
        _idIcon.value = value
    }

    private val _idIcon = MutableStateFlow(0L)
    val idIcon = _idIcon.asStateFlow()

    fun setIdIcon(id: Long) {
        _idIcon.value = id
    }


    private val _dateInitialValue = MutableStateFlow<LocalDate?>(null)
    val dateInitialValue = _dateInitialValue.asStateFlow()

    fun setDateInitialValue(date: LocalDate) {

        _dateInitialValue.value = date
        _date.value = date

    }

    private val _date = MutableStateFlow<LocalDate?>(null)
    val date = _date.asStateFlow()

    fun setDate(date: LocalDate) {
        _date.value = date
    }


    private val _localInitialValue = MutableStateFlow("")
    val localInitialValue = _localInitialValue.asStateFlow()

    fun setlocalInitialValue(value: String) {
        _localInitialValue.value = value
        _local.value = value
    }

    private val _local = MutableStateFlow("")
    val local = _local.asStateFlow()

    fun setLocal(text: String) {
        _local.value = text
    }


    private val _titleInitialValue = MutableStateFlow("")
    val titleInitialValue = _titleInitialValue.asStateFlow()

    fun setTitleInitialValue(value: String) {
        _titleInitialValue.value = value
        _title.value = value
    }

    private val _title = MutableStateFlow("")
    val title = _title.asStateFlow()

    fun setTitle(text: String) {
        _title.value = text
    }


    private val _descriptionInitialValue = MutableStateFlow("")
    val descriptionInitialValue = _descriptionInitialValue.asStateFlow()

    fun setDescriptionInitialValue(value: String) {
        _descriptionInitialValue.value = value
        _description.value = value
    }

    private val _description = MutableStateFlow("")
    val description = _description.asStateFlow()

    fun setDescription(text: String) {
        _description.value = text
    }


    private val _showDatePicker = MutableStateFlow(false)
    val showDatePicker = _showDatePicker.asStateFlow()

    fun showDatePickerTrue() {
        _showDatePicker.value = true
    }

    fun showDatePickerFalse() {
        _showDatePicker.value = false
    }


    private val _showMenu = MutableStateFlow(false)
    val showMenu = _showMenu.asStateFlow()

    fun showMenuTrue() {
        _showMenu.value = true
    }

    fun showMenuFalse() {
        _showMenu.value = false
    }


    private val _showDeleteDialog = MutableStateFlow(false)
    val showDeleteDialog = _showDeleteDialog.asStateFlow()

    fun showDeleteDialogTrue() {
        _showDeleteDialog.value = true
    }

    fun showDeleteDialogFalse() {
        _showDeleteDialog.value = false
    }


    private val _showBackDialog = MutableStateFlow(false)
    val showBackDialog = _showBackDialog.asStateFlow()

    fun setBackDialog(value: Boolean) {

        _showBackDialog.value = value

    }


    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    fun isLoadingTrue() {
        _isLoading.value = true
    }

    fun isLoadingFalse() {
        _isLoading.value = false
    }


    private val _showNoRelationshipError = MutableStateFlow(false)
    val showNoRelationshipError = _showNoRelationshipError.asStateFlow()

    fun setShowNoRelationshipError(value: Boolean) {
        _showNoRelationshipError.value = value
    }


    private val _showOfflineError = MutableStateFlow(false)
    val showOfflineError = _showOfflineError.asStateFlow()

    fun setShowOfflineError(value: Boolean) {
        _showOfflineError.value = value
    }


    private val _showMemoryNotExistsError = MutableStateFlow(false)
    val showMemoryNotExistsError = _showMemoryNotExistsError.asStateFlow()

    fun setShowMemoryNotExistsError(value: Boolean) {
        _showMemoryNotExistsError.value = value
    }

    fun createMemory(
        update: () -> Unit
    ) {

        viewModelScope.launch {

            isLoadingTrue()

            // verifica-se se tem relacionamento antes, pq caso o outro usuario acabe
            // o relacionamento, o app ja trata na hora e atualiza o estado.
            // com isso, deve-se verificar antes, para caso isso aconteça
            if (user.value.relationshipId == null) {

                setShowNoRelationshipError(true)

            } else {

                val result = createUseCase.createMemories(
                    memory = MemoryCreateRequest(
                        date = _date.value.toString().trim(),
                        local = _local.value.trim(),
                        title = _title.value.trim(),
                        description = _description.value.trim(),
                        iconId = _idIcon.value,
                        relationshipId = user.value.relationshipId!!,
                        authorId = user.value.id
                    )
                )

                when (result) {

                    is MemoriesResults.Success -> {

                        update()

                        syncUseCase.updateAll()

                    }

                    is MemoriesResults.NotFound -> {

                        setShowNoRelationshipError(true)

                    }


                    is MemoriesResults.Offline -> {

                        setShowOfflineError(true)

                    }

                    else -> {}

                }

            }

            isLoadingFalse()

        }


    }

    fun editMemory(
        id: Long,
        update: () -> Unit
    ) {

        viewModelScope.launch {

            isLoadingTrue()

            // verifica-se se tem relacionamento antes, pq caso o outro usuario acabe
            // o relacionamento, o app ja trata na hora e atualiza o estado.
            // com isso, deve-se verificar antes, para caso isso aconteça
            if (user.value.relationshipId == null) {

                setShowNoRelationshipError(true)

            } else {

                val result = editUseCase.editMemory(
                    memory = MemoryEditRequest(
                        id = id,
                        date = _date.value.toString().trim(),
                        local = _local.value.trim(),
                        title = _title.value.trim(),
                        description = _description.value.trim(),
                        iconId = _idIcon.value,
                        relationshipId = user.value.relationshipId!!,
                        authorId = user.value.id
                    )
                )

                when (result) {

                    is MemoriesResults.Success -> {

                        update()

                        syncUseCase.updateAll()

                    }

                    is MemoriesResults.Conflit -> {

                        setShowMemoryNotExistsError(true)

                    }

                    is MemoriesResults.NotFound -> {

                        changeUserRelationship()

                        setShowNoRelationshipError(true)

                    }

                    is MemoriesResults.Offline -> {

                        setShowOfflineError(true)

                    }

                    else -> {}

                }

            }

            isLoadingFalse()
        }

    }

    fun deleteMemory(
        idMemory: Long,
        update: () -> Unit
    ) {

        viewModelScope.launch {

            isLoadingTrue()

            val request = deleteUseCase.deleteMemory(
                idMemory = idMemory
            )

            when (request) {

                is MemoriesResults.Success -> {

                    update()

                    syncUseCase.updateAll()

                }

                is MemoriesResults.NotFound -> {

                    userClass.changeRelationshipState()

                    setShowNoRelationshipError(true)
                }

                is MemoriesResults.Conflit -> {
                    setShowMemoryNotExistsError(true)
                }

                is MemoriesResults.Offline -> {

                    setShowOfflineError(true)

                }

                else -> {}

            }


            isLoadingFalse()
        }

    }

    fun changeUserRelationship() {

        userClass.changeRelationshipState()

        syncUseCase.updateAll()
    }


}
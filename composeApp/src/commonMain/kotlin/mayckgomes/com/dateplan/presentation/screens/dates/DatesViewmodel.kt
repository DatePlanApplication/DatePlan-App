package mayckgomes.com.dateplan.presentation.screens.dates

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
import kotlinx.datetime.LocalTime
import kotlinx.datetime.format
import mayckgomes.com.dateplan.core.network.NetworkStatus
import mayckgomes.com.dateplan.core.session.SessionManager
import mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateResults
import mayckgomes.com.dateplan.domain.models.date.CreateDateRequest
import mayckgomes.com.dateplan.domain.models.date.EditDateRequest
import mayckgomes.com.dateplan.domain.models.user.User
import mayckgomes.com.dateplan.domain.models.user.UserSession
import mayckgomes.com.dateplan.domain.useCases.dates.CreateDates
import mayckgomes.com.dateplan.domain.useCases.dates.DeleteDate
import mayckgomes.com.dateplan.domain.useCases.dates.EditDates
import mayckgomes.com.dateplan.domain.useCases.dates.VerifyDate
import mayckgomes.com.dateplan.core.network.NetworkStatusUseCase
import mayckgomes.com.dateplan.core.network.isOnline
import mayckgomes.com.dateplan.domain.useCases.relationship.GetRelationship
import mayckgomes.com.dateplan.domain.useCases.screens.SyncScreens

class DatesViewmodel(
    userClass: SessionManager,
    private val userRelationshipUseCase: SessionManager,
    private val createUseCase: CreateDates,
    private val editUseCase: EditDates,
    private val deleteUseCase: DeleteDate,
    private val verifyUseCase: VerifyDate,
    private val syncUseCase: SyncScreens,
    private val relationshipUseCase: GetRelationship,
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


    private val _timeInitialValue = MutableStateFlow<LocalTime?>(null)
    val timeInitialValue = _timeInitialValue.asStateFlow()

    fun setTimeInitialValue(value: LocalTime) {
        _timeInitialValue.value = value
        _time.value = value
    }

    private val _time = MutableStateFlow<LocalTime?>(null)
    val time = _time.asStateFlow()

    fun setTime(value: LocalTime) {
        _time.value = value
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

    private val _showTimePicker = MutableStateFlow(false)
    val showTimePicker = _showTimePicker.asStateFlow()

    fun showTimePickerTrue() {
        _showTimePicker.value = true
    }

    fun showTimePickerFalse() {
        _showTimePicker.value = false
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


    private val _showDateNotExistsError = MutableStateFlow(false)
    val showDateNotExistsError = _showDateNotExistsError.asStateFlow()

    fun setShowDateNotExistsError(value: Boolean) {
        _showDateNotExistsError.value = value
    }


    private val _showDuplicateDateAlert = MutableStateFlow(false)
    val showDuplicateDateAlert = _showDuplicateDateAlert.asStateFlow()


    fun setShowDuplicateDateAlert(value: Boolean) {
        _showDuplicateDateAlert.value = value
    }


    fun createDate(
        onConfirm: () -> Unit
    ) {

        viewModelScope.launch {

            isLoadingTrue()

            // verifica-se se tem relacionamento antes, pq caso o outro usuario acabe
            // o relacionamento, o app ja trata na time e atualiza o estado.
            // com isso, deve-se verificar antes, para caso isso aconteça
            if (user.value.relationshipId == null) {

                setShowNoRelationshipError(true)

            } else {

                val result = createUseCase.createDate(
                    date = CreateDateRequest(
                        date = date.value!!.format(LocalDate.Formats.ISO),
                        time = time.value!!.format(LocalTime.Formats.ISO),
                        local = local.value,
                        title = title.value,
                        description = description.value,
                        iconId = idIcon.value,
                        relationshipId = user.value.relationshipId!!,
                        authorId = user.value.id
                    )
                )

                when (result) {

                    is DateResults.Success -> {

                        onConfirm()

                        syncUseCase.updateAll()

                    }

                    is DateResults.NotFound -> {

                        setShowNoRelationshipError(true)

                    }

                    is DateResults.Fail -> {}


                    else -> {

                        setShowOfflineError(true)

                    }

                }

            }

            isLoadingFalse()

        }


    }

    fun editDate(
        id: Long,
        onConfirm: () -> Unit
    ) {

        viewModelScope.launch {

            isLoadingTrue()

            // verifica-se se tem relacionamento antes, pq caso o outro usuario acabe
            // o relacionamento, o app ja trata a tempo e atualiza o estado.
            // com isso, deve-se verificar antes, para caso isso aconteça
            if (user.value.relationshipId == null) {

                setShowNoRelationshipError(true)

            } else {

                val result = editUseCase.editDate(
                    date = EditDateRequest(
                        id = id,
                        date = date.value!!.format(LocalDate.Formats.ISO),
                        time = time.value!!.format(LocalTime.Formats.ISO),
                        local = local.value,
                        title = title.value,
                        description = description.value,
                        iconId = idIcon.value,
                        relationshipId = user.value.relationshipId!!,
                        authorId = user.value.id
                    )
                )

                when (result) {

                    is DateResults.Success -> {

                        onConfirm()

                        syncUseCase.updateAll()

                    }

                    is DateResults.Conflit -> {

                        setShowDateNotExistsError(true)

                    }

                    is DateResults.NotFound -> {

                        setShowNoRelationshipError(true)

                    }

                    is DateResults.Offline -> {

                        setShowOfflineError(true)

                    }

                    is DateResults.Fail -> {}

                }

            }

            isLoadingFalse()
        }

    }

    fun deleteDate(
        idDate: Long,
        onConfirm: () -> Unit
    ) {

        viewModelScope.launch {

            isLoadingTrue()

            val request = deleteUseCase.deleteDate(
                dateId = idDate,
                dateTitle = title.value
            )

            when (request) {

                is DateResults.Success -> {

                    onConfirm()

                    syncUseCase.updateAll()

                }

                is DateResults.Offline -> {

                    setShowOfflineError(true)

                }

                is DateResults.NotFound -> {

                    setShowNoRelationshipError(true)

                }

                is DateResults.Conflit -> {

                    setShowDateNotExistsError(true)

                }

                is DateResults.Fail -> {}

            }


            isLoadingFalse()
        }

    }


    fun verifyDate() = verifyUseCase.existsDate(_date.value!!)


    fun updateMainScreen() {

        syncUseCase.updateAll()

    }


    fun changeUserRelationship() {

        userRelationshipUseCase.changeRelationshipState()

        syncUseCase.updateAll()
    }

    fun getAuthorName(authorId: Long): String {

        return if (authorId == user.value.id) {
            user.value.name
        } else {
            relationshipUseCase.getPartnerName()?: "error"
        }

    }


}
package mayckgomes.com.dateplan.core.error.errorDialogUsecase

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class ErrorDialogUseCase {

    private val _showErrorDialog = MutableStateFlow(false)
    val showErrorDialog = _showErrorDialog.asStateFlow()

    fun setShowErrorDialog(value: Boolean){
        _showErrorDialog.value = value
    }

}
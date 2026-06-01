package mayckgomes.com.dateplan.core.error.errorHandler

import mayckgomes.com.dateplan.core.error.errorDialogUsecase.ErrorDialogUseCase
import mayckgomes.com.dateplan.core.error.errorReport.ErrorReport

class ErrorHandler(
    private val errorReport: ErrorReport,
    private val dialogUseCase: ErrorDialogUseCase
) {

    fun handle(error: Exception){

        errorReport.report(error)

        dialogUseCase.setShowErrorDialog(true)

    }

}
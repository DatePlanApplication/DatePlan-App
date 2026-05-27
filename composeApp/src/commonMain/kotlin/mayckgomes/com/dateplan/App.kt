package mayckgomes.com.dateplan

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dateplan.composeapp.generated.resources.Res
import dateplan.composeapp.generated.resources.error_unexpected
import mayckgomes.com.dateplan.core.error.errorDialogUsecase.ErrorDialogUseCase
import mayckgomes.com.dateplan.core.theme.theme.AppTheme
import mayckgomes.com.dateplan.navgation.Navgation
import mayckgomes.com.dateplan.presentation.components.dialog.simpleDialog.SimpleDialog
import mayckgomes.com.dateplan.presentation.components.dialog.simpleDialog.SimpleDialogTypes
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.koinInject

@Composable
@Preview
fun App() {
    AppTheme {

        val errorUsecase: ErrorDialogUseCase = koinInject()

        val showError by errorUsecase.showErrorDialog.collectAsStateWithLifecycle()

        if (showError){

            SimpleDialog(
                textMain = stringResource(Res.string.error_unexpected),
                onConfirmRequest = {errorUsecase.setShowErrorDialog(false)},
                type = SimpleDialogTypes.Warning
            )

        }

        Navgation()

    }
}
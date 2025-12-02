package mayckgomes.com.dateplan.presentation.dates

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDefaults
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import dateplan.composeapp.generated.resources.Res
import dateplan.composeapp.generated.resources.back
import dateplan.composeapp.generated.resources.cancel
import dateplan.composeapp.generated.resources.`continue`
import dateplan.composeapp.generated.resources.create_date
import dateplan.composeapp.generated.resources.date
import dateplan.composeapp.generated.resources.date_network_error
import dateplan.composeapp.generated.resources.delete
import dateplan.composeapp.generated.resources.detalls
import dateplan.composeapp.generated.resources.edit_date
import dateplan.composeapp.generated.resources.error
import dateplan.composeapp.generated.resources.error_network_msg
import dateplan.composeapp.generated.resources.hour
import dateplan.composeapp.generated.resources.icon
import dateplan.composeapp.generated.resources.inputtext_detalls
import dateplan.composeapp.generated.resources.inputtext_local
import dateplan.composeapp.generated.resources.inputtext_title
import dateplan.composeapp.generated.resources.last_edit_by
import dateplan.composeapp.generated.resources.local
import dateplan.composeapp.generated.resources.not_defined
import dateplan.composeapp.generated.resources.save
import dateplan.composeapp.generated.resources.select
import dateplan.composeapp.generated.resources.title
import dateplan.composeapp.generated.resources.warning_back_main
import dateplan.composeapp.generated.resources.warning_back_title
import dateplan.composeapp.generated.resources.warning_date_conflict
import dateplan.composeapp.generated.resources.warning_date_no_exists
import dateplan.composeapp.generated.resources.warning_delete
import dateplan.composeapp.generated.resources.warning_relationship_no_exists
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import mayckgomes.com.dateplan.components.LogoImage
import mayckgomes.com.dateplan.components.ads.AdsBanner
import mayckgomes.com.dateplan.components.dialog.Dialog
import mayckgomes.com.dateplan.components.dialog.SimpleDialog
import mayckgomes.com.dateplan.components.icons.Icons
import mayckgomes.com.dateplan.components.icons.getCompromissosListIcons
import mayckgomes.com.dateplan.components.styledComponents.StyledButton
import mayckgomes.com.dateplan.components.styledComponents.StyledOutlinedButton
import mayckgomes.com.dateplan.components.styledComponents.StyledTextfield
import mayckgomes.com.dateplan.components.styledComponents.StyledTimePicker
import mayckgomes.com.dateplan.domain.models.date.CompromissoResult
import mayckgomes.com.dateplan.domain.useCases.compromissos.ActualCompromisso
import mayckgomes.com.dateplan.theme.theme.AppTheme
import mayckgomes.com.dateplan.utils.BackAction
import mayckgomes.com.dateplan.utils.DateFormat
import mayckgomes.com.dateplan.utils.DateParse
import mayckgomes.com.dateplan.utils.TimeFormat
import mayckgomes.com.dateplan.utils.TimeParse
import mayckgomes.com.dateplan.utils.is24HourFormat
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.koinInject
import org.koin.compose.viewmodel.koinViewModel
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

@OptIn(ExperimentalMaterial3Api::class, ExperimentalTime::class)
@Composable
fun DatesScreen(
    navController: NavController,
    isEdit: Boolean
) {

    val viewmodel: DatesViewmodel = koinViewModel()
    val saveCompromisso: ActualCompromisso = koinInject()

    val datePickerState = rememberDatePickerState()
    val timePickerState = rememberTimePickerState(is24Hour = is24HourFormat())

    val actualCompromisso = saveCompromisso.compromisso.value

    val user by viewmodel.userClass.collectAsStateWithLifecycle()

    val idIcone by viewmodel.idIcon.collectAsStateWithLifecycle()
    val data by viewmodel.data.collectAsStateWithLifecycle()
    val hora by viewmodel.hora.collectAsStateWithLifecycle()
    val local by viewmodel.local.collectAsStateWithLifecycle()
    val titulo by viewmodel.titulo.collectAsStateWithLifecycle()
    val descricao by viewmodel.descricao.collectAsStateWithLifecycle()

    val showDatePicker by viewmodel.showDatePicker.collectAsStateWithLifecycle()
    val showTimePicker by viewmodel.showTimePicker.collectAsStateWithLifecycle()
    val showMenu by viewmodel.showMenu.collectAsStateWithLifecycle()
    val showDeleteDialog by viewmodel.showDeleteDialog.collectAsStateWithLifecycle()
    val showOfflineDialog by viewmodel.showOfflineDialog.collectAsStateWithLifecycle()
    val showCreateConflitDialog by viewmodel.showCreateConflitDialog.collectAsStateWithLifecycle()
    val showEditConflitDialog by viewmodel.showEditConflitDialog.collectAsStateWithLifecycle()
    val showBackDialog by viewmodel.showBackDialog.collectAsStateWithLifecycle()

    val resultadoCreate by viewmodel.createRequestResult.collectAsStateWithLifecycle()
    val resultadoEdit by viewmodel.editRequestResult.collectAsStateWithLifecycle()

    val isLoading by viewmodel.isLoading.collectAsStateWithLifecycle()
    val isConnected by viewmodel.isConnected.collectAsStateWithLifecycle()

    val isValid by remember(data, hora, titulo, local, descricao) {
        derivedStateOf {
            data != null && hora != null && titulo.isNotEmpty() && local.isNotEmpty()
        }
    }

    val isChange by remember(data, hora, local, titulo) {

        derivedStateOf {
            idIcone != viewmodel.iconInicialValue.value ||
            data != viewmodel.datainicialValue.value ||
            hora != viewmodel.horaInicialValue.value ||
            local != viewmodel.localInicialValue.value ||
            titulo != viewmodel.tituloInicialValue.value ||
            descricao != viewmodel.descricaoInicialValue.value
        }
    }

    LaunchedEffect(Unit){
        if (isEdit) {

            viewmodel.setIconInicialValue(actualCompromisso!!.idIcone)
            viewmodel.setDataInicialValue(DateParse(actualCompromisso.data))
            viewmodel.setHoraInicialValue(TimeParse(actualCompromisso.hora))
            viewmodel.setlocalInicialValue(actualCompromisso.lugar)
            viewmodel.settituloInicialValue(actualCompromisso.titulo)
            viewmodel.setDescricaoInicialValue(actualCompromisso.descricao)

        }
    }

    AppTheme {

        Scaffold(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(bottom = 62.dp),

            topBar = {

                TopAppBar(
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background),
                    title = {
                        LogoImage()
                    },
                    navigationIcon = {

                        IconButton(onClick = {viewmodel.setBackDialog(true)}){
                            Icon(
                                imageVector = Icons.BackArrow,
                                contentDescription = "Back"
                            )
                        }

                    }
                )

            },

            bottomBar = {

                when{

                    isConnected && isEdit -> {

                        if (isLoading){

                            Row(
                                horizontalArrangement = Arrangement.Center,
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                CircularProgressIndicator()

                            }


                        } else {

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.fillMaxWidth()
                            ) {

                                StyledButton(

                                    modifier = Modifier
                                        .fillMaxWidth(0.5f)
                                        .padding(horizontal = 12.dp),

                                    onClick = {

                                        if (isChange){

                                            val existsCompromisso = viewmodel.verifyCompromisso()

                                            if (existsCompromisso){

                                                viewmodel.setEditConflitDialog(true)

                                            } else {

                                                viewmodel.editCompromissos(
                                                    actualCompromisso!!.id
                                                ) {
                                                    navController.navigateUp()
                                                }

                                            }


                                        } else {

                                            navController.navigateUp()

                                        }

                                    },

                                    conteinerColor = MaterialTheme.colorScheme.primary
                                ) {
                                    Text(
                                        text = stringResource(Res.string.save),
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.background
                                    )
                                }

                                StyledOutlinedButton(
                                    modifier = Modifier
                                        .fillMaxWidth(1f)
                                        .padding(horizontal = 12.dp),
                                    onClick = {

                                        viewmodel.showDeleteDialogTrue()

                                    },
                                    conteinerColor = MaterialTheme.colorScheme.background,
                                    borderColor = MaterialTheme.colorScheme.primary
                                ) {
                                    Text(
                                        text = stringResource(Res.string.delete),
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }

                            }

                        }

                    }

                    isConnected && !isEdit -> {

                        StyledButton(
                            enable = isValid && !isLoading ,
                            modifier = Modifier.padding(horizontal = 12.dp),
                            onClick = {

                                val existsCompromisso = viewmodel.verifyCompromisso()

                                if (existsCompromisso) {

                                    viewmodel.setCreateConflitDialog(true)

                                } else {

                                    viewmodel.createCompromissos {
                                        navController.navigateUp()
                                    }

                                }

                            },
                            conteinerColor = MaterialTheme.colorScheme.primary
                        ) {
                            if (isLoading) {

                                CircularProgressIndicator()

                            } else {

                                Text(
                                    text = stringResource(Res.string.save),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.background
                                )

                            }
                        }

                    }

                    !isConnected -> {

                        Text(
                            text = stringResource(Res.string.date_network_error),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.primary,
                            textAlign = TextAlign.Center
                        )

                    }

                }

            }

        ) { paddingValues ->

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(horizontal = 24.dp)
                    .verticalScroll(rememberScrollState())
            ){

                if (user.plano == "gratis"){
                    AdsBanner(
                        idAndroid = "ca-app-pub-3940256099942544/6300978111",
                        idIos = null
                    )

                    Spacer(Modifier.height(10.dp))

                } else {

                    Spacer(Modifier.size(40.dp))

                }


                Text(
                    text = if (isEdit) stringResource(Res.string.edit_date) else stringResource(Res.string.create_date),
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )

                if(isEdit){

                    Text(
                        text = "${stringResource(Res.string.last_edit_by)} ${actualCompromisso!!.autor}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                Spacer(Modifier.size(40.dp))

                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ){

                    Text(
                        text = stringResource(Res.string.icon),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )

                    Surface(
                        color = MaterialTheme.colorScheme.background,
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, color = MaterialTheme.colorScheme.onBackground)
                    ) {

                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .padding(12.dp)
                        ) {

                            Icon(
                                imageVector = getCompromissosListIcons()[idIcone],
                                contentDescription = "Icon",
                                tint = MaterialTheme.colorScheme.primary
                            )

                            IconButton(onClick = {
                                viewmodel.showMenuTrue()
                            }){

                                Icon(
                                    imageVector = Icons.DownArrow,
                                    contentDescription = "Icon",
                                    tint = MaterialTheme.colorScheme.onBackground,
                                    modifier = Modifier.rotate(if (showMenu) 180f else 0f)
                                )

                            }

                            DropdownMenu(
                                containerColor = MaterialTheme.colorScheme.background,
                                expanded = showMenu,
                                onDismissRequest = {viewmodel.showMenuFalse()}
                            ){

                                getCompromissosListIcons().forEachIndexed { index, icon ->

                                    DropdownMenuItem(
                                        text = {
                                            Icon(
                                                imageVector = icon,
                                                contentDescription = null,
                                                tint = MaterialTheme.colorScheme.primary
                                            )
                                        },
                                        onClick = {
                                            viewmodel.setIdIcon(index)
                                            viewmodel.showMenuFalse()
                                        }
                                    )


                                }

                            }
                        }

                    }

                }

                Text(
                    text = stringResource(Res.string.date),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(Modifier.size(10.dp))


                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = MaterialTheme.colorScheme.background,
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, color = MaterialTheme.colorScheme.onBackground)
                ) {

                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .padding(12.dp)
                    ) {

                        Text(
                            text = if (data == null) stringResource(Res.string.not_defined) else DateFormat(data!!  ),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onBackground
                        )

                        Button(
                            onClick = {viewmodel.showDatePickerTrue()},
                            shape = RoundedCornerShape(12.dp)
                        ){
                            Text(
                                text = stringResource(Res.string.select),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.background
                            )
                        }


                    }

                }

                Spacer(Modifier.size(20.dp))

                Text(
                    text = stringResource(Res.string.hour),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(Modifier.size(10.dp))

                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = MaterialTheme.colorScheme.background,
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, color = MaterialTheme.colorScheme.onBackground)
                ) {

                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .padding(12.dp)
                    ) {

                        Text(
                            text = if (hora == null) stringResource(Res.string.not_defined) else TimeFormat(hora!!),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onBackground
                        )

                        Button(
                            onClick = {viewmodel.showTimePickerTrue()},
                            shape = RoundedCornerShape(12.dp)
                        ){
                            Text(
                                text = stringResource(Res.string.select),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.background
                            )
                        }

                    }

                }

                Spacer(Modifier.size(20.dp))

                Text(
                    text = stringResource(Res.string.local),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(Modifier.size(10.dp))

                StyledTextfield(
                    value = local,
                    label = stringResource(Res.string.inputtext_local),
                    onValueChange = {

                        if(local.length < 250){

                            viewmodel.setLocal(it)

                        }

                    }
                )

                Spacer(Modifier.size(20.dp))

                Text(
                    text = stringResource(Res.string.title),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(Modifier.size(10.dp))

                StyledTextfield(
                    value = titulo,
                    label = stringResource(Res.string.inputtext_title),
                    onValueChange = {

                        if (titulo.length < 500){
                            viewmodel.setTitulo(it)
                        }

                    }
                )

                Spacer(Modifier.size(20.dp))

                Text(
                    text = stringResource(Res.string.detalls),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(Modifier.size(10.dp))

                StyledTextfield(
                    modifier = Modifier.height(140.dp),
                    value = descricao,
                    label = stringResource(Res.string.inputtext_detalls),
                    singleLine = false,
                    onValueChange = {

                        if (descricao.length < 500){
                            viewmodel.setDescricao(it)
                        }

                    }
                )

                Spacer(Modifier.size(20.dp))
            }

        }

        if (showDatePicker){
            DatePickerDialog(
                onDismissRequest = {viewmodel.showDatePickerFalse()},
                confirmButton = {

                    Button(
                        enabled = datePickerState.selectedDateMillis != null,
                        onClick = {

                            if (datePickerState.selectedDateMillis != null){

                                val instant =
                                    Instant.fromEpochMilliseconds(datePickerState.selectedDateMillis!!)

                                viewmodel.setData(instant.toLocalDateTime(TimeZone.currentSystemDefault()).date)


                                viewmodel.showDatePickerFalse()
                            }

                        },
                        shape = RoundedCornerShape(12.dp)
                    ){

                        Text(
                            text = stringResource(Res.string.select),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.background
                        )

                    }

                },
                colors = DatePickerDefaults.colors(
                    containerColor = MaterialTheme.colorScheme.background,
                    selectedDayContainerColor = MaterialTheme.colorScheme.primary,
                    selectedDayContentColor = MaterialTheme.colorScheme.background,
                    dayContentColor = MaterialTheme.colorScheme.onBackground,
                    dayInSelectionRangeContentColor = MaterialTheme.colorScheme.background
                )
            ){
                DatePicker(
                    state = datePickerState,
                    colors = DatePickerDefaults.colors(
                        containerColor = MaterialTheme.colorScheme.background,
                        selectedDayContainerColor = MaterialTheme.colorScheme.primary,
                        selectedDayContentColor = MaterialTheme.colorScheme.background,
                        dayContentColor = MaterialTheme.colorScheme.onBackground,
                        dayInSelectionRangeContentColor = MaterialTheme.colorScheme.background
                    )
                )
            }
        }

        if (showTimePicker){
            StyledTimePicker(
                state = timePickerState,
                onDismiss = {
                    viewmodel.showTimePickerFalse()
                },
                onConfirm = {
                    viewmodel.setHora(it)
                    viewmodel.showTimePickerFalse()
                }
            )
        }

        if (showDeleteDialog){

            Dialog(
                textMain = stringResource(Res.string.warning_delete),
                textDimiss = stringResource(Res.string.cancel),
                textConfirm = stringResource(Res.string.delete),
                onDimissRequest = { viewmodel.showDeleteDialogFalse() },
                onConfirmRequest = {

                    viewmodel.showDeleteDialogFalse()

                    viewmodel.deleteCompromisso(
                        idCompromisso = actualCompromisso!!.id
                    ){
                        navController.navigateUp()
                    }

                }
            )

        }

        if (showOfflineDialog){

            Dialog(
                textMain = stringResource(Res.string.error_network_msg),
                textDimiss = stringResource(Res.string.cancel),
                textConfirm = stringResource(Res.string.delete),
                onDimissRequest = {

                    viewmodel.showOfflineDialogFalse()

                },
                onConfirmRequest = {



                    viewmodel.showOfflineDialogFalse()

                    navController.navigateUp()

                }
            )

        }

        if (showCreateConflitDialog){

            Dialog(
                textMain = stringResource(Res.string.warning_date_conflict),
                textDimiss = stringResource(Res.string.cancel),
                textConfirm = stringResource(Res.string.`continue`),
                onDimissRequest = {

                    viewmodel.setCreateConflitDialog(false)

                },
                onConfirmRequest = {

                    viewmodel.setCreateConflitDialog(false)

                    viewmodel.createCompromissos{
                        navController.navigateUp()
                    }

                }
            )

        }

        if (showEditConflitDialog){

            Dialog(
                textMain = stringResource(Res.string.warning_date_conflict),
                textDimiss = stringResource(Res.string.cancel),
                textConfirm = stringResource(Res.string.`continue`),
                onDimissRequest = {

                    viewmodel.setEditConflitDialog(false)

                },
                onConfirmRequest = {

                    viewmodel.setEditConflitDialog(false)

                    viewmodel.editCompromissos(
                        actualCompromisso!!.id
                    ) {
                        navController.navigateUp()
                    }

                }
            )

        }


        if (showBackDialog){

            Dialog(
                textTitle = stringResource(Res.string.warning_back_title),
                textMain = stringResource(Res.string.warning_back_main),
                textDimiss = stringResource(Res.string.cancel),
                textConfirm = stringResource(Res.string.back),
                onDimissRequest = {viewmodel.setBackDialog(false)},
                onConfirmRequest = {

                    navController.navigateUp()
                    viewmodel.setBackDialog(false)

                }
            )

        }


        when{

            resultadoCreate == CompromissoResult.None -> {}

            resultadoCreate == CompromissoResult.NotFound -> {

                SimpleDialog(
                    textMain = stringResource(Res.string.warning_date_no_exists),
                    onConfirmRequest = {

                        viewmodel.changeUserRelacionamento()

                        navController.navigateUp()

                    }
                )

            }

            resultadoCreate == CompromissoResult.Conflict -> {

                SimpleDialog(
                    textMain = stringResource(Res.string.warning_relationship_no_exists),
                    onConfirmRequest = {


                        navController.navigateUp()

                    }
                )

            }

            resultadoCreate == CompromissoResult.Fail  -> {

                SimpleDialog(
                    textMain = stringResource(Res.string.error),
                    onConfirmRequest = {

                        navController.navigateUp()

                    }
                )

            }
        }

        when{

            resultadoEdit == CompromissoResult.None -> {}

            resultadoEdit == CompromissoResult.Conflict -> {

                SimpleDialog(
                    textMain = stringResource(Res.string.warning_relationship_no_exists),
                    onConfirmRequest = {

                        viewmodel.changeUserRelacionamento()

                        navController.navigateUp()

                    }
                )

            }

            resultadoEdit ==CompromissoResult.NotFound -> {

                SimpleDialog(
                    textMain = stringResource(Res.string.warning_date_no_exists),
                    onConfirmRequest = {

                        viewmodel.changeUserRelacionamento()

                        navController.navigateUp()

                    }
                )

            }

            resultadoEdit == CompromissoResult.Fail -> {

                SimpleDialog(
                    textMain = stringResource(Res.string.error),
                    onConfirmRequest = {

                        navController.navigateUp()

                    }
                )

            }

        }

        BackAction {

            viewmodel.setBackDialog(true)

        }

    }
}
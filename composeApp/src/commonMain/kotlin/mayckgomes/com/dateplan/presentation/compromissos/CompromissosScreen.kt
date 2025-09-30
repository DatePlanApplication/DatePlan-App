package mayckgomes.com.dateplan.presentation.compromissos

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
import mayckgomes.com.dateplan.components.LogoImage
import mayckgomes.com.dateplan.components.ads.AdsBanner
import mayckgomes.com.dateplan.components.dialog.Dialog
import mayckgomes.com.dateplan.components.dialog.SimpleDialog
import mayckgomes.com.dateplan.components.icons.Icons
import mayckgomes.com.dateplan.components.icons.getCompromissosListIcons
import mayckgomes.com.dateplan.components.styledComponents.StyledButton
import mayckgomes.com.dateplan.components.styledComponents.StyledDatePicker
import mayckgomes.com.dateplan.components.styledComponents.StyledOutlinedButton
import mayckgomes.com.dateplan.components.styledComponents.StyledTextfield
import mayckgomes.com.dateplan.components.styledComponents.StyledTimePicker
import mayckgomes.com.dateplan.domain.models.compromisso.CompromissoResult
import mayckgomes.com.dateplan.domain.useCases.compromissos.SaveCompromisso
import mayckgomes.com.dateplan.domain.useCases.funcs.dateFormat
import mayckgomes.com.dateplan.domain.useCases.funcs.timeFormat
import mayckgomes.com.dateplan.theme.theme.AppTheme
import mayckgomes.com.dateplan.utils.BackAction
import org.koin.compose.koinInject
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Compromissos(
    navController: NavController,
    isEdit: Boolean
) {

    val viewmodel: CompromissosViewmodel = koinViewModel()
    val saveCompromisso: SaveCompromisso = koinInject()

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
    val isConnected by viewmodel.isConnected    .collectAsStateWithLifecycle()

    val isValid by remember(data, hora, titulo, local, descricao) {
        derivedStateOf {
            data.isNotEmpty() && hora.isNotEmpty() && titulo.isNotEmpty() && local.isNotEmpty()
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
            viewmodel.setDataInicialValue(actualCompromisso.data)
            viewmodel.setHoraInicialValue(actualCompromisso.hora)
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
                                        text = "Salvar",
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
                                        text = "Excluir",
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
                                    text = "Salvar",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.background
                                )

                            }
                        }

                    }

                    !isConnected -> {

                        Text(
                            text = "Conecte-se a uma rede para editar ou excluir um compromisso!",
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
                    text = if (isEdit) "Editar Compromisso" else "Criar Compromisso",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )

                if(isEdit){

                    Text(
                        text = "Última vez modificado por: ${actualCompromisso!!.autor}",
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
                        text = "Icone",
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
                    text = "Data",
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
                            text = if (data.isEmpty()) "Não definido" else data,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onBackground
                        )

                        Button(
                            onClick = {viewmodel.showDatePickerTrue()},
                            shape = RoundedCornerShape(12.dp)
                        ){
                            Text(
                                text = "Selecionar",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.background
                            )
                        }


                    }

                }

                Spacer(Modifier.size(20.dp))

                Text(
                    text = "Hora",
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
                            text = if (hora.isEmpty()) "Não definido" else hora,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onBackground
                        )

                        Button(
                            onClick = {viewmodel.showTimePickerTrue()},
                            shape = RoundedCornerShape(12.dp)
                        ){
                            Text(
                                text = "Selecionar",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.background
                            )
                        }

                    }

                }

                Spacer(Modifier.size(20.dp))

                Text(
                    text = "Local",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(Modifier.size(10.dp))

                StyledTextfield(
                    value = local,
                    label = "Digite um Local...",
                    onValueChange = {

                        if(local.length < 250){

                            viewmodel.setLocal(it)

                        }

                    }
                )

                Spacer(Modifier.size(20.dp))

                Text(
                    text = "Titulo",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(Modifier.size(10.dp))

                StyledTextfield(
                    value = titulo,
                    label = "Digite um titulo",
                    onValueChange = {

                        if (titulo.length < 500){
                            viewmodel.setTitulo(it)
                        }

                    }
                )

                Spacer(Modifier.size(20.dp))

                Text(
                    text = "Descrição",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(Modifier.size(10.dp))

                StyledTextfield(
                    modifier = Modifier.height(140.dp),
                    value = descricao,
                    label = "Digite uma descrição...",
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

        StyledDatePicker(
            show = showDatePicker,
            title = "Selecione uma data",
            doneText = "Pronto",
            onDimiss = {
                viewmodel.showDatePickerFalse()
            },
            onConfirm = {
                viewmodel.setData((dateFormat( it.toString())))
                viewmodel.showDatePickerFalse()
            }
        )

        StyledTimePicker(
            show = showTimePicker,
            title = "Selecione uma hora",
            doneText = "Pronto",
            onDimiss = {
                viewmodel.showTimePickerFalse()
            },
            onConfirm = {
                viewmodel.setHora(timeFormat(it.toString()))
                viewmodel.showTimePickerFalse()
            }
        )

        if (showDeleteDialog){

            Dialog(
                textMain = "Tem Certeza que quer excluir esse compromisso?",
                textDimiss = "Cancelar",
                textConfirm = "Excluir",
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
                textMain = "Não foi possivel concluir essa operação sem internet.",
                textDimiss = "Cancelar",
                textConfirm = "Sair",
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
                textMain = "Já existe um compromisso nesta data, Deseja continuar?",
                textDimiss = "Cancelar",
                textConfirm = "Continuar",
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
                textMain = "Já existe um compromisso nesta data, Deseja continuar?",
                textDimiss = "Cancelar",
                textConfirm = "Continuar",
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
                textMain = "Deseja mesmo voltar?, opções não salvas serão perdidas!",
                textDimiss = "Cancelar",
                textConfirm = "Voltar",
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
                    textMain = "o compromisso atual não existe mais",
                    onConfirmRequest = {

                        viewmodel.changeUserRelacionamento()

                        navController.navigateUp()

                    }
                )

            }

            resultadoCreate == CompromissoResult.Conflict -> {

                SimpleDialog(
                    textMain = "o relacionamento atual não existe mais",
                    onConfirmRequest = {


                        navController.navigateUp()

                    }
                )

            }

            resultadoCreate == CompromissoResult.Fail  -> {

                SimpleDialog(
                    textMain = "Ocorreu um erro",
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
                    textMain = "o relacionamento atual não existe mais",
                    onConfirmRequest = {

                        viewmodel.changeUserRelacionamento()

                        navController.navigateUp()

                    }
                )

            }

            resultadoEdit ==CompromissoResult.NotFound -> {

                SimpleDialog(
                    textMain = "o compromisso atual não existe mais",
                    onConfirmRequest = {

                        viewmodel.changeUserRelacionamento()

                        navController.navigateUp()

                    }
                )

            }

            resultadoEdit == CompromissoResult.Fail -> {

                SimpleDialog(
                    textMain = "Ocorreu um erro",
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